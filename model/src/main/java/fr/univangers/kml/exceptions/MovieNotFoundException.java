package fr.univangers.kml.exceptions;

public class MovieNotFoundException extends Exception{

    public MovieNotFoundException(){
        super("Movie does not exist");
    }

    public MovieNotFoundException(String title){
        super("Movie " + title + " does not exist");
    }
}
