package bookstore.exception;

import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response;

public class OutOfStockException extends WebApplicationException {
    public OutOfStockException(Long bookId) {
        super("Book with ID " + bookId + " is out of stock", Response.Status.BAD_REQUEST);
    }
}