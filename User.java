import java.util.Scanner;

/**
 * User class handles user/student operations
 * Allows users to take quizzes and view their scores
 */
public class User {
    private Quiz quiz;
    private Scanner scanner;
    private int score;
    private int[] userAnswers;
    
    /**
     * Constructor to initialize User with a Quiz object
     * @param quiz The quiz to take
     */
    public User(Quiz quiz, Scanner scanner) {
        this.quiz = quiz;
        this.scanner = scanner;
        this.score = 0;
    }
    
    /**
     * Display the user menu and handle operations
     */
    public void userMenu() {
        boolean running = true;
        
        while (running) {
            System.out.println("\n" + "=".repeat(70));
            System.out.println("USER PANEL");
            System.out.println("=".repeat(70));
            System.out.println("1. Take a Quiz");
            System.out.println("2. View Quiz Instructions");
            System.out.println("3. Back to Main Menu");
            System.out.println("=".repeat(70));
            System.out.print("Enter your choice (1-3): ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    takeQuiz();
                    break;
                case 2:
                    displayInstructions();
                    break;
                case 3:
                    running = false;
                    System.out.println("\nReturning to Main Menu...");
                    break;
                default:
                    System.out.println("\n✗ Invalid choice! Please enter a number between 1 and 3.");
            }
        }
    }
    
    /**
     * Display quiz instructions
     */
    private void displayInstructions() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("QUIZ INSTRUCTIONS");
        System.out.println("=".repeat(70));
        System.out.println("1. Answer all questions one by one");
        System.out.println("2. Select your answer by entering the option number (1-4)");
        System.out.println("3. Cannot modify answers once submitted");
        System.out.println("4. At the end, you will see your score and correct answers");
        System.out.println("5. Total questions will be displayed at the beginning");
        System.out.println("=".repeat(70));
    }
    
    /**
     * Main method to conduct the quiz
     */
    private void takeQuiz() {
        if (quiz.getQuestionCount() == 0) {
            System.out.println("\n✗ No questions available! Admin needs to add questions first.");
            return;
        }
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("QUIZ START");
        System.out.println("=".repeat(70));
        System.out.println("Total Questions: " + quiz.getQuestionCount());
        System.out.println("=" .repeat(70));
        System.out.print("\nPress Enter to start the quiz...");
        scanner.nextLine();
        
        // Initialize arrays to track answers
        int questionCount = quiz.getQuestionCount();
        userAnswers = new int[questionCount];
        score = 0;
        
        // Ask each question
        for (int i = 0; i < questionCount; i++) {
            Question question = quiz.getQuestion(i);
            question.displayQuestion(i + 1);
            
            System.out.print("Your answer (1-4): ");
            int answer = getIntInput();
            
            // Validate answer
            while (answer < 1 || answer > 4) {
                System.out.print("Invalid! Enter answer between 1-4: ");
                answer = getIntInput();
            }
            
            userAnswers[i] = answer;
            
            // Check if answer is correct
            if (question.isCorrect(answer)) {
                score++;
                System.out.println("✓ Correct!");
            } else {
                System.out.println("✗ Incorrect!");
            }
        }
        
        // Display results
        displayResults();
    }
    
    /**
     * Display quiz results with score and correct answers for wrong responses
     */
    private void displayResults() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("QUIZ RESULTS");
        System.out.println("=".repeat(70));
        
        // Display score
        int totalQuestions = quiz.getQuestionCount();
        double percentage = (score * 100.0) / totalQuestions;
        System.out.println("Score: " + score + "/" + totalQuestions + " (" + String.format("%.2f", percentage) + "%)");
        System.out.println("=".repeat(70));
        
        // Display detailed results
        System.out.println("\nDETAILED RESULTS:\n");
        
        for (int i = 0; i < totalQuestions; i++) {
            Question question = quiz.getQuestion(i);
            int userAnswer = userAnswers[i];
            
            System.out.println("Question " + (i + 1) + ": " + question.getQuestionText());
            System.out.println("Your Answer: " + userAnswer + ". " + question.getOptions()[userAnswer - 1]);
            
            if (question.isCorrect(userAnswer)) {
                System.out.println("Status: ✓ CORRECT");
            } else {
                System.out.println("Status: ✗ INCORRECT");
                System.out.println("Correct Answer: " + (question.getCorrectAnswer() + 1) + ". " + 
                                 question.getCorrectAnswerText());
            }
            
            System.out.println("-".repeat(70));
        }
        
        // Display performance message
        System.out.println("\n" + "=".repeat(70));
        if (percentage >= 80) {
            System.out.println("Excellent performance! ✓");
        } else if (percentage >= 60) {
            System.out.println("Good job! Keep practicing.");
        } else if (percentage >= 40) {
            System.out.println("You need more practice. Try again!");
        } else {
            System.out.println("Please review the material and take the quiz again.");
        }
        System.out.println("=".repeat(70));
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
