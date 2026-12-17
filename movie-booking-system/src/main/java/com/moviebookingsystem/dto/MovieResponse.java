package com.moviebookingsystem.dto;

import com.moviebookingsystem.common.enums.MovieStatus;
import com.moviebookingsystem.model.Movie;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Schema(description = "Movie details response")
public record MovieResponse(
        @Schema(description = "Unique movie ID", example = "1")
        Long id,

        @Schema(description = "Movie title", example = "Inception")
        String title,

        @Schema(description = "Short synopsis of the movie", example = "A thief who steals corporate secrets through dream-sharing technology.")
        String description,

        @Schema(description = "Runtime in minutes", example = "148")
        Integer durationMinutes,

        @Schema(description = "Primary language", example = "English")
        String language,

        @Schema(description = "Genre", example = "Sci-Fi")
        String genre,

        @Schema(description = "Theatrical release date", example = "2010-07-16")
        LocalDate releaseDate,

        @Schema(description = "Poster image URL", example = "https://example.com/posters/inception.jpg")
        String posterUrl,

        @Schema(description = "Current catalog status", example = "ACTIVE")
        MovieStatus status
) {
    public static MovieResponse from(Movie movie) {
        return new MovieResponse(
                movie.getId(),
                movie.getTitle(),
                movie.getDescription(),
                movie.getDurationMinutes(),
                movie.getLanguage(),
                movie.getGenre(),
                movie.getReleaseDate(),
                movie.getPosterUrl(),
                movie.getStatus()
        );
    }
}
