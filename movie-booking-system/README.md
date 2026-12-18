# Movie Booking System — Backend API & Developer Guide

Spring Boot REST API for **JWT-authenticated** user accounts, movie catalog management, theatres, show scheduling, and ticket bookings, documented with **OpenAPI 3 / Swagger UI** and ready for **Postman** and **Frontend** integration.

> **For Backend & Full-Stack Developers:** See [docs/DEVELOPER_GUIDE.md](docs/DEVELOPER_GUIDE.md) for a deep dive into how the HS256 JWT provider, servlet middleware (`JwtAuthenticationFilter`), PBKDF2 password hashing, service interfaces, mappers, 3NF schema, and error handling are implemented.

---

## 1. Quick Start

### Prerequisites
- Java 21+ (compiled with `--release 21`)
- Maven Wrapper (`./mvnw` / `mvnw.cmd`)
- MySQL 8+ (configured in `src/main/resources/application.properties`) or H2 in-memory DB

### Run the Application
```powershell
.\mvnw.cmd spring-boot:run
```

The server starts on `http://localhost:8080`.

### Interactive API Docs & Postman Import
| Resource | URL |
|---|---|
| **Swagger UI** | `http://localhost:8080/swagger-ui.html` |
| **OpenAPI JSON (Postman Import)** | `http://localhost:8080/v3/api-docs` |
| **OpenAPI YAML (Postman Import)** | `http://localhost:8080/v3/api-docs.yaml` |

> **Swagger & Postman Usage:**
> 1. Call `POST /api/auth/login` (or `/api/auth/register`) to obtain your signed HS256 JWT (`eyJ...`).
> 2. In Swagger UI, click **Authorize** and paste the JWT into `bearerAuth`.
> 3. In Postman, import `http://localhost:8080/v3/api-docs` and set the collection's Bearer Token to the JWT.

---

## 2. Seeded Mock Data (20 Records Per Model on Startup)

When the database is empty, `DataInitializer` seeds **20 records for every JPA entity** (`Movie`, `Theatre`, `Screen`, `Seat`, `MovieShow`, `ShowSeat`, `User`, `Booking`, `BookingSeat`, `Payment`):

| Model | Seeded Records | Highlights |
|---|---|---|
| **Users** | 20 (`id: 1..20`) | Demo Customer: `demo@moviebookingsystem.local` / `demo123` (`id: 1`) · Admin: `admin@moviebookingsystem.local` / `admin123` (`id: 2`) · Manager: `manager@moviebookingsystem.local` / `manager123` (`id: 3`) |
| **Movies** | 20 (`id: 1..20`) | 18 `ACTIVE`, 2 `INACTIVE` across Sci-Fi, Action, Thriller, Comedy, Drama, Animation, Biography, Mystery |
| **Theatres** | 20 (`id: 1..20`) | Across Bengaluru, Mumbai, Delhi, Hyderabad, Chennai, Pune, Kolkata |
| **Screens** | 20 (`id: 1..20`) | Linked to theatres (Screen `1`: `IMAX Screen 1` at `PVR IMAX`) |
| **Seats** | 20 (`id: 1..20`) | Rows `A`–`D` across `REGULAR`, `PREMIUM`, `RECLINER` |
| **Shows** | 20 (`id: 1..20`) | 19 `SCHEDULED`, 1 `CANCELLED` |
| **ShowSeats** | 20 (`id: 1..20`) | Mix of `BOOKED`, `HELD`, and `AVAILABLE` seats |
| **Bookings** | 20 (`id: 1..20`) | `BK-DEMO0001` through `BK-DEMO0020` (`CONFIRMED`, `PENDING`, `CANCELLED`) |
| **BookingSeats** | 20 (`id: 1..20`) | Seat allocations with historical `priceAtBooking` |
| **Payments** | 20 (`id: 1..20`) | `PAY-DEMO0001` through `PAY-DEMO0020` (`SUCCESS`, `INITIATED`, `REFUNDED`) |

---

## 3. Architecture & Code Standards

The codebase follows industry-standard Spring Boot layering with **Constructor Dependency Injection**, **Service Interfaces + Implementations**, **Dedicated Mappers**, **Entity-Decoupled DTOs**, and **Servlet Middleware**:

```text
com.moviebookingsystem
├── security/         # JwtProperties, JwtTokenProvider (HS256), JwtAuthenticationFilter, TokenRevocationStore, PasswordHasher (PBKDF2)
├── controller/       # REST controllers with OpenAPI/Swagger annotations & @Valid DTOs
├── service/          # Service interfaces (AuthService, MovieService, TheatreService, ShowService, BookingService)
│   └── impl/         # @Transactional service implementations injected via constructor DI
├── mapper/           # Pure entity <-> DTO mappers (AuthMapper, MovieMapper, TheatreMapper, ShowMapper, BookingMapper)
├── dto/              # Immutable Java record request/response contracts + ErrorResponse
├── model/            # 3NF JPA entities (10 models)
├── repository/       # Spring Data JPA repositories (10 repositories)
├── exception/        # UnauthorizedException (401), ResourceNotFoundException (404), ConflictException (409), GlobalExceptionHandler
└── config/           # OpenApiConfig, WebConfig (CORS), DataInitializer (20 records/model)
```

---

## 4. Frontend Integration Flows

### A. JWT Authentication & Middleware Flow
```mermaid
sequenceDiagram
    actor User
    participant FE as Frontend App
    participant MW as JwtAuthenticationFilter
    participant API as AuthController (/api/auth)

    User->>FE: Submit Login / Register form
    FE->>MW: POST /api/auth/login (public route)
    MW->>API: Forward request
    API-->>FE: 200 OK { token: "eyJ...", tokenType: "Bearer", expiresInSeconds: 3600, userId, email, fullName, role }
    FE->>FE: Store JWT & userId

    FE->>MW: GET /api/auth/me (Authorization: Bearer eyJ...)
    MW->>MW: Verify HS256 signature, iss, exp, & jti revocation
    MW->>API: Attach JwtClaims & forward
    API-->>FE: 200 OK { id, email, fullName, role, createdAt }

    User->>FE: Click Logout
    FE->>MW: POST /api/auth/logout (Authorization: Bearer eyJ...)
    MW->>API: Forward with JwtClaims
    API-->>FE: 204 No Content (jti revoked)
    FE->>FE: Clear stored JWT & user state
```

### B. Movie Discovery & Ticket Booking Flow
```mermaid
sequenceDiagram
    actor User
    participant FE as Frontend App
    participant MW as JwtAuthenticationFilter
    participant API as Backend (/api/*)

    FE->>MW: GET /api/movies?status=ACTIVE (public)
    MW->>API: Forward
    API-->>FE: 200 OK [ MovieResponse... ]

    FE->>MW: GET /api/shows?movieId=1 (public)
    MW->>API: Forward
    API-->>FE: 200 OK [ ShowResponse... ]

    User->>FE: Confirm booking
    FE->>MW: POST /api/bookings (Authorization: Bearer eyJ...)
    MW->>API: Validate JWT & forward
    API-->>FE: 201 Created { id, bookingReference: "BK-...", status: "CONFIRMED", ... }

    User->>FE: View "My Bookings"
    FE->>MW: GET /api/bookings?userId=1 (Authorization: Bearer eyJ...)
    MW->>API: Validate JWT & forward
    API-->>FE: 200 OK [ BookingResponse... ]

    User->>FE: Cancel booking
    FE->>MW: PATCH /api/bookings/{reference}/cancel (Authorization: Bearer eyJ...)
    MW->>API: Validate JWT & forward
    API-->>FE: 200 OK { ..., status: "CANCELLED" }
```

---

## 5. API Reference

Base URL: `http://localhost:8080`

### Authentication (`/api/auth`)
| Method | Endpoint | JWT Required | Description | Success | Errors |
|---|---|---|---|---|---|
| `POST` | `/api/auth/register` | No | Register a new user and issue signed HS256 JWT | `201 Created` (`AuthResponse`) | `400`, `409` |
| `POST` | `/api/auth/login` | No | Authenticate user and issue signed HS256 JWT | `200 OK` (`AuthResponse`) | `400`, `401` |
| `GET` | `/api/auth/me` | Yes | Get current authenticated user profile | `200 OK` (`UserProfileResponse`) | `401`, `404` |
| `POST` | `/api/auth/logout` | Yes | Revoke current JWT (`jti`) | `204 No Content` | `401` |

### Movies (`/api/movies`)
| Method | Endpoint | JWT Required | Params | Description | Success | Errors |
|---|---|---|---|---|---|---|
| `GET` | `/api/movies` | No | `?status=ACTIVE` or `?genre=Sci-Fi` | List movies | `200 OK` (`MovieResponse[]`) | `400` |
| `GET` | `/api/movies/{id}` | No | `id` (Long) | Get movie by ID | `200 OK` (`MovieResponse`) | `400`, `404` |
| `POST` | `/api/movies` | Yes | — | Create a movie | `201 Created` (`MovieResponse`) | `400`, `401` |
| `PUT` | `/api/movies/{id}` | Yes | `id` (Long) | Update a movie | `200 OK` (`MovieResponse`) | `400`, `401`, `404` |
| `DELETE` | `/api/movies/{id}` | Yes | `id` (Long) | Delete a movie | `204 No Content` | `400`, `401`, `404` |

### Theatres (`/api/theatres`)
| Method | Endpoint | JWT Required | Params | Description | Success | Errors |
|---|---|---|---|---|---|---|
| `GET` | `/api/theatres` | No | `?city=Bengaluru` | List theatres | `200 OK` (`TheatreResponse[]`) | — |
| `GET` | `/api/theatres/{id}` | No | `id` (Long) | Get theatre by ID | `200 OK` (`TheatreResponse`) | `400`, `404` |
| `POST` | `/api/theatres` | Yes | — | Register a theatre | `201 Created` (`TheatreResponse`) | `400`, `401` |

### Shows (`/api/shows`)
| Method | Endpoint | JWT Required | Params | Description | Success | Errors |
|---|---|---|---|---|---|---|
| `GET` | `/api/shows` | No | `?movieId=1` | List scheduled shows | `200 OK` (`ShowResponse[]`) | `400` |
| `GET` | `/api/shows/{id}` | No | `id` (Long) | Get show by ID | `200 OK` (`ShowResponse`) | `400`, `404` |
| `POST` | `/api/shows` | Yes | — | Schedule a show (`endTime` > `startTime`) | `201 Created` (`ShowResponse`) | `400`, `401`, `404` |

### Bookings (`/api/bookings`)
| Method | Endpoint | JWT Required | Params | Description | Success | Errors |
|---|---|---|---|---|---|---|
| `GET` | `/api/bookings` | Yes | `?userId=1` | List bookings | `200 OK` (`BookingResponse[]`) | `400`, `401` |
| `GET` | `/api/bookings/{reference}` | Yes | `reference` (e.g. `BK-DEMO0001`) | Get booking by reference | `200 OK` (`BookingResponse`) | `401`, `404` |
| `POST` | `/api/bookings` | Yes | — | Create a ticket booking | `201 Created` (`BookingResponse`) | `400`, `401`, `404` |
| `PATCH` | `/api/bookings/{reference}/cancel` | Yes | `reference` (e.g. `BK-DEMO0001`) | Cancel an active booking | `200 OK` (`BookingResponse`) | `401`, `404`, `409` |

---

## 6. Standard Error Response Contract
All error responses (`400`, `401`, `404`, `409`, `500`), including middleware `401` rejections, return `ErrorResponse`:
```json
{
  "timestamp": "2026-12-18T06:15:30",
  "status": 401,
  "error": "Unauthorized",
  "message": "Missing or invalid Authorization header (expected 'Bearer <jwt>')",
  "path": "/api/bookings"
}
```
Validation errors (`400`) also include a `fieldErrors` map:
```json
{
  "timestamp": "2026-12-18T06:15:30",
  "status": 400,
  "error": "Bad Request",
  "message": "email: Email must be valid",
  "path": "/api/auth/register",
  "fieldErrors": {
    "email": "Email must be valid",
    "password": "Password must be at least 6 characters"
  }
}
```

---

## 7. Frontend Integration Notes
- **CORS:** `WebConfig` allows `/api/**` requests from `http://localhost:3000`, `http://localhost:4200`, and `http://localhost:5173` (configurable via `app.cors.allowed-origins`).
- **Date/Time Format:** ISO-8601 (`YYYY-MM-DD` for `releaseDate`, `YYYY-MM-DDTHH:mm:ss` for `startTime`, `endTime`, `createdAt`, `issuedAt`).
- **Enums:**
  - `UserRole`: `CUSTOMER`, `ADMIN`, `THEATRE_MANAGER`
  - `MovieStatus`: `ACTIVE`, `INACTIVE`
  - `ShowStatus`: `SCHEDULED`, `CANCELLED`, `COMPLETED`
  - `BookingStatus`: `PENDING`, `CONFIRMED`, `CANCELLED`, `EXPIRED`
