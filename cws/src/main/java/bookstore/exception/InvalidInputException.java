package bookstore.exception;

import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response;

public class InvalidInputException extends WebApplicationException {
    public InvalidInputException(String message) {
        super(message, Response.Status.BAD_REQUEST);
    }
}