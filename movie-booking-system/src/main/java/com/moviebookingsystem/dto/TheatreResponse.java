package com.moviebookingsystem.dto;

import com.moviebookingsystem.model.Theatre;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Theatre details response")
public record TheatreResponse(
        @Schema(description = "Unique theatre ID", example = "1")
        Long id,

        @Schema(description = "Theatre name", example = "PVR IMAX")
        String name,

        @Schema(description = "City where the theatre is located", example = "Bengaluru")
        String city,

        @Schema(description = "Street address", example = "Forum Mall, Koramangala")
        String address
) {
    public static TheatreResponse from(Theatre theatre) {
        return new TheatreResponse(
                theatre.getId(),
                theatre.getName(),
                theatre.getCity(),
                theatre.getAddress()
        );
    }
}
