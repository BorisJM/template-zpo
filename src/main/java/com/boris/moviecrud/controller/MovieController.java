package com.boris.moviecrud.controller;

import jakarta.validation.Valid;
import com.boris.moviecrud.dto.MovieRequestDto;
import com.boris.moviecrud.entity.Movie;
import com.boris.moviecrud.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    @GetMapping
    public List<Movie> getAllMovies() {
        return movieService.getAllMovies();
    }

    @GetMapping("/{id}")
    public Movie getMovieById(@PathVariable Long id) {
        return movieService.getMovieById(id);
    }

    @GetMapping("/rating/{rating}")
    public List<Movie> getMoviesByRating(@PathVariable Double rating) {
        return movieService.getMoviesByRating(rating);
    }

    @PostMapping
    public Movie createMovie(@Valid @RequestBody MovieRequestDto dto) {

        Movie movie = Movie.builder()
                .title(dto.getTitle())
                .director(dto.getDirector())
                .rating(dto.getRating())
                .build();

        return movieService.createMovie(movie);
    }

    @PutMapping("/{id}")
    public Movie updateMovie(@PathVariable Long id,
                             @RequestBody Movie movie) {

        return movieService.updateMovie(id, movie);
    }

    @DeleteMapping("/{id}")
    public void deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id);
    }

    @GetMapping("/top-rated")
    public List<Movie> getTopRatedMovies() {
        return movieService.getTopRatedMovies();
    }
}