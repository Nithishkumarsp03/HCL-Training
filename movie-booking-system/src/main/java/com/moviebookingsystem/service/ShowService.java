package com.moviebookingsystem.service;

import com.moviebookingsystem.dto.ShowRequest;
import com.moviebookingsystem.dto.ShowResponse;

import java.util.List;

/**
 * Service contract for managing movie shows.
 */
public interface ShowService {

    List<ShowResponse> getShows(Long movieId);

    ShowResponse getShowById(Long id);

    ShowResponse createShow(ShowRequest request);
}
