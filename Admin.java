import java.util.Scanner;

/**
 * Admin class handles all administrative operations
 * Allows adding, editing, deleting, and viewing questions
 */
public class Admin {
    private Quiz quiz;
    private Scanner scanner;
    
    /**
     * Constructor to initialize Admin with a Quiz object
     * @param quiz The quiz to manage
     */
    public Admin(Quiz quiz, Scanner scanner) {
        this.quiz = quiz;
        this.scanner = scanner;
    }
    
    /**
     * Display the admin menu and handle operations
     */
    public void adminMenu() {
        boolean running = true;
        
        while (running) {
            System.out.println("\n" + "=".repeat(70));
            System.out.println("ADMIN PANEL");
            System.out.println("=".repeat(70));
            System.out.println("1. Add a new question");
            System.out.println("2. Edit an existing question");
            System.out.println("3. Delete a question");
            System.out.println("4. View all questions");
            System.out.println("5. Back to Main Menu");
            System.out.println("=".repeat(70));
            System.out.print("Enter your choice (1-5): ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    addNewQuestion();
                    break;
                case 2:
                    editQuestion();
                    break;
                case 3:
                    deleteQuestion();
                    break;
                case 4:
                    quiz.displayAllQuestions();
                    break;
                case 5:
                    running = false;
                    System.out.println("\nReturning to Main Menu...");
                    break;
                default:
                    System.out.println("\n✗ Invalid choice! Please enter a number between 1 and 5.");
            }
        }
    }
    
    /**
     * Handle adding a new question
     */
    private void addNewQuestion() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ADD NEW QUESTION");
        System.out.println("=".repeat(70));
        
        System.out.print("Enter question text: ");
        scanner.nextLine();  // Clear the buffer
        String questionText = scanner.nextLine();
        
        if (questionText.trim().isEmpty()) {
            System.out.println("✗ Question text cannot be empty!");
            return;
        }
        
        String[] options = new String[4];
        System.out.println("\nEnter 4 answer options:");
        for (int i = 0; i < 4; i++) {
            System.out.print("Option " + (i + 1) + ": ");
            options[i] = scanner.nextLine();
            if (options[i].trim().isEmpty()) {
                System.out.println("✗ Option cannot be empty!");
                return;
            }
        }
        
        System.out.print("\nEnter the correct answer number (1-4): ");
        int correctAnswer = getIntInput();
        
        if (correctAnswer < 1 || correctAnswer > 4) {
            System.out.println("✗ Correct answer must be between 1 and 4!");
            return;
        }
        
        // Convert to 0-based index
        Question question = new Question(questionText, options, correctAnswer - 1);
        quiz.addQuestion(question);
    }
    
    /**
     * Handle editing an existing question
     */
    private void editQuestion() {
        if (quiz.getQuestionCount() == 0) {
            System.out.println("\n✗ No questions available to edit!");
            return;
        }
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("EDIT QUESTION");
        System.out.println("=".repeat(70));
        quiz.displayAllQuestions();
        
        System.out.print("\nEnter question number to edit (1-" + quiz.getQuestionCount() + "): ");
        int questionNum = getIntInput();
        
        if (questionNum < 1 || questionNum > quiz.getQuestionCount()) {
            System.out.println("✗ Invalid question number!");
            return;
        }
        
        int index = questionNum - 1;
        Question currentQuestion = quiz.getQuestion(index);
        
        System.out.println("\nCurrent Question: " + currentQuestion.getQuestionText());
        System.out.print("Enter new question text (or press Enter to keep current): ");
        scanner.nextLine();  // Clear the buffer
        String newQuestionText = scanner.nextLine();
        if (newQuestionText.trim().isEmpty()) {
            newQuestionText = currentQuestion.getQuestionText();
        }
        
        String[] newOptions = new String[4];
        String[] currentOptions = currentQuestion.getOptions();
        System.out.println("\nEnter new options (or press Enter to keep current):");
        for (int i = 0; i < 4; i++) {
            System.out.print("Option " + (i + 1) + " [Current: " + currentOptions[i] + "]: ");
            String input = scanner.nextLine();
            newOptions[i] = input.trim().isEmpty() ? currentOptions[i] : input;
        }
        
        System.out.print("\nEnter new correct answer number (1-4) [Current: " + 
                        (currentQuestion.getCorrectAnswer() + 1) + "]: ");
        int correctAnswer = getIntInput();
        
        if (correctAnswer < 1 || correctAnswer > 4) {
            System.out.println("✗ Correct answer must be between 1 and 4!");
            return;
        }
        
        Question updatedQuestion = new Question(newQuestionText, newOptions, correctAnswer - 1);
        quiz.editQuestion(index, updatedQuestion);
    }
    
    /**
     * Handle deleting a question
     */
    private void deleteQuestion() {
        if (quiz.getQuestionCount() == 0) {
            System.out.println("\n✗ No questions available to delete!");
            return;
        }
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DELETE QUESTION");
        System.out.println("=".repeat(70));
        quiz.displayAllQuestions();
        
        System.out.print("\nEnter question number to delete (1-" + quiz.getQuestionCount() + "): ");
        int questionNum = getIntInput();
        
        if (questionNum < 1 || questionNum > quiz.getQuestionCount()) {
            System.out.println("✗ Invalid question number!");
            return;
        }
        
        System.out.print("Are you sure you want to delete this question? (yes/no): ");
        scanner.nextLine();  // Clear the buffer
        String confirmation = scanner.nextLine().toLowerCase();
        
        if (confirmation.equals("yes") || confirmation.equals("y")) {
            quiz.deleteQuestion(questionNum - 1);
        } else {
            System.out.println("✗ Deletion cancelled.");
        }
    }
    
    /**
     * Helper method to get valid integer input
     * @return The integer entered by the user
     */
    private int getIntInput() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine();  // Clear invalid input
            return -1;  // Return invalid choice
        }
    }
}
