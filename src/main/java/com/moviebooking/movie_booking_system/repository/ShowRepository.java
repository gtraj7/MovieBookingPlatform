package com.moviebooking.movie_booking_system.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.moviebooking.movie_booking_system.entity.Show;

public interface ShowRepository extends JpaRepository<Show, Long> {
	
	List<Show> findByMovieIdAndTheatreCityAndShowTimeBetween(
		    Long movieId,
		    String city,
		    LocalDateTime start,
		    LocalDateTime end
		);
}
