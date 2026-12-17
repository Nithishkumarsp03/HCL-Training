package com.moviebookingsystem.mapper;

import com.moviebookingsystem.common.enums.BookingStatus;
import com.moviebookingsystem.dto.BookingRequest;
import com.moviebookingsystem.dto.BookingResponse;
import com.moviebookingsystem.model.Booking;
import com.moviebookingsystem.model.MovieShow;
import com.moviebookingsystem.model.User;
import org.springframework.stereotype.Component;

/**
 * Maps between {@link Booking} entities and booking DTOs.
 */
@Component
public class BookingMapper {

    public BookingResponse toResponse(Booking booking) {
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

    public Booking toEntity(BookingRequest request, User user, MovieShow show, String bookingReference) {
        return Booking.builder()
                .bookingReference(bookingReference)
                .user(user)
                .movieShow(show)
                .totalAmount(request.totalAmount())
                .status(BookingStatus.CONFIRMED)
                .build();
    }
}
