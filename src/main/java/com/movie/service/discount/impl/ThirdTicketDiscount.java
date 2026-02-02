package com.movie.service.discount.impl;

import com.movie.model.BookingRequest;
import com.movie.service.discount.api.DiscountStrategy;

public class ThirdTicketDiscount implements DiscountStrategy
{
    private static final double DISCOUNT_MULTIPLIER = 0.5;

    @Override
    public boolean isEligible(BookingRequest request) {
        return request.getNumberOfTickets() >= 3;
    }

    @Override
    public double applyDiscount(BookingRequest request, double totalAmount) {
        double singleTicketPrice = request.getShow().getTicketPrice();
        return totalAmount - (DISCOUNT_MULTIPLIER * singleTicketPrice);
    }
}
