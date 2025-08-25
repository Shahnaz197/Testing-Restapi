
package bookstore.service;

import bookstore.dto.Book;
import bookstore.exception.BookNotFoundException;
import bookstore.exception.InvalidInputException;
import bookstore.exception.OutOfStockException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class BookService {
    private static final Map<Long, Book> books = new HashMap<>();
    private static final AtomicLong counter = new AtomicLong();

    static {
    // Book 1
    long id = counter.incrementAndGet();
    books.put(id, new Book(id, "Pride and Prejudice", 1L, "978-0141439518", 1813, 12.99, 15));
    
    // Book 2
    id = counter.incrementAndGet();
    books.put(id, new Book(id, "Effective Java", 2L, "978-0134685991", 2018, 45.99, 10));
    
    // Book 3
    id = counter.incrementAndGet();
    books.put(id, new Book(id, "To Kill a Mockingbird", 3L, "978-0061120084", 1960, 14.99, 20));
    
    // Book 4
    id = counter.incrementAndGet();
    books.put(id, new Book(id, "1984", 4L, "978-0451524935", 1949, 10.99, 12));
    
    // Book 5
    id = counter.incrementAndGet();
    books.put(id, new Book(id, "The Great Gatsby", 5L, "978-0743273565", 1925, 11.99, 8));
    
    // Book 6
    id = counter.incrementAndGet();
    books.put(id, new Book(id, "The Catcher in the Rye", 6L, "978-0316769488", 1951, 13.99, 7));
    
    // Book 7
    id = counter.incrementAndGet();
    books.put(id, new Book(id, "The Hobbit", 7L, "978-0547928227", 1937, 15.99, 25));
    
    // Book 8
    id = counter.incrementAndGet();
    books.put(id, new Book(id, "The Alchemist", 8L, "978-0062315007", 1988, 9.99, 30));
    
    // Book 9
    id = counter.incrementAndGet();
    books.put(id, new Book(id, "Brave New World", 9L, "978-0060850524", 1932, 12.49, 18));
    
    // Book 10
    id = counter.incrementAndGet();
    books.put(id, new Book(id, "The Lord of the Rings", 7L, "978-0618640157", 1954, 29.99, 15));
    
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public Book getBookById(Long id) {
        Book book = books.get(id);
        if (book == null) {
            throw new BookNotFoundException(id);
        }
        return book;
    }

    public Book addBook(Book book) {
        if (book.getTitle() == null || book.getTitle().isEmpty()) {
            throw new InvalidInputException("Book title cannot be empty");
        }
        long id = counter.incrementAndGet();
        book.setId(id);
        books.put(id, book);
        return book;
    }

    public Book updateBook(Long id, Book book) {
        if (!books.containsKey(id)) {
            throw new BookNotFoundException(id);
        }
        if (book.getTitle() == null || book.getTitle().isEmpty()) {
            throw new InvalidInputException("Book title cannot be empty");
        }
        book.setId(id);
        books.put(id, book);
        return book;
    }

    public void deleteBook(Long id) {
        if (!books.containsKey(id)) {
            throw new BookNotFoundException(id);
        }
        books.remove(id);
    }

    public void decreaseStock(Long bookId, int quantity) {
        Book book = getBookById(bookId);
        if (book.getStockQuantity() < quantity) {
            throw new OutOfStockException(bookId);
        }
        book.setStockQuantity(book.getStockQuantity() - quantity);
    }
}