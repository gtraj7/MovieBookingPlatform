package com.moviebooking.movie_booking_system.service.discount;

import com.moviebooking.movie_booking_system.entity.Show;
import org.springframework.stereotype.Component;

@Component
public class ThirdTicketDiscount implements DiscountStrategy {

    @Override
    public double applyDiscount(double total, int seatCount, Show show) {

        if (seatCount >= 3) {
            return total - (show.getPrice() * 0.5);
        }

        return total;
    }
}