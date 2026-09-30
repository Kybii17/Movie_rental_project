package fr.univangers.kml.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@SuppressWarnings("serial")
@ResponseStatus(value = HttpStatus.BAD_REQUEST)
public class InputValidationException extends Exception {

  public InputValidationException(String message) {
    super(message);
  }
}
