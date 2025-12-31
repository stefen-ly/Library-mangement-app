package src.service;

import src.model.book.Book;
import src.model.user.User;
import java.util.List;

public interface SearchService {
    List<Book> searchBookByTitle(String title);
    List<Book> searchBookByAuthor(String author);
    List<Book> searchBookByCategory(String category);
    List<Book> getAllBooks();
    User searchUserById(String userId);
    List<User> getAllUsers();
}
