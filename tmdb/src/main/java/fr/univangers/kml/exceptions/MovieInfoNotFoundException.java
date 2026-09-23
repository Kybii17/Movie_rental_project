package fr.univangers.kml.exceptions;

public class MovieInfoNotFoundException extends Exception {
    public MovieInfoNotFoundException() {
        super("Movie infos not found");
    }

    public MovieInfoNotFoundException(String title) {
        super("Movie infos for " + title + " not found");
    }
}
