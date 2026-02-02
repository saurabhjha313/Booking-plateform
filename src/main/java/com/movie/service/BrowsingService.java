package com.movie.service;

import com.movie.model.Theatre;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class BrowsingService
{
    private List<Theatre> theatres;

    public BrowsingService(List<Theatre> theatres)
    {
        this.theatres = theatres;
    }

    public List<Theatre> browseTheatres(
            String city,
            String movieName,
            LocalDate date
    )
    {
        return theatres.stream()
                .filter(t -> t.getCity().equalsIgnoreCase(city))
                .filter(t -> t.getShows().stream().anyMatch(
                        s -> s.getMovieName().equalsIgnoreCase(movieName)
                                && s.getDate().equals(date)
                ))
                .collect(Collectors.toList());
    }
}
