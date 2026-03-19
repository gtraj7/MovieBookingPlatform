package com.moviebooking.movie_booking_system.service;

import java.time.LocalDate;
import java.util.List;

import com.moviebooking.movie_booking_system.entity.Show;

public interface ShowService {
	
	public List<Show> getShows(Long movieId, String city, LocalDate date);
	
}
