import java.util.Scanner;

/**
 * Main class - Entry point for the Quiz Management System
 * Handles main menu navigation and role selection
 */
public class Main {
    
    private static Quiz quiz;
    private static Scanner scanner;
    
    /**
     * Main method - starts the application
     */
    public static void main(String[] args) {
        // Initialize the Quiz system
        quiz = new Quiz();
        scanner = new Scanner(System.in);
        
        // Display welcome message
        displayWelcome();
        
        // Main menu loop
        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    // Admin login
                    adminLogin();
                    break;
                case 2:
                    // User login
                    userLogin();
                    break;
                case 3:
                    // Exit
                    exitApplication();
                    running = false;
                    break;
                default:
                    System.out.println("\n✗ Invalid choice! Please enter 1, 2, or 3.");
            }
        }
    }
    
    /**
     * Display welcome banner
     */
    private static void displayWelcome() {
        System.out.println("\n");
        System.out.println("*".repeat(70));
        System.out.println("*" + " ".repeat(68) + "*");
        System.out.println("*" + " ".repeat(15) + "WELCOME TO QUIZ MANAGEMENT SYSTEM" + " ".repeat(20) + "*");
        System.out.println("*" + " ".repeat(68) + "*");
        System.out.println("*".repeat(70));
        System.out.println();
    }
    
    /**
     * Display main menu options
     */
    private static void displayMainMenu() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("MAIN MENU");
        System.out.println("=".repeat(70));
        System.out.println("1. Login as Admin");
        System.out.println("2. Login as User");
        System.out.println("3. Exit Application");
        System.out.println("=".repeat(70));
        System.out.print("Enter your choice (1-3): ");
    }
    
    /**
     * Handle admin login
     */
    private static void adminLogin() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ADMIN LOGIN");
        System.out.println("=".repeat(70));
        System.out.print("Enter admin password: ");
        scanner.nextLine();  // Clear buffer
        String password = scanner.nextLine();
        
        // Simple password check (can be enhanced with better security)
        if (password.equals("admin123")) {
            System.out.println("\n✓ Admin login successful!");
            Admin admin = new Admin(quiz, scanner);
            admin.adminMenu();
        } else {
            System.out.println("\n✗ Invalid password! Access denied.");
        }
    }
    
    /**
     * Handle user login
     */
    private static void userLogin() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("USER LOGIN");
        System.out.println("=".repeat(70));
        System.out.print("Enter your name: ");
        scanner.nextLine();  // Clear buffer
        String name = scanner.nextLine();
        
        if (name.trim().isEmpty()) {
            System.out.println("\n✗ Name cannot be empty!");
            return;
        }
        
        System.out.println("\n✓ Welcome, " + name + "!");
        User user = new User(quiz, scanner);
        user.userMenu();
    }
    
    /**
     * Handle application exit
     */
    private static void exitApplication() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("Thank you for using Quiz Management System!");
        System.out.println("Goodbye!");
        System.out.println("=".repeat(70));
        scanner.close();
    }
    
    /**
     * Helper method to get valid integer input
     * @return The integer entered by the user
     */
    private static int getIntInput() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine();  // Clear invalid input
            return -1;  // Return invalid choice
        }
    }
}
