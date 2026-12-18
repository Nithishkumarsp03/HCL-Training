# Developer Implementation Guide — Movie Booking System

This document explains how the backend is architected and implemented from top to bottom so any backend or frontend developer can understand, maintain, and extend it cleanly.

---

## 1. Architectural Overview & Dependency Injection

The codebase uses a strict layered architecture with **Constructor Dependency Injection** (`@RequiredArgsConstructor` + `private final` fields):

```text
HTTP Request
   │
   ▼
[1] JwtAuthenticationFilter (Servlet Middleware - OncePerRequestFilter)
   │  • Allows public routes & CORS preflight (OPTIONS)
   │  • Validates Bearer HS256 JWT on protected routes
   │  • Rejects invalid/missing/expired/revoked JWTs with 401 ErrorResponse
   │  • Stores validated JwtClaims in request attribute "authenticatedUser"
   ▼
[2] @RestController (controller/*)
   │  • Validates request DTOs via @Valid (Bean Validation)
   │  • Declares OpenAPI/Swagger metadata (@Operation, @ApiResponses, @SecurityRequirement)
   ▼
[3] Service Interface -> Implementation (service/* -> service/impl/*)
   │  • Owns business logic & @Transactional boundaries
   │  • Depends on Repositories, Mappers, and Security components via interfaces/beans
   ▼
[4] Mapper (mapper/*) & Repository (repository/*)
   │  • Mappers isolate JPA entities from API DTO contracts
   │  • Spring Data JPA repositories handle persistence
   ▼
[5] @RestControllerAdvice (GlobalExceptionHandler)
      • Translates domain exceptions & validation failures into ErrorResponse
```

---

## 2. JWT Authentication & Middleware Pipeline

### Why this design?
- **Stateless HS256 (HMAC-SHA256) JWTs**: Tokens follow RFC 7519 (`header.payload.signature`, Base64URL-encoded) instead of opaque random strings.
- **No external JWT library bloat**: `JwtTokenProvider` uses standard JDK `javax.crypto.Mac` (`HmacSHA256`), constant-time `MessageDigest.isEqual` signature checks, and Jackson `ObjectMapper`.
- **Revocation support on logout**: Although JWTs are stateless, `POST /api/auth/logout` records the token's unique `jti` (JWT ID) in `TokenRevocationStore` until its `exp` timestamp, blocking reuse immediately.

### Component Responsibilities

| Component | File | Responsibility |
|---|---|---|
| `JwtProperties` | `security/JwtProperties.java` | Binds `app.jwt.secret`, `app.jwt.issuer`, and `app.jwt.expiration-seconds` with startup validation (`secret.length() >= 32`). |
| `JwtClaims` | `security/JwtClaims.java` | Immutable record holding validated claims (`userId`, `email`, `fullName`, `role`, `tokenId`, `issuedAt`, `expiresAt`). |
| `JwtTokenProvider` | `security/JwtTokenProvider.java` | Signs HS256 JWTs (`generateToken(User)`) and verifies header `alg`, HMAC signature, `iss`, `exp`, `jti` revocation, and claims (`parseAndValidate(String)`). |
| `TokenRevocationStore` / `InMemoryTokenRevocationStore` | `security/TokenRevocationStore.java` | Interface + `ConcurrentHashMap`-backed store that records revoked `jti` values and lazily purges expired entries. |
| `JwtAuthenticationFilter` | `security/JwtAuthenticationFilter.java` | Servlet filter (`OncePerRequestFilter`) that intercepts every request before reaching controllers. |
| `PasswordHasher` | `security/PasswordHasher.java` | Salted `PBKDF2WithHmacSHA256` (16-byte `SecureRandom` salt, 65,536 iterations, 256-bit key) stored as `<base64Salt>$<base64Hash>` and verified in constant time. |

### Request Lifecycle in `JwtAuthenticationFilter`

```mermaid
sequenceDiagram
    participant Client
    participant Filter as JwtAuthenticationFilter
    participant Provider as JwtTokenProvider
    participant Store as TokenRevocationStore
    participant Controller

    Client->>Filter: HTTP Request
    alt OPTIONS or Non-/api/** or Public Route
        Filter->>Controller: Forward request directly
    else Protected /api/** Route
        Filter->>Filter: Check Authorization: Bearer <jwt>
        alt Missing/Malformed Header
            Filter-->>Client: 401 Unauthorized (ErrorResponse JSON)
        else Header Present
            Filter->>Provider: parseAndValidate(jwt)
            Provider->>Provider: Verify alg=HS256, HMAC signature, iss, exp
            Provider->>Store: isRevoked(jti)?
            alt Invalid / Expired / Revoked
                Provider-->>Filter: throws UnauthorizedException
                Filter-->>Client: 401 Unauthorized (ErrorResponse JSON)
            else Valid
                Provider-->>Filter: JwtClaims
                Filter->>Controller: setAttribute("authenticatedUser", claims) & forward
            end
        end
    end
```

### Public vs. Protected Route Matrix
Configured in `JwtAuthenticationFilter.isPublicEndpoint(...)`:
- **Public (no JWT required)**:
  - `POST /api/auth/register`, `POST /api/auth/login`
  - `GET /api/movies/**`, `GET /api/theatres/**`, `GET /api/shows/**`
  - Swagger UI (`/swagger-ui/**`, `/v3/api-docs/**`), H2 console, and `OPTIONS` preflight
- **Protected (valid Bearer JWT required)**:
  - `GET /api/auth/me`, `POST /api/auth/logout`
  - `POST /api/movies`, `PUT /api/movies/{id}`, `DELETE /api/movies/{id}`
  - `POST /api/theatres`
  - `POST /api/shows`
  - All `/api/bookings/**` endpoints

Controllers for `/api/auth/me` and `/api/auth/logout` read the validated `JwtClaims` directly from `@RequestAttribute(JwtAuthenticationFilter.AUTHENTICATED_USER_ATTR)` instead of re-parsing the header.

---

## 3. DTOs, Mappers, and Service Interfaces

- **Pure DTO Records (`dto/*`)**: Request and response records contain only data and Jakarta Validation / OpenAPI `@Schema` annotations—zero dependencies on `com.moviebookingsystem.model.*`.
- **Mappers (`mapper/*`)**: `AuthMapper`, `MovieMapper`, `TheatreMapper`, `ShowMapper`, and `BookingMapper` handle all conversions (`toEntity`, `toResponse`, `updateEntity`).
- **Service Interfaces (`service/*`) & Implementations (`service/impl/*`)**: Controllers depend only on interfaces (`AuthService`, `MovieService`, `TheatreService`, `ShowService`, `BookingService`), while `@Service` implementations own `@Transactional` boundaries (`readOnly = true` for queries, read-write for mutations).

---

## 4. Database Design (3NF) & 20-Record Seeding

The relational schema in `model/*` satisfies **Third Normal Form (3NF)**:
- `theatres` → `screens` (FK `theatre_id`, unique `(theatre_id, screen_number)`) → `seats` (FK `screen_id`, unique `(screen_id, row_label, seat_number)`)
- `movies` + `screens` → `movie_shows` (FKs `movie_id`, `screen_id`)
- `movie_shows` + `seats` → `show_seats` (FKs `show_id`, `seat_id`, unique `(show_id, seat_id)`, optimistic locking `@Version`)
- `users` + `movie_shows` → `bookings` (FKs `user_id`, `show_id`) → `booking_seats` (FKs `booking_id`, `show_seat_id`) & `payments` (FK `booking_id`)

On startup, `DataInitializer` checks `movieRepository.count() > 0` for idempotency and seeds **20 records for every model** (`Movie`, `Theatre`, `Screen`, `Seat`, `MovieShow`, `ShowSeat`, `User`, `Booking`, `BookingSeat`, `Payment`).

---

## 5. Error Handling & CORS

- **Global Exception Handling (`GlobalExceptionHandler`)**:
  - `MethodArgumentNotValidException` → `400 Bad Request` with `fieldErrors` map
  - `IllegalArgumentException` / `HttpMessageNotReadableException` / `MethodArgumentTypeMismatchException` → `400 Bad Request`
  - `UnauthorizedException` → `401 Unauthorized`
  - `ResourceNotFoundException` → `404 Not Found`
  - `ConflictException` → `409 Conflict`
  - Fallback `Exception` → `500 Internal Server Error`
- **Middleware `401` Parity**: Because `JwtAuthenticationFilter` runs before Spring MVC's `DispatcherServlet`, it serializes the exact same `ErrorResponse` JSON structure (`timestamp`, `status`, `error`, `message`, `path`).
- **CORS (`WebConfig`)**: Allows `/api/**` requests from `http://localhost:3000`, `http://localhost:4200`, and `http://localhost:5173` (overridable via `app.cors.allowed-origins`).

---

## 6. Configuration & Testing Notes

### Environment Properties (`application.properties`)
- `app.jwt.secret`: Override via `APP_JWT_SECRET` environment variable in production (must be ≥ 32 characters).
- `app.jwt.issuer`: Defaults to `movie-booking-system`.
- `app.jwt.expiration-seconds`: Defaults to `3600` (1 hour).

### Running Tests
`src/test/resources/application.properties` configures an isolated H2 in-memory database (`jdbc:h2:mem:moviebooking_test`) and test JWT properties. `ApiEndpointsIntegrationTest` attaches `JwtAuthenticationFilter` to `MockMvc` so all middleware, JWT validation, revocation, 20-record seeding, and OpenAPI schema assertions run end-to-end.
