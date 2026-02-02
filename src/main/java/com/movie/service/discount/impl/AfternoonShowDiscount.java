package com.movie.service.discount.impl;

import com.movie.model.BookingRequest;
import com.movie.service.discount.api.DiscountStrategy;

import java.time.LocalTime;

public class AfternoonShowDiscount implements DiscountStrategy
{
    private static final double DISCOUNT_MULTIPLIER = 0.8;

    @Override
    public boolean isEligible(BookingRequest request) {
        LocalTime showTime = request.getShow().getShowTime();

        return !showTime.isBefore(LocalTime.NOON)
                && showTime.isBefore(LocalTime.of(17, 0));
    }

    @Override
    public double applyDiscount(BookingRequest request, double totalAmount) {
        return totalAmount * DISCOUNT_MULTIPLIER;
    }
}
