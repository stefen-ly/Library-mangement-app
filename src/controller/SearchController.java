package src.controller;

import src.model.book.Book;
import src.model.user.User;
import src.repository.impl.BookRepositoryImpl;
import src.repository.impl.UserRepositoryImpl;
import src.service.impl.SearchServiceImpl;
import java.util.List;

public class SearchController {
    private SearchServiceImpl searchService;
    
    public SearchController() {
        this.searchService = new SearchServiceImpl(new BookRepositoryImpl(), new UserRepositoryImpl());
    }
    
    public List<Book> searchByTitle(String title) {
        return searchService.searchBookByTitle(title);
    }
    
    public List<Book> searchByAuthor(String author) {
        return searchService.searchBookByAuthor(author);
    }
    
    public List<Book> searchByCategory(String category) {
        return searchService.searchBookByCategory(category);
    }
    
    public List<Book> getAllBooks() {
        return searchService.getAllBooks();
    }
    
    public User searchUser(String userId) {
        return searchService.searchUserById(userId);
    }
    
    public List<User> getAllUsers() {
        return searchService.getAllUsers();
    }
}
