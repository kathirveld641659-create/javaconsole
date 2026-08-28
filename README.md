<div align="center">

<h1>📝 Quiz Management System</h1>

<p>A role-based Java console application for creating, managing, and taking multiple-choice quizzes.</p>

![Java](https://img.shields.io/badge/Java-8+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/OOP-Design-5C6BC0?style=for-the-badge&logo=buffer&logoColor=white)
![Serialization](https://img.shields.io/badge/Serialization-File%20I%2FO-43A047?style=for-the-badge&logo=files&logoColor=white)
![Admin](https://img.shields.io/badge/Role-Admin-E53935?style=for-the-badge&logo=shield&logoColor=white)
![User](https://img.shields.io/badge/Role-User-1E88E5?style=for-the-badge&logo=person&logoColor=white)
![Platform](https://img.shields.io/badge/Platform-Cross--Platform-8E24AA?style=for-the-badge&logo=linux&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-00ACC1?style=for-the-badge&logo=opensourceinitiative&logoColor=white)

</div>

---

## 🗂️ Table of Contents

- [Overview](#-overview)
- [Key Features](#-key-features)
- [Architecture](#-architecture)
- [Project Structure](#-project-structure)
- [Prerequisites](#-prerequisites)
- [Getting Started](#-getting-started)
- [Usage Guide](#-usage-guide)
- [Application Flow](#-application-flow)
- [Data Persistence](#-data-persistence)
- [Changing the Admin Password](#-changing-the-admin-password)
- [Troubleshooting](#-troubleshooting)
- [Future Enhancements](#-future-enhancements)
- [Contributing](#-contributing)
- [License](#-license)

---

## 🌟 Overview

**Quiz Management System** is a fully functional, console-based Java application that delivers a complete end-to-end quiz platform — from content creation to quiz delivery and scoring. It uses a **role-based access control** model with two distinct roles:

- 🔐 **Administrator** — manages the question bank (add, edit, delete, view)
- 👤 **User** — takes quizzes and receives instant scored feedback

Built on core Java with **Object Serialization** for data persistence, the system runs on any platform with JDK 8+ and requires no external dependencies.

---

## ✨ Key Features

### 🔐 For Administrators
- **Secure Login** — Password-protected admin panel (default: `admin123`)
- **Add Questions** — Create multiple-choice questions with 4 options and a correct answer
- **Edit Questions** — Update question text, options, or correct answer at any time
- **Delete Questions** — Remove questions with a confirmation step to prevent accidents
- **View All Questions** — Review the full question bank with answers before a quiz

### 👤 For Users
- **Name-based Login** — No password needed; just enter your name to begin
- **Take Quiz** — Answer all available questions one by one in sequence
- **Instant Feedback** — See ✓ Correct or ✗ Incorrect immediately after each answer
- **Detailed Score Report** — Final score, percentage, and per-question breakdown
- **Correct Answer Display** — The right answer is shown for every wrong response

### ⚙️ System-wide
- **Auto-save & Auto-load** — Question bank persists across sessions via Java Serialization
- **Input Validation** — Handles invalid types and out-of-range entries gracefully
- **Cross-Platform Scripts** — `compile.bat` (Windows) and `compile.sh` (Linux/macOS)
- **Clean Console UI** — Formatted banners, separators, and Unicode icons throughout

---

## 🏗️ Architecture

The project follows a clean **Object-Oriented Design** — five focused classes, each with a single responsibility:

```
┌─────────────────────────────────────────────────────────────┐
│                          Main.java                          │
│            (Entry Point & Main Menu Controller)             │
└──────────────────────┬───────────────────┬──────────────────┘
                       │                   │
           ┌───────────▼──────┐   ┌────────▼────────────┐
           │   Admin.java     │   │     User.java        │
           │  (Admin Panel &  │   │  (Quiz Interface &   │
           │   CRUD Ops)      │   │   Scoring Engine)    │
           └───────┬──────────┘   └────────┬─────────────┘
                   │                       │
           ┌───────▼───────────────────────▼──────────┐
           │                 Quiz.java                 │
           │    (Question Store & File I/O Manager)    │
           └───────────────────┬──────────────────────┘
                               │
                   ┌───────────▼────────────┐
                   │      Question.java      │
                   │  (Serializable Entity)  │
                   └───────────┬────────────┘
                               │
                   ┌───────────▼────────────┐
                   │      questions.txt      │
                   │  (Binary Data Store)    │
                   └────────────────────────┘
```

---

## 📁 Project Structure

```
java-console-project/
│
├── Main.java           # Entry point — main menu & role-based routing
├── Admin.java          # Admin panel — full CRUD on questions
├── User.java           # User interface — quiz flow, scoring, results
├── Quiz.java           # Question store — ArrayList + file I/O
├── Question.java       # Question model — implements Serializable
│
├── compile.bat         # Windows: one-click compile & run
├── compile.sh          # Linux/macOS: compile & run script
│
├── questions.txt       # Auto-generated binary question database
├── README.md           # Project documentation (this file)
└── QUICKSTART.md       # Quick setup reference
```

| Class | Responsibility |
|---|---|
| `Main.java` | Bootstraps app, shows main menu, routes to Admin or User |
| `Admin.java` | Admin sub-menu, all question CRUD operations |
| `User.java` | Quiz session management, answer evaluation, results display |
| `Quiz.java` | Holds `ArrayList<Question>`, serializes/deserializes to `questions.txt` |
| `Question.java` | Stores question text, 4 options, and correct answer index |

---

## ✅ Prerequisites

You only need one thing installed:

- **Java Development Kit (JDK) 8 or higher**
  - 🔗 [Adoptium Temurin](https://adoptium.net/) *(recommended, free)*
  - 🔗 [Oracle JDK](https://www.oracle.com/java/technologies/downloads/)

Verify your installation:

```bash
java -version
javac -version
```

Both should print `1.8` or higher.

---

## 🚀 Getting Started

### 🪟 Option 1 — Windows (Recommended)

Double-click `compile.bat`, or open Command Prompt and run:

```cmd
compile.bat
```

Enter **`Y`** when prompted to launch immediately after compilation.

---

### 🐧 Option 2 — Linux / macOS

```bash
# Make executable (first time only)
chmod +x compile.sh

# Compile and run
./compile.sh
```

---

### 💻 Option 3 — Manual (Any OS)

```bash
# Compile
javac *.java

# Run
java Main
```

---

## 📋 Usage Guide

### Step 1 — Add Questions as Admin

1. Launch the app → enter **`1`** (Login as Admin)
2. Password: **`admin123`**
3. Enter **`1`** → Add a new question
4. Enter question text → 4 options → correct answer number (1–4)
5. Repeat for more questions → **`5`** to return to Main Menu

### Step 2 — Take a Quiz as User

1. Enter **`2`** (Login as User) → type your name
2. Enter **`1`** → Take a Quiz
3. Answer each question (type 1–4 + Enter)
4. View your **final score**, **percentage**, and **full breakdown**

---

### 🖥️ Console Menu Layout

**Main Menu**
```
======================================================================
MAIN MENU
======================================================================
1. Login as Admin
2. Login as User
3. Exit Application
======================================================================
```

**Admin Panel**
```
======================================================================
ADMIN PANEL
======================================================================
1. Add a new question
2. Edit an existing question
3. Delete a question
4. View all questions
5. Back to Main Menu
======================================================================
```

**User Panel**
```
======================================================================
USER PANEL
======================================================================
1. Take a Quiz
2. Quiz Instructions
3. Back to Main Menu
======================================================================
```

---

## 🔄 Application Flow

```
                    ┌─────────────────────┐
                    │   Start Application  │
                    └──────────┬──────────┘
                               │
                    ┌──────────▼──────────┐
                    │      Main Menu       │
                    └────┬───────────┬────┘
                         │           │
             ┌───────────▼──┐   ┌────▼──────────────┐
             │  Admin Login  │   │    User Login      │
             │ (Password)    │   │   (Name entry)     │
             └───────┬───────┘   └──────┬─────────────┘
                     │                  │
             ┌───────▼───────┐   ┌──────▼─────────────┐
             │  Admin Panel  │   │    User Panel       │
             │  ─ Add Q      │   │  ─ Take Quiz        │
             │  ─ Edit Q     │   │    ├─ Question      │
             │  ─ Delete Q   │   │    ├─ Answer        │
             │  ─ View All   │   │    ├─ Feedback      │
             └───────────────┘   │    └─ Score Report  │
                                 └────────────────────┘
```

---

## 💾 Data Persistence

| Behavior | Detail |
|---|---|
| **Auto-save** | Written to disk after every Add, Edit, or Delete |
| **Auto-load** | Loaded from `questions.txt` on every startup |
| **Share** | Send `questions.txt` to share your question bank |
| **Reset** | Delete `questions.txt` to start fresh — recreated on next add |

> ⚠️ `questions.txt` stores **binary serialized data** — do not edit it in a text editor.

---

## 🔧 Changing the Admin Password

Find this block in `Main.java` inside `adminLogin()`:

```java
if (password.equals("admin123")) {
    // Authenticated
}
```

Replace `"admin123"` with your new password, then recompile:

```bash
javac *.java
```

---

## 🐛 Troubleshooting

| Problem | Cause | Fix |
|---|---|---|
| `cannot find symbol` | Source files split across folders | Run `javac *.java` from the project directory |
| `Could not find or load main class Main` | Not compiled yet | Run `javac *.java` first, then `java Main` |
| Questions gone after restart | `questions.txt` deleted or corrupted | Delete the file and re-add questions via Admin |
| Input not responding | Non-numeric input entered | Always press **Enter**; use numbers for menus |
| `InvalidClassException` on start | Serialization version mismatch | Delete `questions.txt` and restart |
| Wrong answer flagged as correct | Correct answer number set wrong on add | Edit the question in Admin panel |

---

## 🚀 Future Enhancements

- [ ] **Timed Quizzes** — Per-question countdown timer
- [ ] **Difficulty Levels** — Easy / Medium / Hard tags on questions
- [ ] **Question Categories** — Science, History, Math, etc.
- [ ] **Multi-User Score Tracking** — Individual user history and stats
- [ ] **Leaderboard** — Ranked performance across users
- [ ] **Database Integration** — Replace file I/O with SQLite or MySQL
- [ ] **GUI Interface** — Swing or JavaFX graphical frontend
- [ ] **CSV / JSON Import** — Bulk question import from files
- [ ] **Randomized Order** — Shuffle questions and options each session
- [ ] **Secure Passwords** — Hashed admin credentials

---

## 🤝 Contributing

Contributions are welcome! Here's how:

1. **Fork** this repository
2. **Create** a feature branch:
   ```bash
   git checkout -b feature/your-feature-name
   ```
3. **Commit** with a clear message:
   ```bash
   git commit -m "feat: add timed quiz support"
   ```
4. **Push** and open a **Pull Request**

Please write clean, well-commented code consistent with the existing style.

---

## 📄 License

This project is licensed under the **MIT License** — free to use, modify, and distribute.

---

<div align="center">

**Built with ☕ Java — Simple. Reliable. Extensible.**

*For quick setup, see [QUICKSTART.md](QUICKSTART.md)*

</div>


</div>

---

## 📖 Table of Contents

- [Overview](#-overview)
- [Features](#-features)
- [Architecture](#-architecture)
- [Project Structure](#-project-structure)
- [Prerequisites](#-prerequisites)
- [Getting Started](#-getting-started)
- [Usage Guide](#-usage-guide)
- [Application Flow](#-application-flow)
- [Data Persistence](#-data-persistence)
- [Changing the Admin Password](#-changing-the-admin-password)
- [Troubleshooting](#-troubleshooting)
- [Future Enhancements](#-future-enhancements)
- [Contributing](#-contributing)
- [License](#-license)

---

## 🌟 Overview

The **Quiz Management System** is a Java-based console application that provides a complete end-to-end solution for creating, managing, and taking multiple-choice quizzes. The system implements a **role-based access control** model with two distinct roles — **Administrator** and **User** — each with a dedicated interface and set of capabilities.

Designed with simplicity and extensibility in mind, this application uses **Java Object Serialization** to persist quiz data automatically across sessions, ensuring questions are never lost between runs.

---

## ✨ Features

### 🔐 Administrator Role

| Feature | Description |
|---|---|
| **Secure Login** | Password-protected admin panel (default: `admin123`) |
| **Add Questions** | Create new multiple-choice questions with 4 answer options |
| **Edit Questions** | Modify existing question text, options, or correct answer |
| **Delete Questions** | Remove questions with a confirmation prompt to prevent accidental deletion |
| **View All Questions** | Display every question with all options and correct answers highlighted |

### 👤 User Role

| Feature | Description |
|---|---|
| **Name-based Login** | Simple, no-password login by entering your name |
| **Take Quiz** | Answer all available questions sequentially |
| **Instant Feedback** | Immediate ✓ / ✗ feedback displayed after each answer |
| **Detailed Results** | Score, percentage, and per-question breakdown at the end |
| **Correct Answer Display** | Shows the right answer for every question answered incorrectly |

### ⚙️ System Features

| Feature | Description |
|---|---|
| **Data Persistence** | Questions saved automatically via Java Object Serialization |
| **Input Validation** | Gracefully handles invalid types and out-of-range values |
| **Cross-Platform Scripts** | `compile.bat` for Windows, `compile.sh` for Linux/macOS |
| **Clean Console UI** | Formatted output with separators, banners, and Unicode symbols |

---

## 🏗️ Architecture

The project follows a clean **Object-Oriented Design** with a clear separation of concerns across five classes:

```
┌─────────────────────────────────────────────────────────────┐
│                          Main.java                          │
│            (Entry Point & Main Menu Controller)             │
└──────────────────────┬───────────────────┬──────────────────┘
                       │                   │
           ┌───────────▼──────┐   ┌────────▼────────────┐
           │   Admin.java     │   │     User.java        │
           │  (Admin Panel &  │   │  (Quiz Interface &   │
           │   CRUD Ops)      │   │   Scoring Engine)    │
           └───────┬──────────┘   └────────┬─────────────┘
                   │                       │
           ┌───────▼───────────────────────▼──────────┐
           │                 Quiz.java                 │
           │    (Question Store & File I/O Manager)    │
           └───────────────────┬──────────────────────┘
                               │
                   ┌───────────▼────────────┐
                   │      Question.java      │
                   │  (Serializable Data     │
                   │   Model / Entity)       │
                   └───────────┬────────────┘
                               │
                   ┌───────────▼────────────┐
                   │      questions.txt      │
                   │  (Serialized Data File) │
                   └────────────────────────┘
```

---

## 📁 Project Structure

```
java-console-project/
│
├── Main.java           # Application entry point; handles main menu & role routing
├── Admin.java          # Administrator panel; CRUD operations for questions
├── User.java           # User interface; quiz-taking flow and results display
├── Quiz.java           # Question collection manager; file I/O (save/load)
├── Question.java       # Question data model; implements Serializable
│
├── compile.bat         # One-click compilation & run script for Windows
├── compile.sh          # Compilation & run script for Linux/macOS
│
├── questions.txt       # Auto-generated serialized question database
│
├── README.md           # This file — full project documentation
└── QUICKSTART.md       # Condensed setup guide for quick reference
```

### Class Responsibilities

| Class | Responsibility |
|---|---|
| `Main.java` | Bootstraps the app, renders the main menu, and routes to Admin or User login |
| `Admin.java` | Provides the admin sub-menu and all question CRUD operations |
| `User.java` | Manages the quiz session, answer evaluation, and results display |
| `Quiz.java` | Holds the `ArrayList<Question>`, serializes/deserializes to `questions.txt` |
| `Question.java` | Encapsulates question text, 4 answer options, and the correct answer index |

---

## ✅ Prerequisites

- **Java Development Kit (JDK) 8 or higher** must be installed.
  - Download from [Adoptium (Temurin)](https://adoptium.net/) *(recommended)*
  - Or from [Oracle JDK](https://www.oracle.com/java/technologies/downloads/)

Verify your installation by running:

```bash
java -version
javac -version
```

Both commands should print a version number of `1.8` or higher.

---

## 🚀 Getting Started

### Option 1 — Windows (Recommended)

Double-click `compile.bat`, **or** run the following from Command Prompt:

```cmd
compile.bat
```

When prompted, enter **`Y`** to launch the application immediately after compilation.

### Option 2 — Linux / macOS

```bash
# Make the script executable (first time only)
chmod +x compile.sh

# Compile and run
./compile.sh
```

### Option 3 — Manual Compilation (Any OS)

```bash
# Step 1: Compile all Java source files
javac *.java

# Step 2: Run the application
java Main
```

---

## 📋 Usage Guide

### First-Time Setup (approx. 5 minutes)

**Step 1 — Add Questions as Admin**

1. Launch the application. The main menu is displayed.
2. Enter **`1`** to login as Admin.
3. Enter the default password: **`admin123`**
4. Enter **`1`** to add a new question.
5. Follow the prompts:
   - Type the question text and press Enter.
   - Type each of the 4 answer options and press Enter.
   - Enter the number of the correct option (1–4) and press Enter.
6. Repeat to add more questions.
7. Enter **`5`** to return to the Main Menu.

**Step 2 — Take a Quiz as User**

1. Enter **`2`** to login as User.
2. Enter any name (e.g., `Abu`) and press Enter.
3. Enter **`1`** to take the quiz.
4. Answer each question by typing a number (1–4) and pressing Enter.
5. View your final **score**, **percentage**, and **question-by-question breakdown**.

---

### Admin Panel Menu

```
======================================================================
ADMIN PANEL
======================================================================
1. Add a new question
2. Edit an existing question
3. Delete a question
4. View all questions
5. Back to Main Menu
======================================================================
```

### User Panel Menu

```
======================================================================
USER PANEL
======================================================================
1. Take a Quiz
2. Quiz Instructions
3. Back to Main Menu
======================================================================
```

---

## 🔄 Application Flow

```
                        ┌────────────────────┐
                        │  Start Application  │
                        └─────────┬──────────┘
                                  │
                        ┌─────────▼──────────┐
                        │     Main Menu       │
                        └──┬──────────────┬──┘
                           │              │
              ┌────────────▼───┐    ┌─────▼────────────┐
              │  Admin Login   │    │   User Login      │
              │ (Enter Pass)   │    │  (Enter Name)     │
              └────────┬───────┘    └─────┬─────────────┘
                       │                  │
              ┌────────▼───────┐   ┌──────▼─────────────┐
              │  Admin Panel   │   │    User Panel       │
              │ ─ Add Q        │   │ ─ Take Quiz         │
              │ ─ Edit Q       │   │   ├─ Show Question  │
              │ ─ Delete Q     │   │   ├─ Accept Answer  │
              │ ─ View All Q   │   │   ├─ Instant Result │
              └────────────────┘   │   └─ Final Score    │
                                   └────────────────────┘
```

---

## 💾 Data Persistence

Questions are stored using **Java Object Serialization** in `questions.txt` located in the project root.

| Behavior | Details |
|---|---|
| **Auto-save** | Questions are written to disk after every Add, Edit, or Delete |
| **Auto-load** | The question bank is loaded from `questions.txt` on every startup |
| **Sharing** | Copy `questions.txt` to share your question bank with others |
| **Resetting** | Delete `questions.txt` to clear the question bank; it is recreated on the next add |

> ⚠️ **Note:** Although named `questions.txt`, this file contains **binary serialized data** and is not intended to be edited in a plain text editor.

---

## 🔧 Changing the Admin Password

The admin password is defined in `Main.java` inside the `adminLogin()` method:

```java
// Main.java — adminLogin() method
if (password.equals("admin123")) {
    // Authenticated — grant access
}
```

To change it:
1. Open `Main.java` in any text editor.
2. Replace `"admin123"` with your new password.
3. Recompile the project:
   ```bash
   javac *.java
   ```

---

## 🐛 Troubleshooting

| Problem | Likely Cause | Solution |
|---|---|---|
| `cannot find symbol` compile error | Source files are in different directories | Ensure all `.java` files are in the same folder and run `javac *.java` from there |
| `Could not find or load main class Main` | Project not compiled | Run `javac *.java` first, then `java Main` |
| Questions missing after restart | `questions.txt` deleted or corrupted | Delete `questions.txt` and re-add questions via the Admin panel |
| Input seems unresponsive | Wrong input type entered | Always press **Enter** after typing; use only numbers for menu selections |
| `InvalidClassException` on startup | Serialization version mismatch after code change | Delete `questions.txt` and restart the application |
| Wrong question marked correct | Correct answer set incorrectly during creation | Edit the question via the Admin panel and update the answer number |

---

## 🚀 Future Enhancements

- [ ] **Timed Quizzes** — Add a countdown timer per question or for the full quiz session
- [ ] **Difficulty Levels** — Tag questions as Easy, Medium, or Hard
- [ ] **Question Categories** — Organize by subject (Science, History, Math, etc.)
- [ ] **Multi-User Score Tracking** — Record and display individual user history
- [ ] **Leaderboard** — Rank participants by quiz performance
- [ ] **Database Integration** — Replace file serialization with SQLite or MySQL
- [ ] **Graphical Interface** — Migrate to a Swing or JavaFX GUI
- [ ] **CSV / JSON Import** — Bulk-import questions from standard file formats
- [ ] **Randomized Order** — Shuffle question and option order each session
- [ ] **Secure Password Storage** — Hash admin passwords instead of plain-text comparison

---

## 🤝 Contributing

Contributions are welcome! To get started:

1. **Fork** this repository.
2. **Create** a feature branch:
   ```bash
   git checkout -b feature/your-feature-name
   ```
3. **Commit** your changes with a clear message:
   ```bash
   git commit -m "feat: add timed quiz support"
   ```
4. **Push** to your fork and open a **Pull Request**.

Please keep code clean, well-commented, and consistent with the existing style.

---

## 📄 License

This project is licensed under the **MIT License** — you are free to use, modify, and distribute it for personal or commercial purposes. See the `LICENSE` file for details.

---

<div align="center">

**Built with ☕ Java — Simple. Reliable. Extensible.**

*For quick setup, see [QUICKSTART.md](QUICKSTART.md)*

</div>

 
