package com.moviebookingsystem.service;

import com.moviebookingsystem.common.enums.MovieStatus;
import com.moviebookingsystem.dto.MovieRequest;
import com.moviebookingsystem.dto.MovieResponse;

import java.util.List;

/**
 * Service contract for managing movies in the catalog.
 */
public interface MovieService {

    List<MovieResponse> getMovies(MovieStatus status, String genre);

    MovieResponse getMovieById(Long id);

    MovieResponse createMovie(MovieRequest request);

    MovieResponse updateMovie(Long id, MovieRequest request);

    void deleteMovie(Long id);
}
