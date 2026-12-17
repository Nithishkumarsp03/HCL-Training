package com.moviebookingsystem.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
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
                                REST APIs for managing movies, theatres, shows, and ticket bookings.
                                
                                **Postman Import:** Import `http://localhost:%s/v3/api-docs` (JSON) or `http://localhost:%s/v3/api-docs.yaml` (YAML) directly in Postman.
                                
                                **Seeded Sample Data (on startup):**
                                - Movies: `1` (Inception), `2` (Interstellar)
                                - Theatre: `1` (PVR IMAX, Bengaluru) | Screen: `1` (IMAX Screen 1)
                                - Shows: `1`, `2`
                                - User: `1` (Demo Customer)
                                - Booking Reference: `BK-DEMO0001`
                                """.formatted(serverPort, serverPort))
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Movie Booking System")
                                .email("support@moviebookingsystem.local")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:" + serverPort)
                                .description("Local Development Server")))
                .tags(List.of(
                        new Tag().name("Movies").description("Endpoints for browsing and managing movies"),
                        new Tag().name("Theatres").description("Endpoints for browsing and managing theatres"),
                        new Tag().name("Shows").description("Endpoints for browsing and scheduling movie shows"),
                        new Tag().name("Bookings").description("Endpoints for creating, viewing, and cancelling ticket bookings")));
    }
}
