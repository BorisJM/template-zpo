package com.boris.moviecrud.view;

import com.boris.moviecrud.entity.Movie;
import com.boris.moviecrud.service.MovieService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route("")
public class MovieView extends VerticalLayout {

    private final MovieService movieService;

    private final Grid<Movie> grid = new Grid<>(Movie.class);

    public MovieView(MovieService movieService) {

        this.movieService = movieService;

        TextField titleField = new TextField("Title");
        TextField directorField = new TextField("Director");
        NumberField ratingField = new NumberField("Rating");

        Button saveButton = new Button("Save");

        saveButton.addClickListener(event -> {

            Movie movie = Movie.builder()
                    .title(titleField.getValue())
                    .director(directorField.getValue())
                    .rating(ratingField.getValue())
                    .build();

            movieService.createMovie(movie);

            refreshGrid();

            titleField.clear();
            directorField.clear();
            ratingField.clear();
        });

        add(
                titleField,
                directorField,
                ratingField,
                saveButton,
                grid
        );

        refreshGrid();
    }

    private void refreshGrid() {
        grid.setItems(movieService.getAllMovies());
    }
}