package com.moviebookingsystem.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

@Schema(description = "Request payload for creating a ticket booking")
public record BookingRequest(
        @NotNull(message = "User ID is required")
        @Schema(example = "1")
        Long userId,

        @NotNull(message = "Show ID is required")
        @Schema(example = "1")
        Long showId,

        @NotNull(message = "Total amount is required")
        @Positive(message = "Total amount must be positive")
        @Schema(example = "500.00")
        BigDecimal totalAmount
) {
}
