package src.repository;

import src.model.book.Book;
import java.util.List;

public interface BookRepository {
    void save(Book book);
    Book findByIsbn(String isbn);
    List<Book> findAll();
    List<Book> findByCategory(String category);
    List<Book> findByAuthor(String author);
    void update(Book book);
    void delete(String isbn);
    List<Book> findByTitle(String title);
}
