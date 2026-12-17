package com.moviebookingsystem.service.impl;

import com.moviebookingsystem.common.enums.MovieStatus;
import com.moviebookingsystem.dto.MovieRequest;
import com.moviebookingsystem.dto.MovieResponse;
import com.moviebookingsystem.exception.ResourceNotFoundException;
import com.moviebookingsystem.mapper.MovieMapper;
import com.moviebookingsystem.model.Movie;
import com.moviebookingsystem.repository.MovieRepository;
import com.moviebookingsystem.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;
    private final MovieMapper movieMapper;

    @Override
    @Transactional(readOnly = true)
    public List<MovieResponse> getMovies(MovieStatus status, String genre) {
        List<Movie> movies;
        if (status != null) {
            movies = movieRepository.findByStatus(status);
        } else if (genre != null && !genre.isBlank()) {
            movies = movieRepository.findByGenreIgnoreCase(genre.trim());
        } else {
            movies = movieRepository.findAll();
        }
        return movies.stream().map(movieMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public MovieResponse getMovieById(Long id) {
        return movieMapper.toResponse(findMovieOrThrow(id));
    }

    @Override
    @Transactional
    public MovieResponse createMovie(MovieRequest request) {
        Movie movie = movieMapper.toEntity(request);
        return movieMapper.toResponse(movieRepository.save(movie));
    }

    @Override
    @Transactional
    public MovieResponse updateMovie(Long id, MovieRequest request) {
        Movie movie = findMovieOrThrow(id);
        movieMapper.updateEntity(movie, request);
        return movieMapper.toResponse(movieRepository.save(movie));
    }

    @Override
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
