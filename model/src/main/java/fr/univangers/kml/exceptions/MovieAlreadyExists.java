package fr.univangers.kml.exceptions;

public class MovieAlreadyExists extends RuntimeException {

    public MovieAlreadyExists() {
        super("Le film existe déjà dans la base de donnée");
    }

    public MovieAlreadyExists(String title){
        super("Le film " + title + " existe déjà dans la base de données");
    }
}
