package fr.univangers.kml;

import fr.univangers.kml.exceptions.MovieNotFoundException;
import fr.univangers.kml.models.Movie;
import fr.univangers.kml.models.MovieModel;
import fr.univangers.kml.models.VisualisationInfo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MovieModelImpl implements MovieModel {

    private List<Movie> movies;

    @Override
    public void addMovie(String title, short year, Date visualisationDate, short punctuation) {

        for (Movie movie: movies) {
            if (title.equals(movie.getTitle())) {
                movie.getVisuList().add(new VisualisationInfo(visualisationDate, punctuation));
                return;
            }
        }

        Movie movie = new Movie(title, year);
        movie.getVisuList().add(new VisualisationInfo(visualisationDate, punctuation));
        movies.add(movie);
    }

    @Override
    public Movie findMovieByTitle(String title) throws MovieNotFoundException {

        for (Movie movie: movies) {
            if (title.equals(movie.getTitle())) {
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
