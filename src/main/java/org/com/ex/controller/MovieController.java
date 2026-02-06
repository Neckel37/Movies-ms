package org.com.ex.controller;

import org.com.ex.model.MovieDetails;
import org.com.ex.service.MovieServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class MovieController {

    @Autowired
    MovieServiceImpl movieService;

    @GetMapping("/movies")
    
 
    public ResponseEntity<List<MovieDetails>> getMovies(@RequestParam(required = false) String search){
        if (search == null || search.isBlank()) {
        List<MovieDetails> movieDetailsList = new ArrayList<>();
        movieDetailsList = movieService.getMoviesList();
        return  new ResponseEntity<>(movieDetailsList,HttpStatus.OK);
        }
        else{
        List<MovieDetails> movieDetailsList = new ArrayList<>();
        movieDetailsList = movieService.searchMovies(search);
        return  new ResponseEntity<>(movieDetailsList,HttpStatus.OK);
        }

    }

 
    @PostMapping("/movies")
    public ResponseEntity<MovieDetails> addMovies(@RequestBody MovieDetails movieDetails){
        movieService.addMovies(movieDetails);
        return  new ResponseEntity<>(movieDetails,HttpStatus.CREATED);
    }



    @GetMapping("movies/{id}")
    public MovieDetails getMovieById(@PathVariable Long id) {
        return movieService.getMovieById(id);
    }
}
