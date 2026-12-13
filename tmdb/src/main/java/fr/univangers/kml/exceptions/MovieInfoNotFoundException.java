package fr.univangers.kml.exceptions;

/**
 * Exception thrown when movie information cannot be found or retrieved from the data source.
 */
public class MovieInfoNotFoundException extends Exception {
    /**
     * Constructs a new exception with a default error message.
     */
    public MovieInfoNotFoundException() {
        super("Movie infos not found");
    }

    /**
     * Constructs a new exception specifying the title of the movie that was not found.
     *
     * @param title the title of the requested movie
     */
    public MovieInfoNotFoundException(String title) {
        super("Movie infos for " + title + " not found");
    }
}
