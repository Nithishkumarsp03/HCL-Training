package com.moviebookingsystem.dto;

import com.moviebookingsystem.common.enums.BookingStatus;
import com.moviebookingsystem.model.Booking;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "Booking details response")
public record BookingResponse(
        @Schema(description = "Unique booking ID", example = "1")
        Long id,

        @Schema(description = "Booking reference code", example = "BK-DEMO0001")
        String bookingReference,

        @Schema(description = "Customer user ID", example = "1")
        Long userId,

        @Schema(description = "Customer full name", example = "Demo Customer")
        String userFullName,

        @Schema(description = "Scheduled show ID", example = "1")
        Long showId,

        @Schema(description = "Movie title for the show", example = "Inception")
        String movieTitle,

        @Schema(description = "Total booking amount", example = "450.00")
        BigDecimal totalAmount,

        @Schema(description = "Current booking status", example = "CONFIRMED")
        BookingStatus status,

        @Schema(description = "Booking creation timestamp", example = "2026-12-17T09:50:00")
        LocalDateTime createdAt
) {
    public static BookingResponse from(Booking booking) {
        return new BookingResponse(
                booking.getId(),
                booking.getBookingReference(),
                booking.getUser().getId(),
                booking.getUser().getFullName(),
                booking.getMovieShow().getId(),
                booking.getMovieShow().getMovie().getTitle(),
                booking.getTotalAmount(),
                booking.getStatus(),
                booking.getCreatedAt()
        );
    }
}
