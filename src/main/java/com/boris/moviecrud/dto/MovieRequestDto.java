package com.boris.moviecrud.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MovieRequestDto {

    @NotBlank(message = "Title cannot be empty")
    private String title;

    @NotBlank(message = "Director cannot be empty")
    private String director;

    @Min(value = 1, message = "Rating must be at least 1")
    @Max(value = 10, message = "Rating must be max 10")
    private Double rating;
}