package com.moviebookingsystem.dto;

import com.moviebookingsystem.common.enums.MovieStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

@Schema(description = "Request payload for creating or updating a movie")
public record MovieRequest(
        @NotBlank(message = "Title is required")
        @Schema(example = "Inception")
        String title,

        @Schema(example = "A thief who steals corporate secrets through dream-sharing technology.")
        String description,

        @Positive(message = "Duration must be positive")
        @Schema(example = "148")
        Integer durationMinutes,

        @Schema(example = "English")
        String language,

        @Schema(example = "Sci-Fi")
        String genre,

        @Schema(example = "2010-07-16")
        LocalDate releaseDate,

        @Schema(example = "https://example.com/posters/inception.jpg")
        String posterUrl,

        @Schema(example = "ACTIVE")
        MovieStatus status
) {
}
