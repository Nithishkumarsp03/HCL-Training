package com.moviebookingsystem.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Schema(description = "Request payload for scheduling a movie show")
public record ShowRequest(
        @NotNull(message = "Movie ID is required")
        @Schema(example = "1")
        Long movieId,

        @NotNull(message = "Screen ID is required")
        @Schema(example = "1")
        Long screenId,

        @NotNull(message = "Start time is required")
        @Schema(example = "2026-12-20T18:30:00")
        LocalDateTime startTime,

        @NotNull(message = "End time is required")
        @Schema(example = "2026-12-20T21:00:00")
        LocalDateTime endTime
) {
}
