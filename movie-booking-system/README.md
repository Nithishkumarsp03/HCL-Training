# Movie Booking System — Backend API & Frontend Integration Guide

Spring Boot REST API for user authentication, movie catalog management, theatres, show scheduling, and ticket bookings, documented with **OpenAPI 3 / Swagger UI** and ready for **Postman** and **Frontend** integration.

---

## 1. Quick Start

### Prerequisites
- Java 21+ (compiled with `--release 21`)
- Maven Wrapper (`./mvnw` / `mvnw.cmd`)
- MySQL 8+ (default in `src/main/resources/application.properties`) or H2 in-memory DB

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

> **Postman Tip:** Open Postman → **Import** → paste `http://localhost:8080/v3/api-docs` to generate a ready-to-run collection with all folders, pre-filled sample bodies, path/query parameters, and `bearerAuth` configuration.

---

## 2. Seeded Sample Data (Available on Startup)

When the database is empty, `DataInitializer` seeds the following records:

| Entity | Sample Values |
|---|---|
| **Demo User** | `id: 1` · `email: demo@moviebookingsystem.local` · `password: demo123` · `role: CUSTOMER` |
| **Movies** | `id: 1` ("Inception", Sci-Fi, `ACTIVE`) · `id: 2` ("Interstellar", Sci-Fi, `ACTIVE`) |
| **Theatre** | `id: 1` ("PVR IMAX", Bengaluru) |
| **Screen** | `id: 1` ("IMAX Screen 1", linked to Theatre `1`) |
| **Shows** | `id: 1` (Inception on Screen `1`) · `id: 2` (Interstellar on Screen `1`) |
| **Booking** | `id: 1` · `bookingReference: BK-DEMO0001` · `userId: 1` · `showId: 1` · `status: CONFIRMED` |

---

## 3. Architecture & Code Standards

The codebase follows a layered Spring Boot architecture with **Constructor Dependency Injection**, **Service Interfaces + Implementations**, **Dedicated Mappers**, and **Entity-Decoupled DTOs**:

```text
com.moviebookingsystem
├── controller/       # REST controllers with OpenAPI/Swagger annotations & @Valid DTOs
├── service/          # Service interfaces (AuthService, MovieService, TheatreService, ShowService, BookingService)
│   └── impl/         # Transactional service implementations injected via constructor DI
├── mapper/           # Pure entity <-> DTO mappers (AuthMapper, MovieMapper, TheatreMapper, ShowMapper, BookingMapper)
├── dto/              # Immutable Java record request/response contracts + ErrorResponse
├── model/            # JPA entities
├── repository/       # Spring Data JPA repositories
├── security/         # PasswordHasher component (SHA-256)
├── exception/        # Semantic exceptions (401/404/409) & GlobalExceptionHandler
└── config/           # OpenApiConfig, WebConfig (CORS), DataInitializer
```

---

## 4. Frontend Integration Flows

### A. Authentication Flow
```mermaid
sequenceDiagram
    actor User
    participant FE as Frontend App
    participant API as Backend (/api/auth)

    User->>FE: Submit Login / Register form
    FE->>API: POST /api/auth/login (or /register)
    API-->>FE: 200 OK / 201 Created { token, tokenType: "Bearer", userId, email, fullName, role }
    FE->>FE: Store token & userId in memory/state

    FE->>API: GET /api/auth/me (Authorization: Bearer <token>)
    API-->>FE: 200 OK { id, email, fullName, role, createdAt }

    User->>FE: Click Logout
    FE->>API: POST /api/auth/logout (Authorization: Bearer <token>)
    API-->>FE: 204 No Content
    FE->>FE: Clear stored token & user state
```

### B. Movie Discovery & Ticket Booking Flow
```mermaid
sequenceDiagram
    actor User
    participant FE as Frontend App
    participant API as Backend (/api/*)

    FE->>API: GET /api/movies?status=ACTIVE
    API-->>FE: 200 OK [ MovieResponse... ]
    User->>FE: Select a movie (e.g. movieId = 1)

    FE->>API: GET /api/shows?movieId=1
    API-->>FE: 200 OK [ ShowResponse... ]
    FE->>API: GET /api/theatres?city=Bengaluru (optional)
    API-->>FE: 200 OK [ TheatreResponse... ]

    User->>FE: Select show & confirm booking
    FE->>API: POST /api/bookings { userId, showId, totalAmount }
    API-->>FE: 201 Created { id, bookingReference: "BK-...", status: "CONFIRMED", ... }

    User->>FE: View "My Bookings"
    FE->>API: GET /api/bookings?userId=1
    API-->>FE: 200 OK [ BookingResponse... ]

    User->>FE: Cancel a booking
    FE->>API: PATCH /api/bookings/{reference}/cancel
    API-->>FE: 200 OK { ..., status: "CANCELLED" }
```

---

## 5. API Reference

Base URL: `http://localhost:8080`

### Authentication (`/api/auth`)
| Method | Endpoint | Auth | Description | Success | Errors |
|---|---|---|---|---|---|
| `POST` | `/api/auth/register` | No | Register a new user and issue Bearer token | `201 Created` (`AuthResponse`) | `400`, `409` |
| `POST` | `/api/auth/login` | No | Authenticate user and issue Bearer token | `200 OK` (`AuthResponse`) | `400`, `401` |
| `GET` | `/api/auth/me` | `Bearer` | Get current user profile | `200 OK` (`UserProfileResponse`) | `401`, `404` |
| `POST` | `/api/auth/logout` | `Bearer` | Invalidate current Bearer token | `204 No Content` | `401` |

### Movies (`/api/movies`)
| Method | Endpoint | Query / Path Params | Description | Success | Errors |
|---|---|---|---|---|---|
| `GET` | `/api/movies` | `?status=ACTIVE` or `?genre=Sci-Fi` | List movies (optional filter) | `200 OK` (`MovieResponse[]`) | `400` |
| `GET` | `/api/movies/{id}` | `id` (Long) | Get movie details by ID | `200 OK` (`MovieResponse`) | `400`, `404` |
| `POST` | `/api/movies` | — | Create a new movie | `201 Created` (`MovieResponse`) | `400` |
| `PUT` | `/api/movies/{id}` | `id` (Long) | Update an existing movie | `200 OK` (`MovieResponse`) | `400`, `404` |
| `DELETE` | `/api/movies/{id}` | `id` (Long) | Delete a movie | `204 No Content` | `400`, `404` |

### Theatres (`/api/theatres`)
| Method | Endpoint | Query / Path Params | Description | Success | Errors |
|---|---|---|---|---|---|
| `GET` | `/api/theatres` | `?city=Bengaluru` | List theatres (optional city filter) | `200 OK` (`TheatreResponse[]`) | — |
| `GET` | `/api/theatres/{id}` | `id` (Long) | Get theatre details by ID | `200 OK` (`TheatreResponse`) | `400`, `404` |
| `POST` | `/api/theatres` | — | Register a new theatre | `201 Created` (`TheatreResponse`) | `400` |

### Shows (`/api/shows`)
| Method | Endpoint | Query / Path Params | Description | Success | Errors |
|---|---|---|---|---|---|
| `GET` | `/api/shows` | `?movieId=1` | List scheduled shows (optional movie filter) | `200 OK` (`ShowResponse[]`) | `400` |
| `GET` | `/api/shows/{id}` | `id` (Long) | Get show details by ID | `200 OK` (`ShowResponse`) | `400`, `404` |
| `POST` | `/api/shows` | — | Schedule a showtime (`endTime` > `startTime`) | `201 Created` (`ShowResponse`) | `400`, `404` |

### Bookings (`/api/bookings`)
| Method | Endpoint | Query / Path Params | Description | Success | Errors |
|---|---|---|---|---|---|
| `GET` | `/api/bookings` | `?userId=1` | List bookings (optional user filter) | `200 OK` (`BookingResponse[]`) | `400` |
| `GET` | `/api/bookings/{reference}` | `reference` (e.g. `BK-DEMO0001`) | Get booking by reference code | `200 OK` (`BookingResponse`) | `404` |
| `POST` | `/api/bookings` | — | Create a ticket booking | `201 Created` (`BookingResponse`) | `400`, `404` |
| `PATCH` | `/api/bookings/{reference}/cancel` | `reference` (e.g. `BK-DEMO0001`) | Cancel an active booking | `200 OK` (`BookingResponse`) | `404`, `409` |

---

## 6. Request & Response Payloads

### Login Request & Auth Response
```json
// POST /api/auth/login
{
  "email": "demo@moviebookingsystem.local",
  "password": "demo123"
}
```
```json
// 200 OK
{
  "token": "mbs_9f3c2e1b8a7d4c5e9a1b2c3d4e5f6a7b",
  "tokenType": "Bearer",
  "userId": 1,
  "email": "demo@moviebookingsystem.local",
  "fullName": "Demo Customer",
  "role": "CUSTOMER",
  "issuedAt": "2026-12-17T10:35:00"
}
```

### Create Booking Request & Response
```json
// POST /api/bookings
{
  "userId": 1,
  "showId": 1,
  "totalAmount": 500.00
}
```
```json
// 201 Created
{
  "id": 2,
  "bookingReference": "BK-4A7F91C2",
  "userId": 1,
  "userFullName": "Demo Customer",
  "showId": 1,
  "movieTitle": "Inception",
  "totalAmount": 500.00,
  "status": "CONFIRMED",
  "createdAt": "2026-12-17T10:40:12"
}
```

### Standard Error Response Contract
All error responses (`400`, `401`, `404`, `409`, `500`) share a consistent `ErrorResponse` JSON structure:
```json
{
  "timestamp": "2026-12-17T10:15:30",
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
*(Note: `fieldErrors` is omitted when the error is not a bean-validation failure.)*

---

## 7. Frontend Integration Notes
- **CORS:** `WebConfig` allows `/api/**` requests from `http://localhost:3000`, `http://localhost:4200`, and `http://localhost:5173` (configurable via `app.cors.allowed-origins`).
- **Date/Time Format:** ISO-8601 (`YYYY-MM-DD` for `releaseDate`, `YYYY-MM-DDTHH:mm:ss` for `startTime`, `endTime`, `createdAt`, `issuedAt`).
- **Enums:**
  - `UserRole`: `CUSTOMER`, `ADMIN`, `THEATRE_MANAGER`
  - `MovieStatus`: `ACTIVE`, `INACTIVE`
  - `ShowStatus`: `SCHEDULED`, `CANCELLED`, `COMPLETED`
  - `BookingStatus`: `PENDING`, `CONFIRMED`, `CANCELLED`, `EXPIRED`
