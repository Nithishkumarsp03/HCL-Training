package com.moviebookingsystem.service.impl;

import com.moviebookingsystem.dto.TheatreRequest;
import com.moviebookingsystem.dto.TheatreResponse;
import com.moviebookingsystem.exception.ResourceNotFoundException;
import com.moviebookingsystem.mapper.TheatreMapper;
import com.moviebookingsystem.model.Theatre;
import com.moviebookingsystem.repository.TheatreRepository;
import com.moviebookingsystem.service.TheatreService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TheatreServiceImpl implements TheatreService {

    private final TheatreRepository theatreRepository;
    private final TheatreMapper theatreMapper;

    @Override
    @Transactional(readOnly = true)
    public List<TheatreResponse> getTheatres(String city) {
        List<Theatre> theatres = (city != null && !city.isBlank())
                ? theatreRepository.findByCityIgnoreCase(city.trim())
                : theatreRepository.findAll();
        return theatres.stream().map(theatreMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TheatreResponse getTheatreById(Long id) {
        Theatre theatre = theatreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Theatre not found with id: " + id));
        return theatreMapper.toResponse(theatre);
    }

    @Override
    @Transactional
    public TheatreResponse createTheatre(TheatreRequest request) {
        Theatre theatre = theatreMapper.toEntity(request);
        return theatreMapper.toResponse(theatreRepository.save(theatre));
    }
}
