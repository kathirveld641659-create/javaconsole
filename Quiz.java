import java.util.ArrayList;
import java.io.*;

/**
 * Quiz class manages a collection of questions and handles quiz operations
 * Includes functionality to add, edit, delete, and display questions
 */
public class Quiz {
    private ArrayList<Question> questions;
    private static final String QUESTIONS_FILE = "questions.txt";
    
    /**
     * Constructor initializing the questions list
     */
    public Quiz() {
        this.questions = new ArrayList<>();
        loadQuestionsFromFile();
    }
    
    /**
     * Add a new question to the quiz
     * @param question The question object to add
     */
    public void addQuestion(Question question) {
        questions.add(question);
        System.out.println("\n✓ Question added successfully!");
        saveQuestionsToFile();
    }
    
    /**
     * Edit an existing question by index
     * @param index The index of the question to edit
     * @param question The updated question object
     */
    public void editQuestion(int index, Question question) {
        if (isValidIndex(index)) {
            questions.set(index, question);
            System.out.println("\n✓ Question updated successfully!");
            saveQuestionsToFile();
        } else {
            System.out.println("\n✗ Invalid question number!");
        }
    }
    
    /**
     * Delete a question by index
     * @param index The index of the question to delete
     */
    public void deleteQuestion(int index) {
        if (isValidIndex(index)) {
            questions.remove(index);
            System.out.println("\n✓ Question deleted successfully!");
            saveQuestionsToFile();
        } else {
            System.out.println("\n✗ Invalid question number!");
        }
    }
    
    /**
     * Get a question by index
     * @param index The index of the question
     * @return The question object or null if not found
     */
    public Question getQuestion(int index) {
        if (isValidIndex(index)) {
            return questions.get(index);
        }
        return null;
    }
    
    /**
     * Get all questions
     * @return ArrayList of all questions
     */
    public ArrayList<Question> getAllQuestions() {
        return questions;
    }
    
    /**
     * Get total number of questions
     * @return Number of questions in the quiz
     */
    public int getQuestionCount() {
        return questions.size();
    }
    
    /**
     * Display all questions in readable format
     */
    public void displayAllQuestions() {
        if (questions.isEmpty()) {
            System.out.println("\n✗ No questions available!");
            return;
        }
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ALL QUESTIONS (" + questions.size() + " total)");
        System.out.println("=".repeat(70));
        
        for (int i = 0; i < questions.size(); i++) {
            System.out.println("\n[Question " + (i + 1) + "]");
            System.out.println(questions.get(i).toString());
            System.out.println("-".repeat(70));
        }
    }
    
    /**
     * Validate if the index is within bounds
     * @param index The index to validate
     * @return true if valid, false otherwise
     */
    private boolean isValidIndex(int index) {
        return index >= 0 && index < questions.size();
    }
    
    /**
     * Save questions to a text file
     */
    public void saveQuestionsToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(QUESTIONS_FILE))) {
            oos.writeObject(questions);
            System.out.println("Questions saved to file.");
        } catch (IOException e) {
            System.out.println("Error saving questions: " + e.getMessage());
        }
    }
    
    /**
     * Load questions from a text file
     */
    @SuppressWarnings("unchecked")
    public void loadQuestionsFromFile() {
        File file = new File(QUESTIONS_FILE);
        if (!file.exists()) {
            return;
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(QUESTIONS_FILE))) {
            questions = (ArrayList<Question>) ois.readObject();
            System.out.println("Questions loaded from file.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading questions: " + e.getMessage());
            questions = new ArrayList<>();
        }
    }
}
