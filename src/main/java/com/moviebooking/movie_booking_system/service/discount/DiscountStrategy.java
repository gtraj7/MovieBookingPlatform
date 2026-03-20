package com.moviebooking.movie_booking_system.service.discount;

import com.moviebooking.movie_booking_system.entity.Show;

public interface DiscountStrategy {
	
	double applyDiscount(double total, int seatCount, Show show);
}
