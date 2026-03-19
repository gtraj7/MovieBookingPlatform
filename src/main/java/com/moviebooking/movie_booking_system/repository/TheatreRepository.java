package com.moviebooking.movie_booking_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.moviebooking.movie_booking_system.entity.Theatre;

public interface TheatreRepository extends JpaRepository<Theatre, Long> {
	
}
