package fr.univangers.kml.exceptions;

/**
 * Exception thrown when a requested movie is not found in the "database"
 */
public class MovieNotFoundException extends Exception{
    public MovieNotFoundException(){
        super("Movie does not exist");
    }

    public MovieNotFoundException(String title){
        super("Movie '" + title + "' does not exist");
    }
}
