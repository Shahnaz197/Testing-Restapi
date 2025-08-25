package bookstore.resource;

import bookstore.dto.Order;
import bookstore.service.CartService;
import bookstore.service.BookService;
import bookstore.service.OrderService;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Path("/customers/{customerId}/orders")
@Produces(MediaType.APPLICATION_JSON)
public class OrderResource {
    private final OrderService orderService = new OrderService(
        new CartService(new BookService()),
        new BookService()
    );

    @POST
    public Response createOrder(@PathParam("customerId") Long customerId) {
        Order order = orderService.createOrder(customerId);
        return Response.status(Response.Status.CREATED).entity(order).build();
    }

    @GET
    public List<Order> getOrders(@PathParam("customerId") Long customerId) {
        return orderService.getOrdersByCustomerId(customerId);
    }

    @GET
    @Path("/{orderId}")
    public Order getOrder(
            @PathParam("customerId") Long customerId,
            @PathParam("orderId") Long orderId) {
        Order order = orderService.getOrderById(customerId, orderId);
        if (order == null) {
            throw new NotFoundException("Order not found");
        }
        return order;
    }
}