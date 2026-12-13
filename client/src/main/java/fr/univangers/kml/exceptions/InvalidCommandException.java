package fr.univangers.kml.exceptions;

public class InvalidCommandException extends Exception {
    public InvalidCommandException() {
        super("Invalid command");
    }

    public InvalidCommandException(String prefix) {
        super("Invalid command : " + prefix);
    }
}
