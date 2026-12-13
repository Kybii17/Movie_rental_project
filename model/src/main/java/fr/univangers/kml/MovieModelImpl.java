package fr.univangers.kml;

import fr.univangers.kml.exceptions.MovieAlreadyExists;
import fr.univangers.kml.exceptions.MovieNotFoundException;
import fr.univangers.kml.models.Movie;
import fr.univangers.kml.models.MovieModel;
import fr.univangers.kml.models.VisualisationInfo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * In-memory implementation of the MovieModel interface
 * Stores movies in a simple ArrayList during the application's runtime
 */
public class MovieModelImpl implements MovieModel {
    private List<Movie> movies = new ArrayList<>();

    @Override
    public void addMovie(String title, short year, Date visualisationDate, short punctuation) throws MovieAlreadyExists {
        for (Movie movie: movies) {
            // Case-insensitive check to prevent duplicate movie titles
            if (title.equalsIgnoreCase(movie.getTitle())) {
                if (visualisationDate != null) {
                    // Update the existing movie with the new visualization info
                    movie.setVisuInfo(new VisualisationInfo(visualisationDate, punctuation));
                } else {
                    // Reject duplicates of no new visualization info is provided
                    throw new MovieAlreadyExists(title);
                }
                return;
            }
        }

        // The movie doesn't exist yet, create a new one and add it
        Movie movie = new Movie(title, year);

        if (visualisationDate != null) {
            movie.setVisuInfo(new VisualisationInfo(visualisationDate, punctuation));
        }
        
        movies.add(movie);
    }

    @Override
    public Movie findMovieByTitle(String title) throws MovieNotFoundException {
        for (Movie movie: movies) {
            if (title.equalsIgnoreCase(movie.getTitle())) {
                return movie;
            }
        }

        throw new MovieNotFoundException(title);
    }

    @Override
    public List<Movie> findMovieByYear(short year) {
        List<Movie> allMovies = new ArrayList<>();

        for (Movie movie: movies) {
            if (year == movie.getYear()) {
                allMovies.add(movie);
            }
        }

        return allMovies;
    }
}
