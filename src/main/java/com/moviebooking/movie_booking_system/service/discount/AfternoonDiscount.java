package com.moviebooking.movie_booking_system.service.discount;

import com.moviebooking.movie_booking_system.entity.Show;
import org.springframework.stereotype.Component;

@Component
public class AfternoonDiscount implements DiscountStrategy {

    @Override
    public double applyDiscount(double total, int seatCount, Show show) {

        int hour = show.getShowTime().getHour();

        if (hour >= 12 && hour <= 16) {
            return total * 0.8;
        }

        return total;
    }
}