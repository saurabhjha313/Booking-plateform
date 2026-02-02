package com.movie.model;

import lombok.Data;

import java.util.List;

@Data
public class Theatre {
    private String id;
    private String name;
    private String city;
    private List<Show> shows;

}