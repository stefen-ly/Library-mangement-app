package src.view;

import src.controller.*;
import src.model.book.Book;
import src.model.book.Category;
import src.model.user.User;
import java.util.List;
import java.util.Scanner;

public class AdminView {
    private Scanner scanner;
    private UserController userController;
    private SearchController searchController;
    private PaymentController paymentController;
    private BookController bookController;

    public AdminView() {
        this.scanner = new Scanner(System.in);
        this.userController = new UserController();
        this.searchController = new SearchController();
        this.paymentController = new PaymentController();
        this.bookController = new BookController();
    }

    public void displayAdminMenu() {
        System.out.println("\n========================================");
        System.out.println("    ADMIN Menu");
        System.out.println("========================================");
        System.out.println("[1]. Add Member");
        System.out.println("[2]. Add Librarian");
        System.out.println("[3]. Add Admin");
        System.out.println("[4]. View All Users");
        System.out.println("[5]. View Users by Role");
        System.out.println("[6]. Manage Books");
        System.out.println("[7]. View System Statistics");
        System.out.println("[0]. Back to Main Menu");
        System.out.println("========================================");
        System.out.print("=> Enter your choice: ");
    }

    public void manageBooksMenu() {
        while (true) {
            System.out.println("\n========================================");
            System.out.println("    BOOK MANAGEMENT");
            System.out.println("========================================");
            System.out.println("[1]. Add New Book");
            System.out.println("[2]. View All Books");
            System.out.println("[3]. Search Book by ISBN");
            System.out.println("[4]. Update Book Details");
            System.out.println("[5]. Add Copies to Existing Book");
            System.out.println("[6]. Delete Book");
            System.out.println("[7]. View Low Stock Books");
            System.out.println("[0]. Back to Admin Menu");
            System.out.println("========================================");
            System.out.print("Enter your choice: ");

            int choice = getChoice();

            switch(choice) {
                case 1:
                    addNewBook();
                    break;
                case 2:
                    viewAllBooks();
                    break;
                case 3:
                    searchBookByIsbn();
                    break;
                case 4:
                    updateBookDetails();
                    break;
                case 5:
                    addCopiesToBook();
                    break;
                case 6:
                    deleteBook();
                    break;
                case 7:
                    viewLowStockBooks();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void addNewBook() {
        System.out.println("\n--- Add New Book ---");
        String isbn = getInput("Enter ISBN: ");
        String title = getInput("Enter Title: ");
        String author = getInput("Enter Author: ");
        String publisher = getInput("Enter Publisher: ");
        String publicationYear = getInput("Enter Publication Year: ");

        System.out.println("Select Category:");
        displayCategories();
        Category category = selectCategory();

        int totalCopies = getIntInput("Enter Total Copies: ");
        double price = getDoubleInput("Enter Price: ");

        String result = bookController.addBook(isbn, title, author, publisher, publicationYear, category, totalCopies, price);
        System.out.println("\n" + result);
    }

    private void viewAllBooks() {
        System.out.println("\n--- All Books in Library ---");
        List<Book> books = bookController.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("No books in the system.");
        } else {
            System.out.println("Total Books: " + books.size());
            System.out.println("----------------------------------------");
            for (Book book : books) {
                System.out.println("ISBN: " + book.getIsbn());
                System.out.println("Title: " + book.getTitle());
                System.out.println("Author: " + book.getAuthor());
                System.out.println("Publisher: " + book.getPublisher());
                System.out.println("Category: " + book.getCategory().getDisplayName());
                System.out.println("Total Copies: " + book.getTotalCopies() + " | Available: " + book.getAvailableCopies());
                System.out.println("Price: $" + book.getPrice());
                System.out.println("----------------------------------------");
            }
        }
    }

    private void searchBookByIsbn() {
        System.out.println("\n--- Search Book by ISBN ---");
        String isbn = getInput("Enter ISBN: ");
        Book book = bookController.getBook(isbn);

        if (book != null) {
            System.out.println("\nBook Found:");
            System.out.println(book);
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("Publisher: " + book.getPublisher());
            System.out.println("Category: " + book.getCategory().getDisplayName());
            System.out.println("Total Copies: " + book.getTotalCopies());
            System.out.println("Available Copies: " + book.getAvailableCopies());
            System.out.println("Price: $" + book.getPrice());
        } else {
            System.out.println("Book not found.");
        }
    }

    private void updateBookDetails() {
        System.out.println("\n--- Update Book Details ---");
        System.out.println("Note: can press Enter to keep");
        String isbn = getInput("Enter ISBN of book to update: ");
        Book existingBook = bookController.getBook(isbn);

        if (existingBook == null) {
            System.out.println("Book not found.");
            return;
        }

        System.out.println("Existing Detail: " + existingBook.getTitle() + " by " + existingBook.getAuthor());
        String title = getInput("Enter new Title: ");
        if (title.isEmpty()) title = existingBook.getTitle();

        String author = getInput("Enter new Author: ");
        if (author.isEmpty()) author = existingBook.getAuthor();

        String publisher = getInput("Enter new Publisher: ");
        if (publisher.isEmpty()) publisher = existingBook.getPublisher();

        String publicationYear = getInput("Enter new Publication Year: ");
        if (publicationYear.isEmpty()) publicationYear = existingBook.getPublicationYear();

        System.out.println("Select new Category:");
        displayCategories();
        Category category = selectCategory();
        if (category == null) category = existingBook.getCategory();

        double price = getDoubleInput("Enter new Price (or -1 to keep): ");
        if (price < 0) price = existingBook.getPrice();

        String result = bookController.updateBook(isbn, title, author, publisher, publicationYear, category, price);
        System.out.println("\n" + result);
    }

    private void addCopiesToBook() {
        System.out.println("\n--- Add Copy to Existing Book ---");
        String isbn = getInput("Enter ISBN: ");
        Book book = bookController.getBook(isbn);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        System.out.println("Current copies - Total: " + book.getTotalCopies() + ", Available: " + book.getAvailableCopies());
        int copiesToAdd = getIntInput("Enter number of copies to add: ");

        String result = bookController.addCopies(isbn, copiesToAdd);
        System.out.println("\n" + result);
    }

    private void deleteBook() {
        System.out.println("\n--- Delete Book ---");
        String isbn = getInput("Enter ISBN of book to delete: ");

        System.out.print("Are you sure? (y/n): ");
        String confirm = scanner.nextLine().trim().toLowerCase();

        if (confirm.equals("y")) {
            String result = bookController.deleteBook(isbn);
            System.out.println("\n" + result);
        } else {
            System.out.println("Delete cancelled.");
        }
    }

    private void viewLowStockBooks() {
        System.out.println("\n--- Low Stock Books ---");
        System.out.println("view books with available copy <= threshold");
        int threshold = getIntInput("Enter threshold: ");

        List<Book> lowStockBooks = bookController.getLowStockBooks(threshold);

        if (lowStockBooks.isEmpty()) {
            System.out.println("No books with low stock.");
        } else {
            System.out.println("Books with " + threshold + " or fewer available copies:");
            System.out.println("----------------------------------------");
            for (Book book : lowStockBooks) {
                System.out.println("Title: " + book.getTitle());
                System.out.println("ISBN: " + book.getIsbn());
                System.out.println("Available: " + book.getAvailableCopies() + " / " + book.getTotalCopies());
                System.out.println("----------------------------------------");
            }
        }
    }

    public void addMember() {
        System.out.println("\n--- Add New Member ---");
        String id = getInput("Enter Member ID: ");
        String name = getInput("Enter Name: ");
        String email = getInput("Enter Email: ");
        String phone = getInput("Enter Phone: ");
        String address = getInput("Enter Address: ");

        String result = userController.addMember(id, name, email, phone, address);
        System.out.println(result);
    }

    public void addLibrarian() {
        System.out.println("\n--- Add New Librarian ---");
        String id = getInput("Enter Librarian ID: ");
        String name = getInput("Enter Name: ");
        String email = getInput("Enter Email: ");
        String phone = getInput("Enter Phone: ");
        String address = getInput("Enter Address: ");

        String result = userController.addLibrarian(id, name, email, phone, address);
        System.out.println(result);
    }

    public void addAdmin() {
        System.out.println("\n--- Add New Admin ---");
        String id = getInput("Enter Admin ID: ");
        String name = getInput("Enter Name: ");
        String email = getInput("Enter Email: ");
        String phone = getInput("Enter Phone: ");
        String address = getInput("Enter Address: ");

        String result = userController.addAdmin(id, name, email, phone, address);
        System.out.println(result);
    }

    public void viewAllUsers() {
        System.out.println("\n--- All Users in System ---");
        List<User> users = userController.getAllUsers();

        if (users.isEmpty()) {
            System.out.println("No users in the system.");
        } else {
            System.out.println("Total Users: " + users.size());
            for (User user : users) {
                System.out.println(user);
            }
        }
    }

    public void viewUsersByRole() {
        System.out.println("\n--- View Users by Role ---");
        System.out.println("[1]. Members");
        System.out.println("[2]. Librarians");
        System.out.println("[3]. Admins");
        System.out.print("=> Enter choice: ");

        int choice = getChoice();
        String role = "";

        switch(choice) {
            case 1:
                role = "MEMBER";
                break;
            case 2:
                role = "LIBRARIAN";
                break;
            case 3:
                role = "ADMIN";
                break;
            default:
                System.out.println("Invalid choice.");
                return;
        }

        List<User> users = userController.getUsersByRole(role);
        if (users.isEmpty()) {
            System.out.println("No " + role + " users found.");
        } else {
            System.out.println("\nTotal " + role + " users: " + users.size());
            for (User user : users) {
                System.out.println(user);
            }
        }
    }

    public void viewSystemStatistics() {
        System.out.println("\n========================================");
        System.out.println("    SYSTEM STATISTICS");
        System.out.println("========================================");

        List<User> allUsers = userController.getAllUsers();
        long memberCount = allUsers.stream().filter(u -> "MEMBER".equals(u.getRole())).count();
        long librarianCount = allUsers.stream().filter(u -> "LIBRARIAN".equals(u.getRole())).count();
        long adminCount = allUsers.stream().filter(u -> "ADMIN".equals(u.getRole())).count();

        System.out.println("Total Users: " + allUsers.size());
        System.out.println("  - Members: " + memberCount);
        System.out.println("  - Librarians: " + librarianCount);
        System.out.println("  - Admins: " + adminCount);

        System.out.println("\nTotal Books: " + bookController.getTotalBooks());
    }

    private void displayCategories() {
        Category[] categories = Category.values();
        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i].getDisplayName());
        }
    }

    private Category selectCategory() {
        System.out.print("Enter category number: ");
        int choice = getChoice();
        Category[] categories = Category.values();

        if (choice > 0 && choice <= categories.length) {
            return categories[choice - 1];
        }
        System.out.println("Invalid category choice.");
        return null;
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

    private double getDoubleInput(String prompt) {
        System.out.print(prompt);
        try {
            return Double.parseDouble(scanner.nextLine().trim());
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
