package com.movie.model;

import lombok.Data;

@Data
public class Seat
{
    private String seatNumber;
    private SeatStatus status;

    public boolean isAvailable() {
        return status == SeatStatus.AVAILABLE;
    }

    public void book() {
        this.status = SeatStatus.BOOKED;
    }
}
