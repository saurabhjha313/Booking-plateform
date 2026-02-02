package com.movie.service;

import com.movie.model.Booking;
import com.movie.model.BookingRequest;
import com.movie.model.Seat;

import java.util.List;
import java.util.UUID;

public class BookingService
{
    private SeatAvailabilityService seatService;
    private PricingService pricingService;

    public BookingService(
            SeatAvailabilityService seatService,
            PricingService pricingService
    ) {
        this.seatService = seatService;
        this.pricingService = pricingService;
    }

    public Booking bookTickets(BookingRequest request) {

        // Validate seat availability
        if (!seatService.areSeatsAvailable(request.getShow(), request.getSeatNumbers())) {
            throw new RuntimeException("One or more selected seats are not available");
        }

        // Lock seats
        List<Seat> bookedSeats =
                seatService.lockSeats(request.getShow(), request.getSeatNumbers());

        // Calculate final amount with offers
        double finalAmount = pricingService.calculateFinalAmount(request);

        // Create booking
        return new Booking(
                UUID.randomUUID().toString(),
                request.getTheatre(),
                request.getShow(),
                bookedSeats,
                finalAmount
        );
    }
}
