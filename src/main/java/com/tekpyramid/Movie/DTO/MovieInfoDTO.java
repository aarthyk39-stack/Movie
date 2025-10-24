package com.tekpyramid.Movie.DTO;

import com.tekpyramid.Movie.Entity.Actor;
import com.tekpyramid.Movie.Entity.Financial;
import com.tekpyramid.Movie.Entity.Language;
import jakarta.persistence.Column;
import lombok.Data;

import java.util.List;

@Data
public class MovieInfoDTO {

    private String title;
    private String industry;
    private int releaseYear;
    private double imdbRating;
    private String studio;

    private List<Actor> actors;
    private Language languages;
}
