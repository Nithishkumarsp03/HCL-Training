package com.moviebookingsystem.service;

import com.moviebookingsystem.common.enums.ShowStatus;
import com.moviebookingsystem.dto.ShowRequest;
import com.moviebookingsystem.dto.ShowResponse;
import com.moviebookingsystem.exception.ResourceNotFoundException;
import com.moviebookingsystem.model.Movie;
import com.moviebookingsystem.model.MovieShow;
import com.moviebookingsystem.model.Screen;
import com.moviebookingsystem.repository.MovieRepository;
import com.moviebookingsystem.repository.MovieShowRepository;
import com.moviebookingsystem.repository.ScreenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ShowService {

    private final MovieShowRepository movieShowRepository;
    private final MovieRepository movieRepository;
    private final ScreenRepository screenRepository;

    @Transactional(readOnly = true)
    public List<ShowResponse> getShows(Long movieId) {
        List<MovieShow> shows = (movieId != null)
                ? movieShowRepository.findByMovieId(movieId)
                : movieShowRepository.findAll();
        return shows.stream().map(ShowResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public ShowResponse getShowById(Long id) {
        MovieShow show = movieShowRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Show not found with id: " + id));
        return ShowResponse.from(show);
    }

    @Transactional
    public ShowResponse createShow(ShowRequest request) {
        if (!request.endTime().isAfter(request.startTime())) {
            throw new IllegalArgumentException("Show endTime must be after startTime");
        }
        Movie movie = movieRepository.findById(request.movieId())
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id: " + request.movieId()));
        Screen screen = screenRepository.findById(request.screenId())
                .orElseThrow(() -> new ResourceNotFoundException("Screen not found with id: " + request.screenId()));

        MovieShow show = MovieShow.builder()
                .movie(movie)
                .screen(screen)
                .startTime(request.startTime())
                .endTime(request.endTime())
                .status(ShowStatus.SCHEDULED)
                .build();
        return ShowResponse.from(movieShowRepository.save(show));
    }
}
