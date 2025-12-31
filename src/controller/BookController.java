package src.controller;

import src.model.book.Book;
import src.model.book.Category;
import src.service.impl.BookManagementServiceImpl;
import java.util.List;

public class BookController {
    private BookManagementServiceImpl bookManagementService;

    public BookController() {
        this.bookManagementService = new BookManagementServiceImpl();
    }

    public String addBook(String isbn, String title, String author, String publisher,
                          String publicationYear, Category category, int totalCopies, double price) {
        return bookManagementService.addBook(isbn, title, author, publisher, publicationYear, category, totalCopies, price);
    }

    public Book getBook(String isbn) {
        return bookManagementService.getBookByIsbn(isbn);
    }

    public List<Book> getAllBooks() {
        return bookManagementService.getAllBooks();
    }

    public List<Book> getBooksByCategory(String category) {
        return bookManagementService.getBooksByCategory(category);
    }

    public List<Book> getBooksByAuthor(String author) {
        return bookManagementService.getBooksByAuthor(author);
    }

    public List<Book> getLowStockBooks(int threshold) {
        return bookManagementService.getLowStockBooks(threshold);
    }

    public String updateBook(String isbn, String title, String author, String publisher,
                             String publicationYear, Category category, double price) {
        return bookManagementService.updateBook(isbn, title, author, publisher, publicationYear, category, price);
    }

    public String addCopies(String isbn, int count) {
        return bookManagementService.addBookCopies(isbn, count);
    }

    public String updateAvailableCopies(String isbn, int availableCopies) {
        return bookManagementService.updateAvailableCopies(isbn, availableCopies);
    }

    public String deleteBook(String isbn) {
        return bookManagementService.deleteBook(isbn);
    }

    public int getTotalBooks() {
        return bookManagementService.getTotalBooks();
    }
}
