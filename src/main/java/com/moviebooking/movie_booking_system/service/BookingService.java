package com.moviebooking.movie_booking_system.service;

import com.moviebooking.movie_booking_system.dto.BookingRequest;
import com.moviebooking.movie_booking_system.entity.Booking;

public interface BookingService {

    Booking bookTickets(BookingRequest request);
}