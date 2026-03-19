package com.moviebooking.movie_booking_system.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.moviebooking.movie_booking_system.entity.Show;
import com.moviebooking.movie_booking_system.service.ShowService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/shows")
@RequiredArgsConstructor
public class ShowController {

    private final ShowService showService;

    public ShowController(ShowService showService) {
		super();
		this.showService = showService;
	}

    @GetMapping("/test")
    public String test() {
        return "Working";
    }


	@GetMapping
    public List<Show> getShows(
            @RequestParam Long movieId,
            @RequestParam String city,
            @RequestParam String date) {

        return showService.getShows(
                movieId,
                city,
                LocalDate.parse(date));
    }
}
