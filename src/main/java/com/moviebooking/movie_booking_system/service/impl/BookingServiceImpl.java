package com.moviebooking.movie_booking_system.service.impl;

import java.util.HashSet;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.moviebooking.movie_booking_system.dto.BookingRequest;
import com.moviebooking.movie_booking_system.entity.Booking;
import com.moviebooking.movie_booking_system.entity.BookingSeat;
import com.moviebooking.movie_booking_system.entity.Show;
import com.moviebooking.movie_booking_system.exception.ResourceNotFoundException;
import com.moviebooking.movie_booking_system.exception.SeatAlreadyBookedException;
import com.moviebooking.movie_booking_system.repository.BookingRepository;
import com.moviebooking.movie_booking_system.repository.BookingSeatRepository;
import com.moviebooking.movie_booking_system.repository.ShowRepository;
import com.moviebooking.movie_booking_system.service.BookingService;
import com.moviebooking.movie_booking_system.service.discount.DiscountService;

import jakarta.transaction.Transactional;

@Service
public class BookingServiceImpl implements BookingService {

    private final ShowRepository showRepository;
    private final BookingRepository bookingRepository;
    private final DiscountService discountService;
    private final BookingSeatRepository bookingSeatRepository;

    private final Set<String> lockedSeats = new HashSet<>();

    public BookingServiceImpl(ShowRepository showRepository,
                              BookingRepository bookingRepository,
                              BookingSeatRepository bookingSeatRepository,
                              DiscountService discountService) {
        this.showRepository = showRepository;
        this.bookingRepository = bookingRepository;
        this.bookingSeatRepository = bookingSeatRepository;
        this.discountService = discountService;
    }

    @Override
    @Transactional
    public Booking bookTickets(BookingRequest request) {

        Show show = showRepository.findById(request.getShowId())
        		.orElseThrow(() -> new ResourceNotFoundException("Show not found"));

        //  Seat locking
        for (String seat : request.getSeats()) {
            String key = show.getId() + "_" + seat;
            
            boolean alreadyBooked = bookingSeatRepository
                    .existsBySeatNumberAndBooking_Show_Id(seat, show.getId());

            if (alreadyBooked) {
                throw new SeatAlreadyBookedException("Seat already booked: " + seat);
            }

            // in-memory lock (for same request concurrency)
            if (lockedSeats.contains(key)) {
                throw new SeatAlreadyBookedException("Seat already locked: " + seat);
            }

            lockedSeats.add(key);
        }

        // Price calculation
        double total = show.getPrice() * request.getSeats().size();

        total = discountService.applyDiscounts(
                total,
                request.getSeats().size(),
                show
        );

        // Save booking
        Booking booking = new Booking();
        booking.setUserId(request.getUserId());
        booking.setShow(show);
        booking.setTotalAmount(total);
        booking.setStatus("CONFIRMED");

        bookingRepository.save(booking);

        // Save seats
        for (String seat : request.getSeats()) {
            BookingSeat bs = new BookingSeat();
            bs.setBooking(booking);
            bs.setSeatNumber(seat);
            bookingSeatRepository.save(bs);
        }

        return booking;
    }

    private double applyDiscount(double total, int seatCount, Show show) {

        // 50% off on 3rd ticket
        if (seatCount >= 3) {
            total -= show.getPrice() * 0.5;
        }

        // Afternoon discount
        int hour = show.getShowTime().getHour();
        if (hour >= 12 && hour <= 16) {
            total *= 0.8;
        }

        return total;
    }
}