package com.moviebookingsystem.service;

import com.moviebookingsystem.dto.BookingRequest;
import com.moviebookingsystem.dto.BookingResponse;

import java.util.List;

/**
 * Service contract for creating, retrieving, and cancelling ticket bookings.
 */
public interface BookingService {

    List<BookingResponse> getBookings(Long userId);

    BookingResponse getBookingByReference(String reference);

    BookingResponse createBooking(BookingRequest request);

    BookingResponse cancelBooking(String reference);
}
