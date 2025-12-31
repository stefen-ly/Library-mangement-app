package src.main;

import src.view.LibraryView;
import src.view.MemberView;
import src.view.LibrarianView;
import src.view.AdminView;
import java.util.Scanner;

public class LibraryApplication {
    private LibraryView libraryView;
    private MemberView memberView;
    private LibrarianView librarianView;
    private AdminView adminView;
    private Scanner scanner;
    private boolean running;

    public LibraryApplication() {
        this.libraryView = new LibraryView();
        this.memberView = new MemberView();
        this.librarianView = new LibrarianView();
        this.adminView = new AdminView();
        this.scanner = new Scanner(System.in);
        this.running = true;
    }

    public static void main(String[] args) {
        LibraryApplication app = new LibraryApplication();
        app.start();
    }

    /**
     * Start the application
     */
    public void start() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║    LIBRARY MANAGEMENT SYSTEM v1.0      ║");
        System.out.println("║       Welcome to Your Library!         ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        while (running) {
            displayMainMenu();
        }

        shutdown();
    }

    /**
     * Display main menu and navigation
     */
    private void displayMainMenu() {
        libraryView.displayMainMenu();
        int choice = getChoice();

        switch(choice) {
            case 1:
                runMemberPortal();
                break;
            case 2:
                runLibrarianPortal();
                break;
            case 3:
                runAdminPortal();
                break;
            case 0:
                running = false;
                break;
            default:
                libraryView.displayError("Invalid choice. Please try again.");
        }
    }

    /**
     * Run member portal
     */
    private void runMemberPortal() {
        boolean inMemberPortal = true;
        while (inMemberPortal) {
            memberView.displayMemberMenu();
            int choice = getChoice();

            switch(choice) {
                case 1:
                    memberView.searchBooks();
                    break;
                case 2:
                    memberView.borrowBook();
                    break;
                case 3:
                    memberView.returnBook();
                    break;
                case 4:
                    memberView.makeReservation();
                    break;
                case 5:
                    memberView.viewMyBorrows();
                    break;
                case 6:
                    memberView.viewMyFines();
                    break;
                case 7:
                    memberView.payFine();
                    break;
                case 0:
                    inMemberPortal = false;
                    break;
                default:
                    libraryView.displayError("Invalid choice. Please try again.");
            }

            if (inMemberPortal && choice >= 1 && choice <= 7) {
                libraryView.pauseScreen();
            }
        }
    }

    /**
     * Run librarian
     */
    private void runLibrarianPortal() {
        boolean inLibrarianPortal = true;
        while (inLibrarianPortal) {
            librarianView.displayLibrarianMenu();
            int choice = getChoice();

            switch(choice) {
                case 1:
                    librarianView.viewAllBooks();
                    break;
                case 2:
                    librarianView.viewAllMembers();
                    break;
                case 3:
                    librarianView.viewActiveBorrows();
                    break;
                case 4:
                    librarianView.checkMemberDetails();
                    break;
                case 5:
                    librarianView.processReturn();
                    break;
                case 6:
                    librarianView.viewOverdueBooks();
                    break;
                case 7:
                    librarianView.manageBookInventory();
                    break;
                case 0:
                    inLibrarianPortal = false;
                    break;
                default:
                    libraryView.displayError("Invalid choice. Please try again.");
            }

            if (inLibrarianPortal && choice >= 1 && choice <= 7) {
                libraryView.pauseScreen();
            }
        }
    }

    /**
     * Run admin
     */
    private void runAdminPortal() {
        boolean inAdminPortal = true;
        while (inAdminPortal) {
            adminView.displayAdminMenu();
            int choice = getChoice();

            switch(choice) {
                case 1:
                    adminView.addMember();
                    break;
                case 2:
                    adminView.addLibrarian();
                    break;
                case 3:
                    adminView.addAdmin();
                    break;
                case 4:
                    adminView.viewAllUsers();
                    break;
                case 5:
                    adminView.viewUsersByRole();
                    break;
                case 6:
                    adminView.manageBooksMenu();
                    break;
                case 7:
                    adminView.viewSystemStatistics();
                    break;
                case 0:
                    inAdminPortal = false;
                    break;
                default:
                    libraryView.displayError("Invalid choice. Please try again.");
            }

            if (inAdminPortal && choice >= 1 && choice <= 7) {
                libraryView.pauseScreen();
            }
        }
    }

    /**
     * Get user choice input
     */
    private int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            libraryView.displayError("Invalid input. Please enter a number.");
            return -1;
        }
    }

    /**
     * terminate the application
     */
    private void shutdown() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║   Thank you for using Library System   ║");
        System.out.println("║   Goodbye!                             ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        if (scanner != null) {
            scanner.close();
        }
    }
}
