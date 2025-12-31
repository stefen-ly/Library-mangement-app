package src.view;

import src.controller.*;
import src.model.book.Book;
import src.model.borrowing.BorrowTransaction;
import src.model.borrowing.Reservation;
import src.model.finance.Fine;
import java.util.List;
import java.util.Scanner;

public class MemberView {
    private Scanner scanner;
    private SearchController searchController;
    private BorrowController borrowController;
    private ReturnController returnController;
    private ReservationController reservationController;
    private PaymentController paymentController;
    
    public MemberView() {
        this.scanner = new Scanner(System.in);
        this.searchController = new SearchController();
        this.borrowController = new BorrowController();
        this.returnController = new ReturnController();
        this.reservationController = new ReservationController();
        this.paymentController = new PaymentController();
    }
    
    public void displayMemberMenu() {
        System.out.println("\n========================================");
        System.out.println("    MEMBER Menu");
        System.out.println("========================================");
        System.out.println("[1]. Search Books");
        System.out.println("[2]. Borrow Book");
        System.out.println("[3]. Return Book");
        System.out.println("[4]. Make Reservation");
        System.out.println("[5]. View My Borrows");
        System.out.println("[6]. View My Fines");
        System.out.println("[7]. Pay Fine");
        System.out.println("[0]. Back to Main Menu");
        System.out.println("========================================");
        System.out.print("=> Enter your choice: ");
    }
    
    public void searchBooks() {
        System.out.println("\n--- Search Books ---");
        System.out.println("[1]. Search by Title");
        System.out.println("[2]. Search by Author");
        System.out.println("[3]. Search by Category");
        System.out.println("[0]. View All Books");
        System.out.print("=> Enter choice: ");
        
        int choice = getChoice();
        String searchTerm;
        List<Book> results;
        
        switch(choice) {
            case 1:
                searchTerm = getInput("Enter book title: ");
                results = searchController.searchByTitle(searchTerm);
                displayBooks(results);
                break;
            case 2:
                searchTerm = getInput("Enter author name: ");
                results = searchController.searchByAuthor(searchTerm);
                displayBooks(results);
                break;
            case 3:
                searchTerm = getInput("Enter category: ");
                results = searchController.searchByCategory(searchTerm);
                displayBooks(results);
                break;
            case 0:
                results = searchController.getAllBooks();
                displayBooks(results);
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
    
    public void borrowBook() {
        System.out.println("\n--- Borrow Book ---");
        String memberId = getInput("Enter Member ID: ");
        String copyId = getInput("Enter Copy ID: ");
        int borrowDays = Integer.parseInt(getInput("Enter borrow period (days): "));
        
        String result = borrowController.borrowBook(memberId, copyId, borrowDays);
        System.out.println(result);
    }
    
    public void returnBook() {
        System.out.println("\n--- Return Book ---");
        String transactionId = getInput("Enter Transaction ID: ");
        String condition = getInput("Enter book condition (GOOD/FAIR/POOR): ");
        
        String result = returnController.returnBook(transactionId, condition);
        System.out.println(result);
    }
    
    public void makeReservation() {
        System.out.println("\n--- Make Reservation ---");
        String memberId = getInput("Enter Member ID: ");
        String isbn = getInput("Enter ISBN: ");
        
        String result = reservationController.createReservation(memberId, isbn);
        System.out.println(result);
    }
    
    public void viewMyBorrows() {
        System.out.println("\n--- My Borrows ---");
        String memberId = getInput("Enter Member ID: ");
        
        List<BorrowTransaction> borrows = borrowController.getMemberBorrows(memberId);
        if (borrows.isEmpty()) {
            System.out.println("No active borrows.");
        } else {
            for (BorrowTransaction borrow : borrows) {
                System.out.println(borrow);
            }
        }
    }
    
    public void viewMyFines() {
        System.out.println("\n--- My Fines ---");
        String memberId = getInput("Enter Member ID: ");
        
        List<Fine> fines = paymentController.getMemberFines(memberId);
        if (fines.isEmpty()) {
            System.out.println("No pending fines.");
        } else {
            double total = 0;
            for (Fine fine : fines) {
                System.out.println(fine);
                if ("PENDING".equals(fine.getStatus())) {
                    total += fine.getAmount();
                }
            }
            System.out.println("\nTotal Outstanding Fine: $" + total);
        }
    }
    
    public void payFine() {
        System.out.println("\n--- Pay Fine ---");
        String memberId = getInput("Enter Member ID: ");
        String fineId = getInput("Enter Fine ID: ");
        double amount = Double.parseDouble(getInput("Enter payment amount: $"));
        String method = getInput("Enter payment method (CASH/CARD/CHECK): ");
        
        String result = paymentController.processPayment(fineId, memberId, amount, method);
        System.out.println(result);
    }
    
    private void displayBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books found.");
        } else {
            System.out.println("\n--- Search Results ---");
            for (Book book : books) {
                System.out.println(book);
            }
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
    
    private String getInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
