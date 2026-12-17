package com.moviebookingsystem.mapper;

import com.moviebookingsystem.dto.TheatreRequest;
import com.moviebookingsystem.dto.TheatreResponse;
import com.moviebookingsystem.model.Theatre;
import org.springframework.stereotype.Component;

/**
 * Maps between {@link Theatre} entities and theatre DTOs.
 */
@Component
public class TheatreMapper {

    public TheatreResponse toResponse(Theatre theatre) {
        return new TheatreResponse(
                theatre.getId(),
                theatre.getName(),
                theatre.getCity(),
                theatre.getAddress()
        );
    }

    public Theatre toEntity(TheatreRequest request) {
        return Theatre.builder()
                .name(request.name().trim())
                .city(request.city().trim())
                .address(request.address())
                .build();
    }
}
