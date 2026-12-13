package fr.univangers.kml.utils.exceptions;

/**
 * Unchecked exception thrown when an error occurs during data parsing.
 */
public class ParsingException extends RuntimeException {
    /**
     * Constructs a new ParsingException with the specified detail message and cause.
     *
     * @param message the detail message
     * @param cause   the cause of the exception
     */
    public ParsingException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructs a new ParsingException with the specified cause.
     *
     * @param cause the cause of the exception
     */
    public ParsingException(Throwable cause) {
        super(cause);
    }

    /**
     * Constructs a new ParsingException with the specified detail message.
     *
     * @param message the detail message
     */
    public ParsingException(String message) {
        super(message);
    }

    /**
     * Constructs a new ParsingException with no detail message or cause.
     */
    public ParsingException() {
    }
}
