package fr.univangers.kml.models;

import fr.univangers.kml.exceptions.MovieNotFoundException;

import java.util.Date;
import java.util.List;

public interface MovieModel {
    void addMovie(String title, int year, Date visualisationDate, int punctuation);

    Movie findMovieByTitle(String title) throws MovieNotFoundException;

    List<Movie> findMovieByYear(int year);
}
