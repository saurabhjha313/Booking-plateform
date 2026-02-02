package com.movie.model;

import lombok.Data;

import java.util.List;

@Data
public class BookingRequest
{
    private Theatre theatre;
    private Show show;
    private List<String> seatNumbers;

    public int getNumberOfTickets() {
        return seatNumbers.size();
    }
}
