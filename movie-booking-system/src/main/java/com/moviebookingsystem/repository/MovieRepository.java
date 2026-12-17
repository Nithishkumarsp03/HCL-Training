package com.moviebookingsystem.repository;

import com.moviebookingsystem.common.enums.MovieStatus;
import com.moviebookingsystem.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    List<Movie> findByStatus(MovieStatus status);
    List<Movie> findByGenreIgnoreCase(String genre);
}
