package src.service.impl;

import src.model.book.Book;
import src.model.book.Category;
import src.repository.BookRepository;
import src.repository.impl.BookRepositoryImpl;
import src.service.BookManagementService;
import src.util.ValidationUtil;
import java.util.List;
import java.util.stream.Collectors;

public class BookManagementServiceImpl implements BookManagementService {
    private BookRepository bookRepository;

    public BookManagementServiceImpl() {
        this.bookRepository = new BookRepositoryImpl();
    }

    public BookManagementServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public String addBook(String isbn, String title, String author, String publisher,
                          String publicationYear, Category category, int totalCopies, double price) {
        // Validate inputs
        if (!ValidationUtil.isValidISBN(isbn)) {
            return "Error: Invalid ISBN format. Use 10 or 13 digit ISBN.";
        }
        if (!ValidationUtil.isNotEmpty(title) || !ValidationUtil.isNotEmpty(author) ||
                !ValidationUtil.isNotEmpty(publisher)) {
            return "Error: Title, author, and publisher cannot be empty.";
        }
        if (!ValidationUtil.isPositiveInteger(totalCopies)) {
            return "Error: Total copy must be greater than 0.";
        }
        if (!ValidationUtil.isValidAmount(price)) {
            return "Error: Price must be greater than 0.";
        }

        // Check if book already exists
        if (bookRepository.findByIsbn(isbn) != null) {
            return "Error: Book with this ISBN already exist.";
        }

        try {
            Book book = new Book(isbn, title, author, publisher, publicationYear, category, totalCopies, price);
            bookRepository.save(book);
            return "✓ Book added successfully!\n  ISBN: " + isbn + ", Title: " + title + ", Copies: " + totalCopies;
        } catch (Exception e) {
            return "Error adding book: " + e.getMessage();
        }
    }

    @Override
    public Book getBookByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn);
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public List<Book> getBooksByCategory(String category) {
        return bookRepository.findByCategory(category);
    }

    @Override
    public List<Book> getBooksByAuthor(String author) {
        return bookRepository.findByAuthor(author);
    }

    @Override
    public List<Book> getLowStockBooks(int threshold) {
        return bookRepository.findAll().stream()
                .filter(book -> book.getAvailableCopies() <= threshold)
                .collect(Collectors.toList());
    }

    @Override
    public String updateBook(String isbn, String title, String author, String publisher,
                             String publicationYear, Category category, double price) {
        Book book = bookRepository.findByIsbn(isbn);
        if (book == null) {
            return "Error: Book not found.";
        }

        // Validate update field
        if (!ValidationUtil.isNotEmpty(title) || !ValidationUtil.isNotEmpty(author) ||
                !ValidationUtil.isNotEmpty(publisher)) {
            return "Error: Title, author, and publisher cannot be empty.";
        }
        if (!ValidationUtil.isValidAmount(price)) {
            return "Error: Price must be greater than 0.";
        }

        try {
            book.setTitle(title);
            book.setAuthor(author);
            book.setPublisher(publisher);
            book.setPublicationYear(publicationYear);
            book.setCategory(category);
            book.setPrice(price);

            bookRepository.update(book);
            return "✓ Book updated successfully!\n  ISBN: " + isbn;
        } catch (Exception e) {
            return "Error updating book: " + e.getMessage();
        }
    }

    @Override
    public String addBookCopies(String isbn, int count) {
        Book book = bookRepository.findByIsbn(isbn);
        if (book == null) {
            return "Error: Book not found.";
        }

        if (!ValidationUtil.isPositiveInteger(count)) {
            return "Error: Number of copy must be greater than 0.";
        }

        try {
            int newTotal = book.getTotalCopies() + count;
            int newAvailable = book.getAvailableCopies() + count;

            book.setTotalCopies(newTotal);
            book.setAvailableCopies(newAvailable);

            bookRepository.update(book);
            return " Added " + count + " copies successfully!\n  New total: " + newTotal +
                    ", Available: " + newAvailable;
        } catch (Exception e) {
            return "Error adding copy: " + e.getMessage();
        }
    }

    @Override
    public String updateAvailableCopies(String isbn, int availableCopies) {
        Book book = bookRepository.findByIsbn(isbn);
        if (book == null) {
            return "Error: Book not found.";
        }

        if (availableCopies < 0 || availableCopies > book.getTotalCopies()) {
            return "Error: Available copy cannot exceed total copy or be negative.";
        }

        try {
            book.setAvailableCopies(availableCopies);
            bookRepository.update(book);
            return " Available copy update successfully!";
        } catch (Exception e) {
            return "Error updating available copy: " + e.getMessage();
        }
    }

    @Override
    public String deleteBook(String isbn) {
        Book book = bookRepository.findByIsbn(isbn);
        if (book == null) {
            return "Error: Book not found.";
        }

        // Check if any copies are borrowed
        if (book.getAvailableCopies() < book.getTotalCopies()) {
            return "Error: Cannot delete book. Some copy are currently borrow.";
        }

        try {
            bookRepository.delete(isbn);
            return "✓ Book deleted successfully!";
        } catch (Exception e) {
            return "Error deleting book: " + e.getMessage();
        }
    }

    @Override
    public int getTotalBooks() {
        return bookRepository.findAll().size();
    }

    @Override
    public int getAvailableCopiesCount(String isbn) {
        Book book = bookRepository.findByIsbn(isbn);
        return book != null ? book.getAvailableCopies() : 0;
    }
}
