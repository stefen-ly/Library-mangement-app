package src.view;

import src.controller.*;
import src.model.book.Book;
import src.model.book.Category;
import src.model.borrowing.BorrowTransaction;
import src.model.user.User;
import java.util.List;
import java.util.Scanner;

public class LibrarianView {
    private Scanner scanner;
    private SearchController searchController;
    private BorrowController borrowController;
    private ReturnController returnController;
    private UserController userController;
    private BookController bookController;

    public LibrarianView() {
        this.scanner = new Scanner(System.in);
        this.searchController = new SearchController();
        this.borrowController = new BorrowController();
        this.returnController = new ReturnController();
        this.userController = new UserController();
        this.bookController = new BookController();
    }

    public void displayLibrarianMenu() {
        System.out.println("\n========================================");
        System.out.println("|    LIBRARIAN MENU                    |");
        System.out.println("========================================");
        System.out.println("[1]. View All Books");
        System.out.println("[2]. View All Members");
        System.out.println("[3]. View Active Borrows");
        System.out.println("[4]. Check Member Details");
        System.out.println("[5]. Process Book Return");
        System.out.println("[6]. View Overdue Books");
        System.out.println("[7]. Manage Book Inventory");
        System.out.println("[0]. Back to Main Menu");
        System.out.println("========================================");
        System.out.print("=> Enter your choice: ");
    }

    public void manageBookInventory() {
        while (true) {
            System.out.println("\n========================================");
            System.out.println("    BOOK INVENTORY MANAGEMENT");
            System.out.println("========================================");
            System.out.println("[1]. Add copy to Existing Book");
            System.out.println("[2]. Update Available copy");
            System.out.println("[3]. View Low Stock Books");
            System.out.println("[4]. Search Book by ISBN");
            System.out.println("[5]. Search Book by Title");
            System.out.println("[6]. Search Book by Author");
            System.out.println("[0]. Back to Librarian Menu");
            System.out.println("========================================");
            System.out.print("=> Enter your choice: ");

            int choice = getChoice();

            switch(choice) {
                case 1:
                    addCopiesToBook();
                    break;
                case 2:
                    updateAvailableCopies();
                    break;
                case 3:
                    viewLowStockBooks();
                    break;
                case 4:
                    searchBookByIsbn();
                    break;
                case 5:
                    searchBookByTitle();
                    break;
                case 6:
                    searchBookByAuthor();
                    break;
                case 0:

                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void addCopiesToBook() {
        System.out.println("\n--- Add copy to Book ---");
        String isbn = getInput("Enter ISBN: ");
        Book book = bookController.getBook(isbn);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        System.out.println("Current Book: " + book.getTitle());
        System.out.println("Total Copy: " + book.getTotalCopies() + " | Available: " + book.getAvailableCopies());

        int copiesToAdd = getIntInput("Enter number of copy to add: ");
        String result = bookController.addCopies(isbn, copiesToAdd);
        System.out.println("\n" + result);
    }

    private void updateAvailableCopies() {
        System.out.println("\n--- Update Available Copy ---");
        String isbn = getInput("Enter ISBN: ");
        Book book = bookController.getBook(isbn);

        if (book == null) {
            System.out.println("Book not found.");
            return;

        }

        System.out.println("Current Book: " + book.getTitle());
        System.out.println("Total Copy: " + book.getTotalCopies());
        System.out.println("Current Available: " + book.getAvailableCopies());

        int availableCopies = getIntInput("Enter new available copy count: ");
        String result = bookController.updateAvailableCopies(isbn, availableCopies);
        System.out.println("\n" + result);
    }

    private void viewLowStockBooks() {
        System.out.println("\n--- Low Stock Books ---");
        System.out.println("View books with available copy <= threshold");
        int threshold = getIntInput("Enter threshold: ");

        List<Book> lowStockBooks = bookController.getLowStockBooks(threshold);

        if (lowStockBooks.isEmpty()) {
            System.out.println("No books with low stock.");
        } else {
            System.out.println("\nBooks with " + threshold + " or fewer available copy:");
            System.out.println("----------------------------------------");
            for (Book book : lowStockBooks) {
                System.out.println("Title: " + book.getTitle());
                System.out.println("ISBN: " + book.getIsbn());
                System.out.println("Available: " + book.getAvailableCopies() + " / " + book.getTotalCopies());
                System.out.println("Author: " + book.getAuthor());
                System.out.println("----------------------------------------");
            }
        }
    }

    private void searchBookByIsbn() {
        System.out.println("\n--- Search Book by ISBN ---");
        String isbn = getInput("Enter ISBN: ");
        Book book = bookController.getBook(isbn);

        if (book != null) {
            displayBookDetails(book);
        } else {
            System.out.println("Book not found.");
        }
    }

    private void searchBookByTitle() {
        System.out.println("\n--- Search Book by Title ---");
        String title = getInput("Enter Title (partial or full): ");
        List<Book> books = searchController.searchByTitle(title);

        if (books.isEmpty()) {
            System.out.println("No books found with that title.");
        } else {
            System.out.println("\nFound " + books.size() + " book(s):");
            System.out.println("----------------------------------------");
            for (Book book : books) {
                displayBookDetails(book);
            }
        }
    }

    private void searchBookByAuthor() {
        System.out.println("\n--- Search Book by Author ---");
        String author = getInput("Enter Author: ");
        List<Book> books = bookController.getBooksByAuthor(author);

        if (books.isEmpty()) {
            System.out.println("No books found by that author.");
        } else {
            System.out.println("\nFound " + books.size() + " book(s) by " + author + ":");
            System.out.println("----------------------------------------");
            for (Book book : books) {
                displayBookDetails(book);
            }
        }
    }

    private void displayBookDetails(Book book) {
        System.out.println("Title: " + book.getTitle());
        System.out.println("ISBN: " + book.getIsbn());
        System.out.println("Author: " + book.getAuthor());
        System.out.println("Publisher: " + book.getPublisher());
        System.out.println("Category: " + book.getCategory().getDisplayName());
        System.out.println("Total copy: " + book.getTotalCopies() + " | Available: " + book.getAvailableCopies());
        System.out.println("Price: $" + book.getPrice());
        System.out.println("----------------------------------------");
    }

    public void viewAllBooks() {
        System.out.println("\n--- All Books in Library ---");
        List<Book> books = searchController.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("No books in the system.");
        } else {
            System.out.println("Total Books: " + books.size());
            for (Book book : books) {
                System.out.println(book);
            }
        }
    }

    public void viewAllMembers() {
        System.out.println("\n--- All Members ---");
        List<User> users = userController.getUsersByRole("MEMBER");

        if (users.isEmpty()) {
            System.out.println("No members in the system.");
        } else {
            System.out.println("Total Members: " + users.size());
            for (User user : users) {
                System.out.println(user);
            }
        }
    }

    public void viewActiveBorrows() {
        System.out.println("\n--- Active Borrows ---");
        List<BorrowTransaction> activeBorrows = borrowController.getActiveBorrows();

        if (activeBorrows.isEmpty()) {
            System.out.println("No active borrows.");
        } else {
            System.out.println("Total Active Borrows: " + activeBorrows.size());
            for (BorrowTransaction borrow : activeBorrows) {
                System.out.println(borrow);
                double fine = borrowController.checkOverdueFine(borrow.getTransactionId());
                if (fine > 0) {
                    System.out.println("  Overdue Fine: $" + fine);
                }
            }
        }
    }

    public void checkMemberDetails() {
        System.out.println("\n--- Check Member Details ---");
        String memberId = getInput("Enter Member ID: ");

        User user = searchController.searchUser(memberId);
        if (user != null) {
            System.out.println(user);
        } else {
            System.out.println("Member not found.");
        }
    }

    public void processReturn() {
        System.out.println("\n--- Process Book Return ---");
        String transactionId = getInput("Enter Transaction ID: ");
        String condition = getInput("Enter book condition (GOOD/FAIR/POOR): ");

        String result = returnController.returnBook(transactionId, condition);
        System.out.println(result);
    }

    public void viewOverdueBooks() {
        System.out.println("\n--- Overdue Books ---");
        List<BorrowTransaction> activeBorrows = borrowController.getActiveBorrows();

        boolean hasOverdue = false;
        for (BorrowTransaction borrow : activeBorrows) {
            double fine = borrowController.checkOverdueFine(borrow.getTransactionId());
            if (fine > 0) {
                if (!hasOverdue) {
                    System.out.println("Books with Overdue Status:");
                    hasOverdue = true;
                }
                System.out.println("Transaction: " + borrow.getTransactionId() +
                        " | Member: " + borrow.getMemberId() +
                        " | Fine: $" + fine);
            }
        }

        if (!hasOverdue) {
            System.out.println("No overdue books.");
        }
    }

    private int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return -1;
        }
    }

    private int getIntInput(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number.");
            return -1;
        }
    }

    private String getInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
