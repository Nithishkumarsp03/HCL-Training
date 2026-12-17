package com.moviebookingsystem.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Standard API error response")
public record ErrorResponse(
        @Schema(description = "Timestamp when the error occurred", example = "2026-12-17T10:15:30")
        LocalDateTime timestamp,

        @Schema(description = "HTTP status code", example = "404")
        int status,

        @Schema(description = "HTTP error reason phrase", example = "Not Found")
        String error,

        @Schema(description = "Detailed error message", example = "Movie not found with id: 99")
        String message
) {
}
