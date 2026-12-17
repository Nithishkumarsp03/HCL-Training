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
                                REST APIs for authentication, movies, theatres, shows, and ticket bookings.
                                
                                ### Frontend Integration Flow
                                1. **Authenticate**: Call `POST /api/auth/register` or `POST /api/auth/login` to obtain a Bearer `token` and `userId`. Click **Authorize** above and paste the token to call protected endpoints (`GET /api/auth/me`, `POST /api/auth/logout`).
                                2. **Browse Catalog**: Fetch active movies (`GET /api/movies?status=ACTIVE`), theatres (`GET /api/theatres?city=Bengaluru`), and showtimes for a movie (`GET /api/shows?movieId=1`).
                                3. **Create & Manage Bookings**: Submit `POST /api/bookings` with `userId`, `showId`, and `totalAmount` to receive a `bookingReference` (e.g. `BK-...`). Retrieve bookings via `GET /api/bookings/{reference}` or `GET /api/bookings?userId=1`, and cancel via `PATCH /api/bookings/{reference}/cancel`.
                                
                                ### Standard Error Contract
                                All `4xx`/`5xx` errors return `ErrorResponse` (`timestamp`, `status`, `error`, `message`, `path`, and optional `fieldErrors` map for validation failures):
                                - `400 Bad Request` — Bean validation failure, malformed JSON, or invalid parameter/time range
                                - `401 Unauthorized` — Invalid credentials or missing/expired Bearer token
                                - `404 Not Found` — Requested movie, theatre, show, user, or booking reference does not exist
                                - `409 Conflict` — Duplicate email registration or cancelling an already cancelled booking
                                
                                ### Postman Import
                                Import `http://localhost:%s/v3/api-docs` (JSON) or `http://localhost:%s/v3/api-docs.yaml` (YAML) directly in Postman.
                                
                                ### Seeded Sample Data (on startup)
                                - **Demo Login**: `demo@moviebookingsystem.local` / `demo123` (`userId = 1`)
                                - **Movies**: `1` (Inception), `2` (Interstellar)
                                - **Theatre & Screen**: `1` (PVR IMAX, Bengaluru) / `1` (IMAX Screen 1)
                                - **Shows**: `1`, `2`
                                - **Booking Reference**: `BK-DEMO0001`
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
                                .bearerFormat("Token")
                                .description("Paste the token returned by POST /api/auth/login or POST /api/auth/register")))
                .tags(List.of(
                        new Tag().name("Authentication").description("User registration, login, current profile lookup, and logout"),
                        new Tag().name("Movies").description("Browse, filter, create, update, and delete movies"),
                        new Tag().name("Theatres").description("Browse, filter by city, and register theatres"),
                        new Tag().name("Shows").description("Browse showtimes by movie and schedule new shows"),
                        new Tag().name("Bookings").description("Create, view, list by user, and cancel ticket bookings")));
    }
}
