package com.movie.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import lombok.Data;

@Data
public class Show
{
    private String movieName;
    private LocalDate date;
    private LocalTime showTime;
    private double ticketPrice;
    private List<Seat> seats;

}