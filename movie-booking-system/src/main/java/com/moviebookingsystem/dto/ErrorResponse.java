package com.moviebookingsystem.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Standard API error response returned for all 4xx/5xx errors")
public record ErrorResponse(
        @Schema(description = "Timestamp when the error occurred", example = "2026-12-17T10:15:30")
        LocalDateTime timestamp,

        @Schema(description = "HTTP status code", example = "404")
        int status,

        @Schema(description = "HTTP error reason phrase", example = "Not Found")
        String error,

        @Schema(description = "Human-readable error summary", example = "Movie not found with id: 99")
        String message,

        @Schema(description = "Request URI path that triggered the error", example = "/api/movies/99")
        String path,

        @Schema(
                description = "Per-field validation errors (present on 400 validation failures)",
                example = "{\"email\": \"Email must be valid\", \"password\": \"Password must be at least 6 characters\"}"
        )
        Map<String, String> fieldErrors
) {
}
