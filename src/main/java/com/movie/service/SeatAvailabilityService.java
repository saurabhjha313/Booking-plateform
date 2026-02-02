package com.movie.service;

import com.movie.model.Seat;
import com.movie.model.Show;

import java.util.List;
import java.util.stream.Collectors;

public class SeatAvailabilityService
{
    public boolean areSeatsAvailable(Show show, List<String> seatNumbers) {

        return show.getSeats().stream()
                .filter(seat -> seatNumbers.contains(seat.getSeatNumber()))
                .allMatch(Seat::isAvailable);
    }

    public List<Seat> lockSeats(Show show, List<String> seatNumbers) {

        List<Seat> selectedSeats = show.getSeats().stream()
                .filter(seat -> seatNumbers.contains(seat.getSeatNumber()))
                .collect(Collectors.toList());

        selectedSeats.forEach(Seat::book);
        return selectedSeats;
    }
}
