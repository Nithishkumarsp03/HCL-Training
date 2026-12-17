package com.moviebookingsystem.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Request payload for creating a theatre")
public record TheatreRequest(
        @NotBlank(message = "Theatre name is required")
        @Schema(example = "PVR IMAX")
        String name,

        @NotBlank(message = "City is required")
        @Schema(example = "Bengaluru")
        String city,

        @Schema(example = "Forum Mall, Koramangala")
        String address
) {
}
