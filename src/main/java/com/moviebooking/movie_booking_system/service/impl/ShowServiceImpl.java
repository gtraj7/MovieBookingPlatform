package com.moviebooking.movie_booking_system.service.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.moviebooking.movie_booking_system.entity.Show;
import com.moviebooking.movie_booking_system.repository.ShowRepository;
import com.moviebooking.movie_booking_system.service.ShowService;

@Service
public class ShowServiceImpl implements ShowService {

    private final ShowRepository showRepository;
    
    public ShowServiceImpl(ShowRepository showRepository) {
        this.showRepository = showRepository;
    }

    @Override
    public List<Show> getShows(Long movieId, String city, LocalDate date) {

        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.atTime(23, 59);

        return showRepository.findByMovieIdAndTheatreCityAndShowTimeBetween(
                movieId, city, start, end);
    }
}