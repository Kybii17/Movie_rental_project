package fr.univangers.kml.exceptions;

/**
 * Exception thrown when attempting to add a movie that already exists in the "database"
 */
public class MovieAlreadyExists extends RuntimeException {
    public MovieAlreadyExists() {
        super("This movie already exists in the database");
    }

    public MovieAlreadyExists(String title){
        super("The movie '" + title + "' already exists in the database");
    }
}
