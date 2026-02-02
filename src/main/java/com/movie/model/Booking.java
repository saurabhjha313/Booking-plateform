package com.movie.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class Booking
{
    private String bookingId;
    private Theatre theatre;
    private Show show;
    private List<Seat> seats;
    private double totalAmount;
}
