package com.moviebookingsystem.mapper;

import com.moviebookingsystem.common.enums.ShowStatus;
import com.moviebookingsystem.dto.ShowRequest;
import com.moviebookingsystem.dto.ShowResponse;
import com.moviebookingsystem.model.Movie;
import com.moviebookingsystem.model.MovieShow;
import com.moviebookingsystem.model.Screen;
import org.springframework.stereotype.Component;

/**
 * Maps between {@link MovieShow} entities and show DTOs.
 */
@Component
public class ShowMapper {

    public ShowResponse toResponse(MovieShow show) {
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

    public MovieShow toEntity(ShowRequest request, Movie movie, Screen screen) {
        return MovieShow.builder()
                .movie(movie)
                .screen(screen)
                .startTime(request.startTime())
                .endTime(request.endTime())
                .status(ShowStatus.SCHEDULED)
                .build();
    }
}
