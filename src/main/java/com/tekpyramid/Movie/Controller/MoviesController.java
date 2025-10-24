package com.tekpyramid.Movie.Controller;

import com.tekpyramid.Movie.DTO.MovieInfoDTO;
import com.tekpyramid.Movie.Entity.Movie;
import com.tekpyramid.Movie.Responce.Success;
import com.tekpyramid.Movie.Service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/app/movie")
public class MoviesController {

    @Autowired
    public MovieService moviesService;

    @RequestMapping("/")
    public String request() {
        return "<h1>Hello World</h1>";
    }

    @PostMapping("/save-movie")
    public ResponseEntity<Success> save(@RequestBody Movie movie) {

        String save = moviesService.save(movie);
        Success successResponce = new Success();
        successResponce.setMessage("Data saved successfully");
        successResponce.setError(false);
        successResponce.setHttpStatus(HttpStatus.ACCEPTED);
        successResponce.setData(null);
        return ResponseEntity.status(HttpStatus.ACCEPTED.value()).body(successResponce);
    }

    @PutMapping("/update-movie/{id}")
    public ResponseEntity<Success> update(@RequestBody Movie movie, @PathVariable("id") int id) {
        String update = moviesService.update(movie, id);
        Success successResponce = new Success();
        successResponce.setMessage("Data updated successfully");
        successResponce.setError(false);
        successResponce.setHttpStatus(HttpStatus.ACCEPTED);
        successResponce.setData(null);
        return ResponseEntity.status(HttpStatus.ACCEPTED.value()).body(successResponce);
    }

    @GetMapping("/movie-info")
    public ResponseEntity<Success> findmovie(@RequestParam("title") String title) {
        List<MovieInfoDTO> movieslist = moviesService.findBytitleContainingIgnoreCase(title);
        Success successResponce = new Success();
        successResponce.setMessage(" Movie info fetched successful");
        successResponce.setError(false);
        successResponce.setHttpStatus(HttpStatus.ACCEPTED);
        successResponce.setData(movieslist);

        return ResponseEntity.status(HttpStatus.OK).body(successResponce);


    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Success> deleteMovieById(@PathVariable int id){

        String message = moviesService.deleteMovieById(id);
        Success successResponse=new Success();
        successResponse.setHttpStatus(HttpStatus.OK);
        successResponse.setError(false);
        successResponse.setMessage(message);
        successResponse.setData(null);
        return ResponseEntity.status(HttpStatus.OK.value()).body(successResponse);
    }
}
