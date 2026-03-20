package com.moviebooking.movie_booking_system.service.discount;

import com.moviebooking.movie_booking_system.entity.Show;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DiscountService {

    private final List<DiscountStrategy> strategies;

    public DiscountService(List<DiscountStrategy> strategies) {
        this.strategies = strategies;
    }

    public double applyDiscounts(double total, int seatCount, Show show) {

        for (DiscountStrategy strategy : strategies) {
            total = strategy.applyDiscount(total, seatCount, show);
        }

        return total;
    }
}