package com.moviebooking.movie_booking_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.moviebooking.movie_booking_system.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
	
}
