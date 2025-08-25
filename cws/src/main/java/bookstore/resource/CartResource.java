package bookstore.resource;

import bookstore.dto.Cart;
import bookstore.dto.CartItem;
import bookstore.service.BookService;
import bookstore.service.CartService;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/customers/{customerId}/cart")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CartResource {
    private final CartService cartService = new CartService(new BookService());

    @POST
    @Path("/items")
    public Response addItemToCart(@PathParam("customerId") Long customerId, CartItem item) {
        Cart cart = cartService.addItemToCart(customerId, item);
        return Response.ok(cart).build();
    }

    @GET
    public Cart getCart(@PathParam("customerId") Long customerId) {
        return cartService.getCartByCustomerId(customerId);
    }

    @PUT
    @Path("/items/{bookId}")
    public Cart updateCartItem(
            @PathParam("customerId") Long customerId,
            @PathParam("bookId") Long bookId,
            @QueryParam("quantity") int quantity) {
        return cartService.updateCartItem(customerId, bookId, quantity);
    }

    @DELETE
    @Path("/items/{bookId}")
    public Response removeItemFromCart(
            @PathParam("customerId") Long customerId,
            @PathParam("bookId") Long bookId) {
        Cart cart = cartService.removeItemFromCart(customerId, bookId);
        return Response.ok(cart).build();
    }
}