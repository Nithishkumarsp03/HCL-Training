package com.moviebookingsystem.service;

import com.moviebookingsystem.dto.TheatreRequest;
import com.moviebookingsystem.dto.TheatreResponse;
import com.moviebookingsystem.exception.ResourceNotFoundException;
import com.moviebookingsystem.model.Theatre;
import com.moviebookingsystem.repository.TheatreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TheatreService {

    private final TheatreRepository theatreRepository;

    @Transactional(readOnly = true)
    public List<TheatreResponse> getTheatres(String city) {
        List<Theatre> theatres = (city != null && !city.isBlank())
                ? theatreRepository.findByCityIgnoreCase(city)
                : theatreRepository.findAll();
        return theatres.stream().map(TheatreResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public TheatreResponse getTheatreById(Long id) {
        Theatre theatre = theatreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Theatre not found with id: " + id));
        return TheatreResponse.from(theatre);
    }

    @Transactional
    public TheatreResponse createTheatre(TheatreRequest request) {
        Theatre theatre = Theatre.builder()
                .name(request.name())
                .city(request.city())
                .address(request.address())
                .build();
        return TheatreResponse.from(theatreRepository.save(theatre));
    }
}
