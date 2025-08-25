package bookstore.service;

import bookstore.dto.Author;
import bookstore.dto.Book;
import bookstore.exception.AuthorNotFoundException;
import bookstore.exception.InvalidInputException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class AuthorService {
    private static final Map<Long, Author> authors = new HashMap<>();
    private static final AtomicLong counter = new AtomicLong();
    private final BookService bookService;

    public AuthorService(BookService bookService) {
        this.bookService = bookService;
    }

    static {
    // Author 1
    long id = counter.incrementAndGet();
    authors.put(id, new Author(id, "Jane Austen", "English novelist known for her six major novels"));
    
    // Author 2
    id = counter.incrementAndGet();
    authors.put(id, new Author(id, "Joshua Bloch", "American software engineer and author"));
    
    // Author 3
    id = counter.incrementAndGet();
    authors.put(id, new Author(id, "Harper Lee", "American novelist widely known for To Kill a Mockingbird"));
    
    // Author 4
    id = counter.incrementAndGet();
    authors.put(id, new Author(id, "George Orwell", "English novelist, essayist, journalist, and critic"));
    
    // Author 5
    id = counter.incrementAndGet();
    authors.put(id, new Author(id, "F. Scott Fitzgerald", "American novelist, essayist, and short story writer"));
    
    // Author 6
    id = counter.incrementAndGet();
    authors.put(id, new Author(id, "J.D. Salinger", "American writer known for his novel The Catcher in the Rye"));
    
    // Author 7
    id = counter.incrementAndGet();
    authors.put(id, new Author(id, "J.R.R. Tolkien", "English writer, poet, philologist, and academic"));
    
    // Author 8
    id = counter.incrementAndGet();
    authors.put(id, new Author(id, "Paulo Coelho", "Brazilian lyricist and novelist"));
    
    // Author 9
    id = counter.incrementAndGet();
    authors.put(id, new Author(id, "Aldous Huxley", "English writer and philosopher"));
    
    }

    public List<Author> getAllAuthors() {
        return new ArrayList<>(authors.values());
    }

    public Author getAuthorById(Long id) {
        Author author = authors.get(id);
        if (author == null) {
            throw new AuthorNotFoundException(id);
        }
        return author;
    }

    public Author addAuthor(Author author) {
        if (author.getName() == null || author.getName().isEmpty()) {
            throw new InvalidInputException("Author name cannot be empty");
        }
        long id = counter.incrementAndGet();
        author.setId(id);
        authors.put(id, author);
        return author;
    }

    public Author updateAuthor(Long id, Author author) {
        if (!authors.containsKey(id)) {
            throw new AuthorNotFoundException(id);
        }
        if (author.getName() == null || author.getName().isEmpty()) {
            throw new InvalidInputException("Author name cannot be empty");
        }
        author.setId(id);
        authors.put(id, author);
        return author;
    }

    public void deleteAuthor(Long id) {
        if (!authors.containsKey(id)) {
            throw new AuthorNotFoundException(id);
        }
        authors.remove(id);
    }

    public List<Book> getBooksByAuthor(Long authorId) {
        if (!authors.containsKey(authorId)) {
            throw new AuthorNotFoundException(authorId);
        }
        
        List<Book> allBooks = bookService.getAllBooks();
        List<Book> authorBooks = new ArrayList<>();
        
        for (Book book : allBooks) {
            if (book.getAuthorId().equals(authorId)) {
                authorBooks.add(book);
            }
        }
        
        return authorBooks;
    }
}