package com.moviebookingsystem.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Value("${server.port:8080}")
    private String serverPort;

    @Bean
    public OpenAPI movieBookingOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Movie Booking System API")
                        .description("""
                                REST APIs for authentication, movies, theatres, shows, and ticket bookings, secured by an HS256 JWT authentication middleware (`JwtAuthenticationFilter`).
                                
                                ### Authentication & Middleware Rules
                                - **Public Routes** (no JWT needed): `POST /api/auth/register`, `POST /api/auth/login`, `GET /api/movies/**`, `GET /api/theatres/**`, `GET /api/shows/**`.
                                - **Protected Routes** (`Authorization: Bearer <jwt>` required): `GET /api/auth/me`, `POST /api/auth/logout`, `POST/PUT/DELETE /api/movies/**`, `POST /api/theatres`, `POST /api/shows`, and all `/api/bookings/**` endpoints.
                                - Click **Authorize** above and paste the signed JWT (`eyJ...`) returned by `POST /api/auth/login` or `POST /api/auth/register`.
                                
                                ### Frontend Integration Flow
                                1. **Authenticate**: Call `POST /api/auth/login` or `POST /api/auth/register` to receive a signed HS256 JWT (`token`, `expiresInSeconds`, `userId`, `role`).
                                2. **Browse Catalog (Public)**: Fetch movies (`GET /api/movies?status=ACTIVE`), theatres (`GET /api/theatres?city=Bengaluru`), and showtimes (`GET /api/shows?movieId=1`).
                                3. **Create & Manage Bookings (Protected)**: Send `Authorization: Bearer <jwt>` with `POST /api/bookings`, `GET /api/bookings?userId=1`, `GET /api/bookings/{reference}`, and `PATCH /api/bookings/{reference}/cancel`.
                                4. **Logout**: Call `POST /api/auth/logout` with the Bearer JWT to revoke its `jti` immediately.
                                
                                ### Standard Error Contract
                                All `4xx`/`5xx` errors (including middleware `401` rejections) return `ErrorResponse` (`timestamp`, `status`, `error`, `message`, `path`, and optional `fieldErrors`):
                                - `400 Bad Request` — Bean validation failure, malformed JSON, or invalid parameter/time range
                                - `401 Unauthorized` — Invalid credentials, missing/malformed Bearer header, invalid signature, expired JWT, or revoked JWT
                                - `404 Not Found` — Requested movie, theatre, show, user, or booking reference does not exist
                                - `409 Conflict` — Duplicate email registration or cancelling an already cancelled booking
                                
                                ### Postman Import
                                Import `http://localhost:%s/v3/api-docs` (JSON) or `http://localhost:%s/v3/api-docs.yaml` (YAML) directly in Postman.
                                
                                ### Seeded Sample Data (20 records per model on startup)
                                - **Demo Customer**: `demo@moviebookingsystem.local` / `demo123` (`userId = 1`, `CUSTOMER`)
                                - **Admin**: `admin@moviebookingsystem.local` / `admin123` (`userId = 2`, `ADMIN`)
                                - **Theatre Manager**: `manager@moviebookingsystem.local` / `manager123` (`userId = 3`, `THEATRE_MANAGER`)
                                - **Catalog & Bookings**: 20 Movies (`1..20`), 20 Theatres (`1..20`), 20 Screens (`1..20`), 20 Seats (`1..20`), 20 Shows (`1..20`), 20 ShowSeats (`1..20`), 20 Bookings (`BK-DEMO0001..BK-DEMO0020`), 20 BookingSeats, 20 Payments (`PAY-DEMO0001..PAY-DEMO0020`)
                                """.formatted(serverPort, serverPort))
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Movie Booking System")
                                .email("support@moviebookingsystem.local")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:" + serverPort)
                                .description("Local Development Server")))
                .components(new Components()
                        .addSecuritySchemes("bearerAuth", new SecurityScheme()
                                .name("bearerAuth")
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                                .description("Paste the signed HS256 JWT returned by POST /api/auth/login or POST /api/auth/register")))
                .tags(List.of(
                        new Tag().name("Authentication").description("User registration, JWT login, current profile lookup, and token revocation"),
                        new Tag().name("Movies").description("Browse, filter (public), and create, update, or delete movies (JWT required)"),
                        new Tag().name("Theatres").description("Browse, filter by city (public), and register theatres (JWT required)"),
                        new Tag().name("Shows").description("Browse showtimes by movie (public) and schedule new shows (JWT required)"),
                        new Tag().name("Bookings").description("Create, view, list by user, and cancel ticket bookings (JWT required)")));
    }
}
