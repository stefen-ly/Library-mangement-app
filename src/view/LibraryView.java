package src.view;

import java.util.Scanner;

public class LibraryView {
    private Scanner scanner;
    
    public LibraryView() {
        this.scanner = new Scanner(System.in);
    }
    
    public void displayMainMenu() {
        System.out.println("\n========================================");
        System.out.println("    LIBRARY MANAGEMENT SYSTEM");
        System.out.println("========================================");
        System.out.println("[1]. Member Portal");
        System.out.println("[2]. Librarian Portal");
        System.out.println("[3]. Admin Portal");
        System.out.println("[0]. Exit");
        System.out.println("========================================");
        System.out.print("=> Enter your choice: ");
    }
    
    public void displayMessage(String message) {
        System.out.println("\n>> " + message);
    }
    
    public void displayError(String error) {
        System.out.println("\n[ERROR] " + error);
    }
    
    public void displaySuccess(String success) {
        System.out.println("\n[SUCCESS] " + success);
    }
    
    public int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            displayError("Invalid input. Please enter a number.");
            return -1;
        }
    }
    
    public String getInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    public void clearScreen() {
        System.out.println("\n\n\n\n\n\n\n\n\n\n");
    }
    
    public void pauseScreen() {
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
}
