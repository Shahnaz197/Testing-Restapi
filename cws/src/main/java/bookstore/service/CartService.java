package bookstore.service;

import bookstore.dto.Cart;
import bookstore.dto.CartItem;
import bookstore.dto.Book;
import bookstore.exception.CartNotFoundException;
import bookstore.exception.OutOfStockException;

import java.util.HashMap;
import java.util.Map;

public class CartService {
    private static final Map<Long, Cart> carts = new HashMap<>();
    private final BookService bookService;

    public CartService(BookService bookService) {
        this.bookService = bookService;
    }

    public Cart getCartByCustomerId(Long customerId) {
        Cart cart = carts.get(customerId);
        if (cart == null) {
            throw new CartNotFoundException(customerId);
        }
        return cart;
    }

    public Cart createCart(Long customerId) {
        Cart cart = new Cart(customerId);
        carts.put(customerId, cart);
        return cart;
    }

    public Cart addItemToCart(Long customerId, CartItem item) {
        Cart cart = carts.get(customerId);
        if (cart == null) {
            cart = createCart(customerId);
        }
        
       
        Book book = bookService.getBookById(item.getBookId());
        
     
        if (book.getStockQuantity() < item.getQuantity()) {
            throw new OutOfStockException(item.getBookId());
        }
        
        
        boolean itemExists = false;
        for (CartItem cartItem : cart.getItems()) {
            if (cartItem.getBookId().equals(item.getBookId())) {
                cartItem.setQuantity(cartItem.getQuantity() + item.getQuantity());
                itemExists = true;
                break;
            }
        }
        
        if (!itemExists) {
            cart.getItems().add(item);
        }
        
        return cart;
    }

    public Cart updateCartItem(Long customerId, Long bookId, int quantity) {
        Cart cart = getCartByCustomerId(customerId);
        
        
        Book book = bookService.getBookById(bookId);
        
       
        if (book.getStockQuantity() < quantity) {
            throw new OutOfStockException(bookId);
        }
        
        for (CartItem item : cart.getItems()) {
            if (item.getBookId().equals(bookId)) {
                item.setQuantity(quantity);
                break;
            }
        }
        
        return cart;
    }

    public Cart removeItemFromCart(Long customerId, Long bookId) {
        Cart cart = getCartByCustomerId(customerId);
        cart.getItems().removeIf(item -> item.getBookId().equals(bookId));
        return cart;
    }
}