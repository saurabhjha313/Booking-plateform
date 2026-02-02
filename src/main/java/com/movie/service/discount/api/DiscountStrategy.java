package com.movie.service.discount.api;

import com.movie.model.BookingRequest;

public interface DiscountStrategy {

    boolean isEligible(BookingRequest request);

    double applyDiscount(BookingRequest request, double totalAmount);
}
