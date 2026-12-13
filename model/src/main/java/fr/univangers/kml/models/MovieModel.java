package fr.univangers.kml.models;

import fr.univangers.kml.exceptions.MovieAlreadyExists;
import fr.univangers.kml.exceptions.MovieNotFoundException;

import java.util.Date;
import java.util.List;

/**
 * Defines the core business logic operations for managing movies
 */
public interface MovieModel {
    /**
     * Adds a new movie with its visualization information
     * 
     * @param title The title of the movie
     * @param year The release year
     * @param visualisationDate The date the movie was watched
     * @param punctuation The rating or score given to the movie
     * @throws MovieAlreadyExists If a movie with the same details is already stored
     */
    void addMovie(String title, short year, Date visualisationDate, short punctuation) throws MovieAlreadyExists;

    /**
     * Retrieves a movie by its title
     * 
     * @param title The title of the movie to search for
     * @return The requested Movie object
     * @throws MovieNotFoundException If not matching movie is found
     */
    Movie findMovieByTitle(String title) throws MovieNotFoundException;

    /**
     * Retrieves a list of all movies released in a specific year
     * 
     * @param year The release year to filter by
     * @return A list of matching movies (empty list if none are found)
     */
    List<Movie> findMovieByYear(short year);
}
