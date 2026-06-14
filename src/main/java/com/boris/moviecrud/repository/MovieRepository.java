package com.boris.moviecrud.repository;

import com.boris.moviecrud.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    List<Movie> findByTitle(String title);

    List<Movie> findByRatingGreaterThan(Double rating);

    List<Movie> findByDirectorContaining(String director);
}