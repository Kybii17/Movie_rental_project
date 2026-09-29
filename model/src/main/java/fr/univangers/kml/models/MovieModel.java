package fr.univangers.kml.models;

import fr.univangers.kml.exceptions.MovieNotFoundException;

import java.util.Date;
import java.util.List;

public interface MovieModel {
    void addMovie(String title, short year, Date visualisationDate, short punctuation);

    Movie findMovieByTitle(String title) throws MovieNotFoundException;

    List<Movie> findMovieByYear(short year);
}
