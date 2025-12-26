# CODE EXAMPLES & USAGE PATTERNS

## Complete Usage Example

### Example 1: Adding Questions as Admin

```
Console Output:
==============================================================================
ADMIN PANEL
==============================================================================
1. Add a new question
2. Edit an existing question
3. Delete a question
4. View all questions
5. Back to Main Menu
==============================================================================
Enter your choice (1-5): 1

==============================================================================
ADD NEW QUESTION
==============================================================================
Enter question text: What is the capital of France?

Enter 4 answer options:
Option 1: London
Option 2: Berlin
Option 3: Paris
Option 4: Madrid

Enter the correct answer number (1-4): 3

✓ Question added successfully!
Questions saved to file.
```

### Example 2: Taking a Quiz as User

```
Console Output:
==============================================================================
QUIZ START
==============================================================================
Total Questions: 3
==============================================================================

Press Enter to start the quiz...

======================================================================
Question 1: What is the capital of France?
======================================================================
1. London
2. Berlin
3. Paris
4. Madrid
Your answer (1-4): 3
✓ Correct!

======================================================================
Question 2: Which planet is closest to the sun?
======================================================================
1. Venus
2. Mercury
3. Earth
4. Mars
Your answer (1-4): 1
✗ Incorrect!

======================================================================
Question 3: What does HTML stand for?
======================================================================
1. Hyper Text Markup Language
2. High Tech Modern Language
3. Home Tool Markup Language
4. Hyperlinks and Text Markup Language
Your answer (1-4): 1
✓ Correct!

==============================================================================
QUIZ RESULTS
==============================================================================
Score: 2/3 (66.67%)
==============================================================================

DETAILED RESULTS:

Question 1: What is the capital of France?
Your Answer: 3. Paris
Status: ✓ CORRECT
----------------------------------------------------------------------
Question 2: Which planet is closest to the sun?
Your Answer: 1. Venus
Status: ✗ INCORRECT
Correct Answer: 2. Mercury
----------------------------------------------------------------------
Question 3: What does HTML stand for?
Your Answer: 1. Hyper Text Markup Language
Status: ✓ CORRECT
----------------------------------------------------------------------

==============================================================================
Good job! Keep practicing.
==============================================================================
```

---

## Code Snippets & Patterns

### 1. Creating a Question (Programmatic)

```java
// Create arrays for options
String[] options = {
    "London",
    "Berlin",
    "Paris",
    "Madrid"
};

// Create question object (correct answer index is 0-based)
Question q = new Question(
    "What is the capital of France?",
    options,
    2  // Index 2 = "Paris" (3rd option)
);

// Add to quiz
quiz.addQuestion(q);
```

### 2. Quiz Loop Pattern (Admin)

```java
while (running) {
    // Display menu
    System.out.println("MENU OPTIONS");
    System.out.print("Enter choice: ");
    
    // Get input
    int choice = scanner.nextInt();
    
    // Handle choice
    switch (choice) {
        case 1:
            // Do something
            break;
        case 2:
            // Do something else
            break;
        default:
            System.out.println("Invalid choice!");
    }
}
```

### 3. Input Validation Pattern

```java
// For integers
int answer = getIntInput();
while (answer < 1 || answer > 4) {
    System.out.print("Invalid! Enter 1-4: ");
    answer = getIntInput();
}

// For strings
String text = scanner.nextLine();
if (text.trim().isEmpty()) {
    System.out.println("✗ Cannot be empty!");
    return;
}
```

### 4. File Operations Pattern

```java
// Save to file
try {
    ObjectOutputStream oos = new ObjectOutputStream(
        new FileOutputStream("questions.txt")
    );
    oos.writeObject(questions);
    oos.close();
} catch (IOException e) {
    System.out.println("Error: " + e.getMessage());
}

// Load from file
try {
    ObjectInputStream ois = new ObjectInputStream(
        new FileInputStream("questions.txt")
    );
    questions = (ArrayList<Question>) ois.readObject();
    ois.close();
} catch (IOException | ClassNotFoundException e) {
    System.out.println("Error: " + e.getMessage());
}
```

### 5. Answer Checking Pattern

```java
// Check if answer is correct
if (question.isCorrect(userAnswer)) {
    score++;
    System.out.println("✓ Correct!");
} else {
    System.out.println("✗ Incorrect!");
    System.out.println("Correct: " + question.getCorrectAnswerText());
}
```

### 6. Score Calculation Pattern

```java
// Calculate percentage
int totalQuestions = quiz.getQuestionCount();
double percentage = (score * 100.0) / totalQuestions;

// Display with formatting
System.out.println("Score: " + score + "/" + totalQuestions);
System.out.println("Percentage: " + String.format("%.2f", percentage) + "%");

// Provide feedback
if (percentage >= 80) {
    System.out.println("Excellent performance!");
} else if (percentage >= 60) {
    System.out.println("Good job!");
} else {
    System.out.println("Please review the material.");
}
```

---

## Common Operations

### Operation 1: Add Question with Console Input

```java
// In Admin class
private void addNewQuestion() {
    // Get question text
    System.out.print("Enter question text: ");
    scanner.nextLine();  // Clear buffer
    String questionText = scanner.nextLine();
    
    // Get 4 options
    String[] options = new String[4];
    for (int i = 0; i < 4; i++) {
        System.out.print("Option " + (i + 1) + ": ");
        options[i] = scanner.nextLine();
    }
    
    // Get correct answer
    System.out.print("Enter correct answer (1-4): ");
    int correctAnswer = scanner.nextInt();
    
    // Create and add question
    Question q = new Question(questionText, options, correctAnswer - 1);
    quiz.addQuestion(q);
}
```

### Operation 2: Edit Question

```java
// Display current question
System.out.println("Current: " + currentQuestion.getQuestionText());

// Get new value (or keep current)
System.out.print("New value (or press Enter to keep): ");
String newValue = scanner.nextLine();

// Update if provided
if (!newValue.trim().isEmpty()) {
    currentQuestion.setQuestionText(newValue);
}

// Save changes
quiz.editQuestion(index, currentQuestion);
```

### Operation 3: Display All Questions

```java
public void displayAllQuestions() {
    if (questions.isEmpty()) {
        System.out.println("No questions available!");
        return;
    }
    
    for (int i = 0; i < questions.size(); i++) {
        System.out.println("[Question " + (i + 1) + "]");
        System.out.println(questions.get(i).toString());
        System.out.println("-".repeat(70));
    }
}
```

### Operation 4: Take Quiz

```java
// Initialize
int[] userAnswers = new int[questionCount];
int score = 0;

// For each question
for (int i = 0; i < questionCount; i++) {
    Question q = quiz.getQuestion(i);
    q.displayQuestion(i + 1);
    
    // Get answer
    System.out.print("Your answer (1-4): ");
    int answer = getIntInput();
    
    // Validate
    while (answer < 1 || answer > 4) {
        System.out.print("Invalid! Enter 1-4: ");
        answer = getIntInput();
    }
    
    // Store and check
    userAnswers[i] = answer;
    if (q.isCorrect(answer)) {
        score++;
    }
}
```

### Operation 5: Display Quiz Results

```java
// Calculate statistics
double percentage = (score * 100.0) / totalQuestions;

// Display score
System.out.println("Score: " + score + "/" + totalQuestions);
System.out.println("Percentage: " + String.format("%.2f", percentage) + "%");

// Display details
for (int i = 0; i < totalQuestions; i++) {
    Question q = quiz.getQuestion(i);
    System.out.println("Q" + (i + 1) + ": " + q.getQuestionText());
    System.out.println("Your answer: " + userAnswers[i]);
    
    if (q.isCorrect(userAnswers[i])) {
        System.out.println("✓ CORRECT");
    } else {
        System.out.println("✗ INCORRECT");
        System.out.println("Correct: " + q.getCorrectAnswerText());
    }
}
```

---

## Testing Code

### Test 1: Create Sample Questions

```java
// Add in Main.java for testing
public static void createSampleQuestions() {
    String[] options1 = {"London", "Berlin", "Paris", "Madrid"};
    quiz.addQuestion(new Question(
        "What is the capital of France?",
        options1,
        2
    ));
    
    String[] options2 = {"Venus", "Mercury", "Earth", "Mars"};
    quiz.addQuestion(new Question(
        "Which planet is closest to the sun?",
        options2,
        1
    ));
    
    String[] options3 = {"Good", "Bad", "Excellent", "Poor"};
    quiz.addQuestion(new Question(
        "How is this code?",
        options3,
        2
    ));
}
```

### Test 2: Automated Quiz Attempt

```java
// Simulating user taking quiz
public static void testQuizLogic() {
    User user = new User(quiz, scanner);
    
    // Simulate answers
    int[] answers = {3, 2, 3};  // Answers for 3 questions
    int score = 0;
    
    for (int i = 0; i < answers.length; i++) {
        if (quiz.getQuestion(i).isCorrect(answers[i])) {
            score++;
        }
    }
    
    System.out.println("Test Score: " + score + "/" + answers.length);
}
```

### Test 3: Verify File Persistence

```java
// Test save and load
public static void testFilePersistence() {
    Quiz quiz1 = new Quiz();
    System.out.println("Questions loaded: " + quiz1.getQuestionCount());
    
    // Add new question
    String[] opts = {"A", "B", "C", "D"};
    quiz1.addQuestion(new Question("Test?", opts, 0));
    
    // Load in new instance
    Quiz quiz2 = new Quiz();
    System.out.println("After reload: " + quiz2.getQuestionCount());
}
```

---

## Best Practices Demonstrated

### 1. **Encapsulation**
```java
// Private fields with public getters/setters
private String questionText;
public String getQuestionText() { ... }
public void setQuestionText(String text) { ... }
```

### 2. **Input Validation**
```java
// Check before using input
if (text.trim().isEmpty()) {
    System.out.println("Error: Cannot be empty!");
    return;
}
```

### 3. **Separation of Concerns**
```java
// Quiz handles data, Admin handles UI for adding
quiz.addQuestion(question);  // Quiz
admin.addNewQuestion();      // Admin
```

### 4. **Error Handling**
```java
try {
    // File operation
} catch (IOException e) {
    System.out.println("Error: " + e.getMessage());
}
```

### 5. **Resource Management**
```java
// Close resources properly
try (ObjectOutputStream oos = 
     new ObjectOutputStream(new FileOutputStream(file))) {
    // Use resource
}  // Auto-closes
```

### 6. **Code Reusability**
```java
// Helper method used in multiple places
private int getIntInput() {
    // Handles validation and error cases
}
```

### 7. **Meaningful Names**
```java
// Clear, descriptive names
ArrayList<Question> questions;      // Not 'q' or 'list'
int correctAnswer;                  // Not 'answer' or 'ans'
String questionText;                // Not 'text' or 't'
```

---

## Debugging Tips

### Issue: ArrayIndexOutOfBoundsException
```java
// BAD
return options[correctAnswer];  // Can throw if index invalid

// GOOD
if (correctAnswer >= 0 && correctAnswer < options.length) {
    return options[correctAnswer];
}
```

### Issue: NullPointerException
```java
// BAD
String text = scanner.nextLine();
if (text.isEmpty()) { ... }  // Can be null!

// GOOD
String text = scanner.nextLine();
if (text != null && text.trim().isEmpty()) { ... }
```

### Issue: Scanner Buffer Issues
```java
// BAD
int num = scanner.nextInt();
String text = scanner.nextLine();  // Gets empty string!

// GOOD
int num = scanner.nextInt();
scanner.nextLine();  // Clear buffer
String text = scanner.nextLine();  // Gets actual input
```

---

## Performance Considerations

| Operation | Time Complexity | Notes |
|-----------|-----------------|-------|
| Add Question | O(1) | ArrayList append |
| Get Question | O(1) | Array access |
| Delete Question | O(n) | Requires shifting |
| Search (not used) | O(n) | Linear scan needed |
| Save to File | O(n) | Serializes all questions |
| Load from File | O(n) | Deserializes all questions |

For 1000 questions, all operations are still very fast.

---

## Memory Usage

- Each Question object: ~300 bytes (text + 4 options)
- 1000 questions: ~300 KB
- Serialized file: Similar size
- ArrayList overhead: Negligible

No memory concerns for typical quiz sizes.

---

This documentation provides practical examples of how to use and extend the Quiz Management System!
