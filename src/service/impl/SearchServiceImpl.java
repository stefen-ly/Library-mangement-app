package src.service.impl;

import src.model.book.Book;
import src.model.user.User;
import src.repository.BookRepository;
import src.repository.UserRepository;
import src.service.SearchService;
import java.util.List;

public class SearchServiceImpl implements SearchService {
    private BookRepository bookRepository;
    private UserRepository userRepository;
    
    public SearchServiceImpl(BookRepository bookRepository, UserRepository userRepository) {
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
    }
    
    @Override
    public List<Book> searchBookByTitle(String title) {
        return bookRepository.findByTitle(title);
    }
    
    @Override
    public List<Book> searchBookByAuthor(String author) {
        return bookRepository.findByAuthor(author);
    }
    
    @Override
    public List<Book> searchBookByCategory(String category) {
        return bookRepository.findByCategory(category);
    }
    
    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
    
    @Override
    public User searchUserById(String userId) {
        return userRepository.findById(userId);
    }
    
    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
