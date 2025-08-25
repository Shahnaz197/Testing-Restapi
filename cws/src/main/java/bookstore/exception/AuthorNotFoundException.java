package bookstore.exception;

import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response;

public class AuthorNotFoundException extends WebApplicationException {
    public AuthorNotFoundException(Long id) {
        super("Author with ID " + id + " not found", Response.Status.NOT_FOUND);
    }
}