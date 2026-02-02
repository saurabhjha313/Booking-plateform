package com.movie.service;

import com.movie.model.BookingRequest;
import com.movie.service.discount.api.DiscountStrategy;

import java.util.List;

public class PricingService
{
    private List<DiscountStrategy> discountStrategies;

    public PricingService(List<DiscountStrategy> discountStrategies) {
        this.discountStrategies = discountStrategies;
    }

    public double calculateFinalAmount(BookingRequest request) {

        double totalAmount =
                request.getShow().getTicketPrice() * request.getNumberOfTickets();

        for (DiscountStrategy discount : discountStrategies) {
            if (discount.isEligible(request)) {
                totalAmount = discount.applyDiscount(request, totalAmount);
            }
        }

        return totalAmount;
    }
}
