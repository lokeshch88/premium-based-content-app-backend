package com.contentapp.service;

import java.util.List;

import com.contentapp.Dto.BookingRequest;
import com.contentapp.Dto.BookingResponse;
import com.contentapp.Entity.BookingStatus;

public interface BookingService {
    BookingResponse createBooking(Long userId, BookingRequest request);
    BookingResponse updateBookingStatus(Long bookingId, BookingStatus status);
    List<BookingResponse> getBookingsForUser(Long userId);
    List<BookingResponse> getAllBookings(); // Admin
    BookingResponse getBookingById(Long id);
    void cancelBooking(Long bookingId, Long userId);
}
