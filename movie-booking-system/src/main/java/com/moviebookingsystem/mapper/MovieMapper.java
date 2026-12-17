package com.moviebookingsystem.mapper;

import com.moviebookingsystem.common.enums.MovieStatus;
import com.moviebookingsystem.dto.MovieRequest;
import com.moviebookingsystem.dto.MovieResponse;
import com.moviebookingsystem.model.Movie;
import org.springframework.stereotype.Component;

/**
 * Maps between {@link Movie} entities and movie DTOs.
 */
@Component
public class MovieMapper {

    public MovieResponse toResponse(Movie movie) {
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

    public Movie toEntity(MovieRequest request) {
        return Movie.builder()
                .title(request.title().trim())
                .description(request.description())
                .durationMinutes(request.durationMinutes())
                .language(request.language())
                .genre(request.genre())
                .releaseDate(request.releaseDate())
                .posterUrl(request.posterUrl())
                .status(request.status() != null ? request.status() : MovieStatus.ACTIVE)
                .build();
    }

    public void updateEntity(Movie movie, MovieRequest request) {
        movie.setTitle(request.title().trim());
        movie.setDescription(request.description());
        movie.setDurationMinutes(request.durationMinutes());
        movie.setLanguage(request.language());
        movie.setGenre(request.genre());
        movie.setReleaseDate(request.releaseDate());
        movie.setPosterUrl(request.posterUrl());
        if (request.status() != null) {
            movie.setStatus(request.status());
        }
    }
}
