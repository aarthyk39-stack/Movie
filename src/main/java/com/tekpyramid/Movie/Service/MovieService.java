package com.tekpyramid.Movie.Service;

import com.tekpyramid.Movie.DTO.MovieInfoDTO;
import com.tekpyramid.Movie.Entity.Movie;

import java.util.List;

public interface MovieService {
     List<MovieInfoDTO> findBytitleContainingIgnoreCase(String title) ;


    String save(Movie movie);

    String update(Movie movie, int id);

    String deleteMovieById(int id);
}



