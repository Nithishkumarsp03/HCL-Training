package com.moviebookingsystem.service;

import com.moviebookingsystem.common.enums.MovieStatus;
import com.moviebookingsystem.dto.MovieRequest;
import com.moviebookingsystem.dto.MovieResponse;
import com.moviebookingsystem.exception.ResourceNotFoundException;
import com.moviebookingsystem.model.Movie;
import com.moviebookingsystem.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;

    @Transactional(readOnly = true)
    public List<MovieResponse> getMovies(MovieStatus status, String genre) {
        List<Movie> movies;
        if (status != null) {
            movies = movieRepository.findByStatus(status);
        } else if (genre != null && !genre.isBlank()) {
            movies = movieRepository.findByGenreIgnoreCase(genre);
        } else {
            movies = movieRepository.findAll();
        }
        return movies.stream().map(MovieResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public MovieResponse getMovieById(Long id) {
        Movie movie = findMovieOrThrow(id);
        return MovieResponse.from(movie);
    }

    @Transactional
    public MovieResponse createMovie(MovieRequest request) {
        Movie movie = Movie.builder()
                .title(request.title())
                .description(request.description())
                .durationMinutes(request.durationMinutes())
                .language(request.language())
                .genre(request.genre())
                .releaseDate(request.releaseDate())
                .posterUrl(request.posterUrl())
                .status(request.status() != null ? request.status() : MovieStatus.ACTIVE)
                .build();
        return MovieResponse.from(movieRepository.save(movie));
    }

    @Transactional
    public MovieResponse updateMovie(Long id, MovieRequest request) {
        Movie movie = findMovieOrThrow(id);
        movie.setTitle(request.title());
        movie.setDescription(request.description());
        movie.setDurationMinutes(request.durationMinutes());
        movie.setLanguage(request.language());
        movie.setGenre(request.genre());
        movie.setReleaseDate(request.releaseDate());
        movie.setPosterUrl(request.posterUrl());
        if (request.status() != null) {
            movie.setStatus(request.status());
        }
        return MovieResponse.from(movieRepository.save(movie));
    }

    @Transactional
    public void deleteMovie(Long id) {
        Movie movie = findMovieOrThrow(id);
        movieRepository.delete(movie);
    }

    private Movie findMovieOrThrow(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id: " + id));
    }
}
