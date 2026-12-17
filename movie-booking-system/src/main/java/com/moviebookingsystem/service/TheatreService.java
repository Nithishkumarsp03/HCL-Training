package com.moviebookingsystem.service;

import com.moviebookingsystem.dto.TheatreRequest;
import com.moviebookingsystem.dto.TheatreResponse;

import java.util.List;

/**
 * Service contract for managing theatres.
 */
public interface TheatreService {

    List<TheatreResponse> getTheatres(String city);

    TheatreResponse getTheatreById(Long id);

    TheatreResponse createTheatre(TheatreRequest request);
}
