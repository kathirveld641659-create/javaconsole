# ARCHITECTURE & CLASS DOCUMENTATION

## System Architecture Overview

```
┌─────────────────────────────────────────────────────────────────┐
│                    QUIZ MANAGEMENT SYSTEM                       │
└─────────────────────────────────────────────────────────────────┘
                              │
                    ┌─────────┴─────────┐
                    │                   │
                ┌───▼────┐        ┌────▼────┐
                │  Main  │        │  Quiz   │ (Data Manager)
                └────────┘        └────┬────┘
                    │                  │
        ┌───────────┴──────────┐       │
        │                      │       │
    ┌───▼────┐         ┌──────▼──┐   │
    │ Admin  │         │  User   │   │
    └────────┘         └─────────┘   │
        │                   │         │
        └───────────┬───────┘         │
                    │                 │
                ┌───▼─────────────┐   │
                │  Question[]     │───┘
                │  (Data Model)   │
                └─────────────────┘
                    │
                    │ Serializes to
                    ▼
              questions.txt
              (File Storage)
```

## Class Hierarchy & Relationships

### 1. Main Class
**Responsibility:** Application entry point and main navigation

**Key Methods:**
- `main()` - Program execution starts here
- `displayWelcome()` - Shows welcome banner
- `displayMainMenu()` - Shows main menu options
- `adminLogin()` - Validates admin credentials
- `userLogin()` - Accepts user name
- `exitApplication()` - Cleanup and exit

**Relationships:**
- Creates and manages Quiz instance
- Creates Admin and User instances based on user choice
- Provides Scanner for input

**Key Variables:**
```java
static Quiz quiz;           // Shared quiz instance
static Scanner scanner;     // Input handler
```

---

### 2. Question Class
**Responsibility:** Represents a single multiple-choice question

**Attributes:**
```java
String questionText;        // The question prompt
String[] options;           // Array of 4 answer choices
int correctAnswer;          // Index of correct option (0-3)
```

**Key Methods:**
- `getQuestionText()` / `setQuestionText()` - Question text access
- `getOptions()` / `setOptions()` - Option management
- `getCorrectAnswer()` / `setCorrectAnswer()` - Answer access
- `displayQuestion(int)` - Console display formatting
- `isCorrect(int answer)` - Answer validation
- `getCorrectAnswerText()` - Returns correct option text

**Special Features:**
- Implements `Serializable` for file storage
- Input validation in setters
- Formatted console output with visual separators

**Data Example:**
```
Question: "What is 2+2?"
Options: [3, 4, 5, 6]
CorrectAnswer: 1 (value 4)
```

---

### 3. Quiz Class
**Responsibility:** Manages question collection and persistence

**Attributes:**
```java
ArrayList<Question> questions;           // All questions
static final String QUESTIONS_FILE;      // "questions.txt"
```

**Key Methods:**
- `addQuestion(Question)` - Adds new question
- `editQuestion(int, Question)` - Updates existing
- `deleteQuestion(int)` - Removes question
- `getQuestion(int)` - Retrieves single question
- `getAllQuestions()` - Returns all questions
- `getQuestionCount()` - Returns number of questions
- `displayAllQuestions()` - Console list view
- `saveQuestionsToFile()` - Binary serialization
- `loadQuestionsFromFile()` - Binary deserialization

**Design Pattern:** Data Access Object (DAO)
- Handles all data persistence
- Encapsulates ArrayList operations
- Single responsibility: data management

**File Format:**
- Binary serialized Java objects
- Uses ObjectOutputStream/ObjectInputStream
- Automatically handles complex data structures

---

### 4. Admin Class
**Responsibility:** Administrative interface for question management

**Attributes:**
```java
Quiz quiz;              // Reference to quiz
Scanner scanner;        // For user input
```

**Key Methods:**
- `adminMenu()` - Main admin loop
- `addNewQuestion()` - Interactive question addition
- `editQuestion()` - Interactive question editing
- `deleteQuestion()` - Interactive question deletion
- `getIntInput()` - Helper for integer validation

**User Workflow:**
```
adminMenu() Loop
    ├─ Display menu options
    ├─ Get user choice
    └─ Switch on choice:
        ├─ 1 → addNewQuestion()
        ├─ 2 → editQuestion()
        ├─ 3 → deleteQuestion()
        ├─ 4 → quiz.displayAllQuestions()
        └─ 5 → Return to Main
```

**Validation:**
- Requires 4 options for each question
- Correct answer must be 1-4
- Confirmation required for deletion
- Input error handling for non-integers

---

### 5. User Class
**Responsibility:** Quiz taking interface and scoring

**Attributes:**
```java
Quiz quiz;              // Reference to quiz
Scanner scanner;        // For user input
int score;              // Current score
int[] userAnswers;      // Array of user answers
```

**Key Methods:**
- `userMenu()` - Main user loop
- `displayInstructions()` - Quiz rules
- `takeQuiz()` - Main quiz logic
- `displayResults()` - Results and feedback

**Quiz Flow:**
```
takeQuiz()
    ├─ Check if questions exist
    ├─ Initialize score and answer array
    ├─ For each question:
    │   ├─ Display question
    │   ├─ Get and validate answer (1-4)
    │   ├─ Check correctness
    │   ├─ Update score
    │   └─ Provide instant feedback
    └─ displayResults()
```

**Scoring System:**
- Points: 1 per correct answer
- Percentage: (score / totalQuestions) * 100
- Performance feedback based on percentage:
  - ≥80%: "Excellent performance!"
  - ≥60%: "Good job! Keep practicing."
  - ≥40%: "You need more practice."
  - <40%: "Please review the material."

**Result Display:**
- Score and percentage
- Question-by-question breakdown
- User's answer vs. correct answer
- Status indicator (✓/✗)

---

## Data Flow Diagrams

### Adding a Question (Admin)
```
Admin.addNewQuestion()
    │
    ├─ Input: questionText
    ├─ Input: 4 options
    ├─ Input: correctAnswer (1-4)
    │
    ├─ Validate inputs
    │   └─ Check not empty, answer in range
    │
    ├─ Create Question object
    │   └─ Convert answer to 0-based index
    │
    ├─ quiz.addQuestion(question)
    │   ├─ questions.add(question)
    │   └─ saveQuestionsToFile()
    │       ├─ ObjectOutputStream writes questions
    │       └─ Saves to "questions.txt"
    │
    └─ Display success message
```

### Taking a Quiz (User)
```
User.takeQuiz()
    │
    ├─ Initialize: score = 0, userAnswers[] = []
    │
    ├─ For each question (i = 0 to count-1):
    │   │
    │   ├─ question = quiz.getQuestion(i)
    │   ├─ question.displayQuestion(i+1)
    │   │
    │   ├─ Input: userAnswer (1-4)
    │   ├─ Validate: 1 ≤ answer ≤ 4
    │   │
    │   ├─ Store: userAnswers[i] = userAnswer
    │   │
    │   ├─ Check: question.isCorrect(userAnswer)
    │   │   ├─ If YES: score++ → Show "✓ Correct!"
    │   │   └─ If NO: Show "✗ Incorrect!"
    │   │
    │   └─ Continue to next question
    │
    └─ displayResults()
        ├─ Show: score/total and percentage
        ├─ For each question:
        │   ├─ Show question text
        │   ├─ Show user's answer
        │   ├─ Show if correct/incorrect
        │   └─ If wrong: Show correct answer
        └─ Show performance feedback
```

### Loading Questions (Startup)
```
Quiz()
    │
    ├─ new ArrayList<Question>()
    │
    └─ loadQuestionsFromFile()
        │
        ├─ Check if "questions.txt" exists
        │
        ├─ If YES:
        │   ├─ ObjectInputStream reads file
        │   ├─ Deserialize ArrayList<Question>
        │   └─ Populate questions list
        │
        ├─ If NO:
        │   └─ Initialize empty ArrayList
        │
        └─ Print status message
```

---

## Design Patterns Used

### 1. **Model-View-Controller (MVC) Pattern**
- **Model:** Question, Quiz classes
- **View:** Admin, User classes (console UI)
- **Controller:** Main class (navigation)

### 2. **Singleton Pattern (Implicit)**
- Single Quiz instance shared across Admin and User
- Ensures data consistency

### 3. **Data Access Object (DAO) Pattern**
- Quiz class encapsulates data persistence
- Separates business logic from data storage

### 4. **Template Method Pattern**
- Admin and User classes follow similar menu loop structure

---

## Input Validation Strategy

### Question Input Validation
```
Question Text → Not empty ✓
4 Options → Not empty each ✓
Correct Answer → 1-4 range ✓
```

### Admin Input Validation
```
Password → "admin123" ✓
Question data → As above ✓
Question number → 1 to count ✓
Confirmation → yes/y ✓
Menu choice → 1-5 range ✓
```

### User Input Validation
```
Name → Not empty ✓
Menu choice → 1-3 range ✓
Quiz answer → 1-4 range ✓
Auto-retry → If invalid input ✓
```

### Integer Input Helper
```java
private int getIntInput() {
    try {
        return scanner.nextInt();
    } catch (Exception e) {
        scanner.nextLine();  // Clear buffer
        return -1;  // Invalid choice indicator
    }
}
```

---

## File Storage Format

### Questions File (questions.txt)
- **Format:** Binary serialized Java objects
- **Type:** ObjectOutputStream format
- **Content:** ArrayList<Question>
- **Encoding:** Java serialization

**Advantages:**
- Preserves complex object structure
- Automatic type handling
- No manual parsing needed

**Limitations:**
- Not human-readable
- Version compatibility issues possible
- File corrupted if partially written

---

## Error Handling Strategy

### Type 1: Input Validation Errors
```
Action: Show error message
Example: "Correct answer must be between 0-3!"
Recovery: Re-prompt user
```

### Type 2: File I/O Errors
```
Action: Catch IOException
Example: "Error saving questions: <message>"
Recovery: Continue with in-memory data
```

### Type 3: Index Out of Bounds
```
Action: Check with isValidIndex()
Example: "Invalid question number!"
Recovery: Return null, show error
```

### Type 4: Invalid Menu Choice
```
Action: Return -1 from getIntInput()
Example: "Invalid choice! Please enter..."
Recovery: Loop repeats until valid input
```

---

## Extension Points (Future Enhancements)

### 1. Question Repository
Replace ArrayList with database:
```java
interface IQuestionRepository {
    void save(Question q);
    Question findById(int id);
    List<Question> findAll();
}
```

### 2. Question Categories
Add category field:
```java
public enum Category {
    GENERAL_KNOWLEDGE,
    SCIENCE,
    HISTORY,
    TECHNOLOGY
}
```

### 3. Difficulty Levels
Add difficulty field:
```java
public enum Difficulty {
    EASY,
    MEDIUM,
    HARD
}
```

### 4. User Authentication
Replace simple password:
```java
class AuthenticationService {
    boolean authenticate(String username, String password);
}
```

### 5. Quiz Statistics
Track user performance:
```java
class QuizResult {
    String userName;
    int score;
    LocalDateTime timestamp;
    double percentage;
}
```

---

## Summary

| Component | Purpose | Responsibilities |
|-----------|---------|-----------------|
| Main | Entry Point | Menu navigation, role selection |
| Quiz | Data Manager | CRUD operations, persistence |
| Question | Data Model | Question structure |
| Admin | Admin UI | Question management interface |
| User | User UI | Quiz interface, scoring |

**Total Classes:** 5
**Total Methods:** ~40+
**Total Lines of Code:** ~800+
**Design Principles:** OOP, Separation of Concerns, Single Responsibility

This architecture is flexible, maintainable, and easily extensible for future features!
