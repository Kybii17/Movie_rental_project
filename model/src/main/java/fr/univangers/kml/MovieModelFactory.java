package fr.univangers.kml;

import fr.univangers.kml.models.MovieModel;

public class MovieModelFactory {
    private static MovieModel movieModel;

    public static MovieModel getModel() {
        if (movieModel == null) {
            movieModel = new MovieModelImpl();
        }

        return movieModel;
    }
}
