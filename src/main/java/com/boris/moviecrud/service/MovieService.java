package com.boris.moviecrud.service;

import com.boris.moviecrud.entity.Movie;
import com.boris.moviecrud.repository.MovieRepository;
import com.boris.moviecrud.exception.MovieNotFoundException;
import com.boris.moviecrud.websocket.MovieNotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;
    private final MovieNotificationService notificationService;
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public List<Movie> getMoviesByRating(Double rating) {
        return movieRepository.findByRatingGreaterThan(rating);
    }

    public List<Movie> getTopRatedMovies() {

        return movieRepository.findAll()
                .stream()
                .filter(movie -> movie.getRating() > 8)
                .sorted(Comparator.comparing(Movie::getRating).reversed())
                .toList();
    }

    public Movie createMovie(Movie movie) {

        Movie savedMovie = movieRepository.save(movie);

        notificationService.sendMovieAddedNotification(
                savedMovie.getTitle()
        );

        return savedMovie;
    }

    public Movie getMovieById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new MovieNotFoundException(id));
    }

    public Movie updateMovie(Long id, Movie updatedMovie) {

        return movieRepository.findById(id)
                .map(movie -> {
                    movie.setTitle(updatedMovie.getTitle());
                    movie.setDirector(updatedMovie.getDirector());
                    movie.setRating(updatedMovie.getRating());

                    return movieRepository.save(movie);
                })
                .orElseThrow(() -> new MovieNotFoundException(id));
    }

    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);
    }
}