package src.repository.impl;

import src.model.book.Book;
import src.repository.BookRepository;
import java.util.*;
import java.util.stream.Collectors;

public class BookRepositoryImpl implements BookRepository {
    private Map<String, Book> books = new HashMap<>();
    
    @Override
    public void save(Book book) {
        if (book != null) {
            books.put(book.getIsbn(), book);
        }
    }
    
    @Override
    public Book findByIsbn(String isbn) {
        return books.get(isbn);
    }
    
    @Override
    public List<Book> findAll() {
        return new ArrayList<>(books.values());
    }
    
    @Override
    public List<Book> findByCategory(String category) {
        return books.values().stream()
                .filter(book -> book.getCategory().getDisplayName().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Book> findByAuthor(String author) {
        return books.values().stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }
    
    @Override
    public void update(Book book) {
        if (book != null && books.containsKey(book.getIsbn())) {
            books.put(book.getIsbn(), book);
        }
    }
    
    @Override
    public void delete(String isbn) {
        books.remove(isbn);
    }
    
    @Override
    public List<Book> findByTitle(String title) {
        return books.values().stream()
                .filter(book -> book.getTitle().toLowerCase().contains(title.toLowerCase()))
                .collect(Collectors.toList());
    }
}
