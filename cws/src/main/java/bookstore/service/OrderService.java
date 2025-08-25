package bookstore.service;

import bookstore.dto.*;
import bookstore.exception.CartNotFoundException;
import bookstore.exception.OutOfStockException;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.HashMap;

public class OrderService {
    private static final Map<Long, Order> orders = new HashMap<>();
    private static final Map<Long, List<Order>> customerOrders = new HashMap<>();
    private static final AtomicLong counter = new AtomicLong();
    private final CartService cartService;
    private final BookService bookService;

    public OrderService(CartService cartService, BookService bookService) {
        this.cartService = cartService;
        this.bookService = bookService;
    }

    public List<Order> getOrdersByCustomerId(Long customerId) {
        List<Order> orders = customerOrders.get(customerId);
        return orders != null ? new ArrayList<>(orders) : new ArrayList<>();
    }

    public Order getOrderById(Long customerId, Long orderId) {
        List<Order> orders = customerOrders.get(customerId);
        if (orders != null) {
            for (Order order : orders) {
                if (order.getId().equals(orderId)) {
                    return order;
                }
            }
        }
        return null;
    }

    public Order createOrder(Long customerId) {
        Cart cart = cartService.getCartByCustomerId(customerId);
        
        if (cart.getItems().isEmpty()) {
            throw new CartNotFoundException(customerId);
        }
        
        
        for (CartItem item : cart.getItems()) {
            Book book = bookService.getBookById(item.getBookId());
            if (book.getStockQuantity() < item.getQuantity()) {
                throw new OutOfStockException(item.getBookId());
            }
        }
        
        
        long orderId = counter.incrementAndGet();
        double totalAmount = 0.0;
        
        List<OrderItem> orderItems = new ArrayList<>();
        for (CartItem cartItem : cart.getItems()) {
            Book book = bookService.getBookById(cartItem.getBookId());
            double itemPrice = book.getPrice() * cartItem.getQuantity();
            totalAmount += itemPrice;
            
            orderItems.add(new OrderItem(
                cartItem.getBookId(),
                cartItem.getQuantity(),
                book.getPrice()
            ));
            
            
            bookService.decreaseStock(cartItem.getBookId(), cartItem.getQuantity());
        }
        
        Order order = new Order(orderId, customerId, new Date(), totalAmount);
        order.setItems(orderItems);
        
        
        orders.put(orderId, order);
        customerOrders.computeIfAbsent(customerId, k -> new ArrayList<>()).add(order);
        
        
        cart.getItems().clear();
        
        return order;
    }
}