package com.moviebookingsystem.service;

import com.moviebookingsystem.common.enums.BookingStatus;
import com.moviebookingsystem.dto.BookingRequest;
import com.moviebookingsystem.dto.BookingResponse;
import com.moviebookingsystem.exception.ResourceNotFoundException;
import com.moviebookingsystem.model.Booking;
import com.moviebookingsystem.model.MovieShow;
import com.moviebookingsystem.model.User;
import com.moviebookingsystem.repository.BookingRepository;
import com.moviebookingsystem.repository.MovieShowRepository;
import com.moviebookingsystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final MovieShowRepository movieShowRepository;

    @Transactional(readOnly = true)
    public List<BookingResponse> getBookings(Long userId) {
        List<Booking> bookings = (userId != null)
                ? bookingRepository.findByUserId(userId)
                : bookingRepository.findAll();
        return bookings.stream().map(BookingResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public BookingResponse getBookingByReference(String reference) {
        Booking booking = findByReferenceOrThrow(reference);
        return BookingResponse.from(booking);
    }

    @Transactional
    public BookingResponse createBooking(BookingRequest request) {
        User user = userRepository.findById(request.userId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + request.userId()));
        MovieShow show = movieShowRepository.findById(request.showId())
                .orElseThrow(() -> new ResourceNotFoundException("Show not found with id: " + request.showId()));

        String reference = "BK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Booking booking = Booking.builder()
                .bookingReference(reference)
                .user(user)
                .movieShow(show)
                .totalAmount(request.totalAmount())
                .status(BookingStatus.CONFIRMED)
                .build();
        return BookingResponse.from(bookingRepository.save(booking));
    }

    @Transactional
    public BookingResponse cancelBooking(String reference) {
        Booking booking = findByReferenceOrThrow(reference);
        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new IllegalArgumentException("Booking is already cancelled: " + reference);
        }
        booking.setStatus(BookingStatus.CANCELLED);
        return BookingResponse.from(bookingRepository.save(booking));
    }

    private Booking findByReferenceOrThrow(String reference) {
        return bookingRepository.findByBookingReference(reference)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with reference: " + reference));
    }
}
