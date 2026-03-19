package com.moviebooking.movie_booking_system.controller;

import com.moviebooking.movie_booking_system.dto.BookingRequest;
import com.moviebooking.movie_booking_system.entity.Booking;
import com.moviebooking.movie_booking_system.service.BookingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public Booking book(@RequestBody BookingRequest request) {
        return bookingService.bookTickets(request);
    }
}