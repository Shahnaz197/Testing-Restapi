package bookstore.exception;

import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response;

public class BookNotFoundException extends WebApplicationException {
    public BookNotFoundException(Long id) {
        super("Book with ID " + id + " not found", Response.Status.NOT_FOUND);
    }
}