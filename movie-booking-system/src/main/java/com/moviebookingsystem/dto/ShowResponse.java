package com.moviebookingsystem.dto;

import com.moviebookingsystem.common.enums.ShowStatus;
import com.moviebookingsystem.model.MovieShow;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Movie show details response")
public record ShowResponse(
        @Schema(description = "Unique show ID", example = "1")
        Long id,

        @Schema(description = "Movie ID", example = "1")
        Long movieId,

        @Schema(description = "Movie title", example = "Inception")
        String movieTitle,

        @Schema(description = "Screen ID", example = "1")
        Long screenId,

        @Schema(description = "Screen name", example = "IMAX Screen 1")
        String screenName,

        @Schema(description = "Theatre name", example = "PVR IMAX")
        String theatreName,

        @Schema(description = "Show start timestamp", example = "2026-12-20T18:30:00")
        LocalDateTime startTime,

        @Schema(description = "Show end timestamp", example = "2026-12-20T21:00:00")
        LocalDateTime endTime,

        @Schema(description = "Show status", example = "SCHEDULED")
        ShowStatus status
) {
    public static ShowResponse from(MovieShow show) {
        return new ShowResponse(
                show.getId(),
                show.getMovie().getId(),
                show.getMovie().getTitle(),
                show.getScreen().getId(),
                show.getScreen().getName(),
                show.getScreen().getTheatre().getName(),
                show.getStartTime(),
                show.getEndTime(),
                show.getStatus()
        );
    }
}
