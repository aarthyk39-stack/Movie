package com.tekpyramid.Movie.Repository;

import com.tekpyramid.Movie.Entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MovieRepository extends JpaRepository<Movie,Integer> {


    List<Movie> findBytitleContainingIgnoreCase(String title);

    Optional<Movie> findByTitleIgnoreCase(String title);
}




