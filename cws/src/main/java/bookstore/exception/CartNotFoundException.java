package bookstore.exception;

import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response;

public class CartNotFoundException extends WebApplicationException {
    public CartNotFoundException(Long customerId) {
        super("Cart for customer with ID " + customerId + " not found", Response.Status.NOT_FOUND);
    }
}