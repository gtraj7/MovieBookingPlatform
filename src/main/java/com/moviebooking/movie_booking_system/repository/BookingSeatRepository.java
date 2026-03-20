package com.moviebooking.movie_booking_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.moviebooking.movie_booking_system.entity.BookingSeat;

public interface BookingSeatRepository extends JpaRepository<BookingSeat, Long> {
	boolean existsBySeatNumberAndBooking_Show_Id(String seatNumber, Long showId);
}