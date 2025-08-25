package bookstore.exception;

import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response;

public class CustomerNotFoundException extends WebApplicationException {
    public CustomerNotFoundException(Long id) {
        super("Customer with ID " + id + " not found", Response.Status.NOT_FOUND);
    }
}