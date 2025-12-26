# QUICK START GUIDE

## Installation & Running

### On Windows (Recommended)
1. Open Command Prompt in the project directory
2. Double-click `compile.bat` OR run: `compile.bat`
3. Choose "Y" to run immediately, or later use: `java Main`

### On Linux/Mac
1. Open Terminal in the project directory
2. Make the script executable: `chmod +x compile.sh`
3. Run: `./compile.sh`
4. Or manually compile: `javac *.java` then `java Main`

### Manual Compilation (All Platforms)
```
javac *.java
java Main
```

## First Time Setup (5 Minutes)

### Step 1: Add Sample Questions (Admin)
1. Select "1. Login as Admin"
2. Enter password: **admin123**
3. Select "1. Add a new question"
4. Add these 3 quick questions:

**Question 1:**
- Text: What is the capital of Japan?
- Options:
  1. Seoul
  2. Tokyo
  3. Bangkok
  4. Beijing
- Correct Answer: 2

**Question 2:**
- Text: Which planet is closest to the sun?
- Options:
  1. Venus
  2. Mercury
  3. Earth
  4. Mars
- Correct Answer: 2

**Question 3:**
- Text: What does HTML stand for?
- Options:
  1. Hyper Text Markup Language
  2. High Tech Modern Language
  3. Home Tool Markup Language
  4. Hyperlinks and Text Markup Language
- Correct Answer: 1

### Step 2: Take a Quiz (User)
1. Return to main menu (select option 5 in Admin menu)
2. Select "2. Login as User"
3. Enter any name (e.g., "John")
4. Select "1. Take a Quiz"
5. Press Enter to start
6. Answer the 3 questions
7. See your results!

## Main Features Demo

### Admin Tasks (Requires password: admin123)

**Adding Questions:**
- Go to Admin Panel → Add a new question
- Enter question text, 4 options, and correct answer number (1-4)
- Question is automatically saved

**Editing Questions:**
- Go to Admin Panel → Edit an existing question
- Select question number to edit
- Update any field (leave blank to keep current value)
- Changes are automatically saved

**Viewing Questions:**
- Go to Admin Panel → View all questions
- See all questions with options and correct answers
- Useful for verification before quiz

**Deleting Questions:**
- Go to Admin Panel → Delete a question
- Select question to delete
- Confirm deletion (type "yes" or "y")

### User Tasks

**Taking a Quiz:**
- Login as User → Take a Quiz
- Answer each question one by one
- Get instant feedback (✓ Correct / ✗ Incorrect)
- After last question, see:
  - Total Score with Percentage
  - Detailed Results for each question
  - Correct answers for wrong responses
  - Performance message

**Quiz Features:**
- Cannot modify answers after submission
- Each question displays with 4 options
- Automatic validation of answers (must be 1-4)
- Detailed feedback on wrong answers

## Admin Password

- **Username**: Admin
- **Password**: admin123

(To change: Edit Main.java, find adminLogin() method)

## Data Persistence

- All questions are automatically saved to `questions.txt`
- Questions are loaded automatically when you start the app
- To reset: Delete `questions.txt` or just add new questions

## Console Menu Navigation

```
┌─────────────────────────────────────┐
│    MAIN MENU                        │
├─────────────────────────────────────┤
│ 1. Login as Admin                   │
│ 2. Login as User                    │
│ 3. Exit Application                 │
└─────────────────────────────────────┘
          ↓
    ┌──────────────┬──────────────┐
    ↓              ↓
  ADMIN          USER
  Menu           Menu
    │              │
    ├─Add Q         ├─Take Quiz
    ├─Edit Q        ├─Instructions
    ├─Delete Q      └─Back
    ├─View All
    └─Back
```

## Keyboard Input Guide

| Action | Input |
|--------|-------|
| Select menu option | Type number (1, 2, 3, etc.) + Enter |
| Enter text (questions, options) | Type text + Enter |
| Confirm deletion | Type "yes" or "y" + Enter |
| Answer quiz question | Type number (1, 2, 3, or 4) + Enter |
| Password entry | Type password + Enter |

## Troubleshooting

### "Cannot find symbol" Error
**Solution:** Make sure all .java files are in the same folder and compile with: `javac *.java`

### "Main class not found" Error
**Solution:** Compile all files first: `javac *.java` then run: `java Main`

### Questions disappeared after restart
**Solution:** Check if `questions.txt` was deleted. If corrupted, delete it and add questions again.

### Input doesn't respond
**Solution:** Always press Enter after typing. Make sure you're entering valid numbers for menus.

### Wrong answers showing as correct
**Solution:** Ensure you selected the correct answer number (1-4) when adding questions in Admin panel.

## Common Tasks

### How to add 10 sample questions quickly?
See `SAMPLE_QUESTIONS.txt` for 10 pre-defined questions with answers. Add them one by one through Admin panel.

### How to test if everything works?
1. Add 5 questions as Admin
2. Take a quiz as User
3. Answer some correctly, some incorrectly
4. Check if results are accurate

### How to share questions with someone?
Send them the `questions.txt` file. They can replace their file with yours to have same questions.

### How to reset all questions?
Delete `questions.txt` file. A new one will be created when you add the first question.

## File Descriptions

| File | Purpose |
|------|---------|
| Main.java | Application entry point, main menu |
| Admin.java | Admin panel and question management |
| User.java | User quiz interface and scoring |
| Question.java | Question data structure |
| Quiz.java | Question storage and file I/O |
| compile.bat | Windows compilation script |
| compile.sh | Linux/Mac compilation script |
| questions.txt | Stored questions (auto-created) |
| README.md | Full documentation |
| SAMPLE_QUESTIONS.txt | Sample questions reference |

## Next Steps

1. **Customize:** Edit the code to add your own questions or features
2. **Enhance:** Add difficulty levels, categories, or timed quizzes
3. **Deploy:** Share with students or use in classrooms
4. **Extend:** Connect to database or add GUI using Swing/JavaFX

## Support

For issues or questions about the code, refer to:
- README.md - Full documentation
- SAMPLE_QUESTIONS.txt - Example questions
- Code comments - Detailed explanations in .java files

Enjoy your Quiz Management System!
