package src.service;

import src.model.book.Book;
import src.model.book.Category;
import java.util.List;

public interface BookManagementService {
    // Create
    String addBook(String isbn, String title, String author, String publisher,
                   String publicationYear, Category category, int totalCopies, double price);

    // Read
    Book getBookByIsbn(String isbn);
    List<Book> getAllBooks();
    List<Book> getBooksByCategory(String category);
    List<Book> getBooksByAuthor(String author);
    List<Book> getLowStockBooks(int threshold);

    // Update
    String updateBook(String isbn, String title, String author, String publisher,
                      String publicationYear, Category category, double price);
    String addBookCopies(String isbn, int count);
    String updateAvailableCopies(String isbn, int availableCopies);

    // Delete
    String deleteBook(String isbn);

    // Statistics
    int getTotalBooks();
    int getAvailableCopiesCount(String isbn);
}
