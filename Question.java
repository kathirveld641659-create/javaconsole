import java.io.Serializable;

/**
 * Question class represents a multiple-choice question with options and correct answer.
 * Implements Serializable for file storage capability.
 */
public class Question implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String questionText;
    private String[] options;      // Array of 4 options
    private int correctAnswer;     // Index of correct option (0-3)
    private static int questionCounter = 1;
    
    /**
     * Constructor to create a new question
     * @param questionText The text of the question
     * @param options Array of 4 answer options
     * @param correctAnswer Index of the correct answer (0-3)
     */
    public Question(String questionText, String[] options, int correctAnswer) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
    
    // Getters and Setters
    public String getQuestionText() {
        return questionText;
    }
    
    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }
    
    public String[] getOptions() {
        return options;
    }
    
    public void setOptions(String[] options) {
        if (options.length == 4) {
            this.options = options;
        } else {
            System.out.println("Error: Must provide exactly 4 options!");
        }
    }
    
    public int getCorrectAnswer() {
        return correctAnswer;
    }
    
    public void setCorrectAnswer(int correctAnswer) {
        if (correctAnswer >= 0 && correctAnswer < 4) {
            this.correctAnswer = correctAnswer;
        } else {
            System.out.println("Error: Correct answer must be between 0-3!");
        }
    }
    
    /**
     * Display the question with all options in formatted manner
     */
    public void displayQuestion(int questionNumber) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("Question " + questionNumber + ": " + questionText);
        System.out.println("=".repeat(70));
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
    }
    
    /**
     * Check if the given answer is correct
     * @param answer User's answer (1-4)
     * @return true if correct, false otherwise
     */
    public boolean isCorrect(int answer) {
        return (answer - 1) == correctAnswer;
    }
    
    /**
     * Get the correct answer text
     * @return The text of the correct option
     */
    public String getCorrectAnswerText() {
        return options[correctAnswer];
    }
    
    @Override
    public String toString() {
        return "Question: " + questionText + "\n" +
               "Options: " + options[0] + " | " + options[1] + " | " + 
               options[2] + " | " + options[3] + "\n" +
               "Correct Answer: " + (correctAnswer + 1) + ". " + options[correctAnswer];
    }
}
