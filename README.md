# Java Console Quiz Project

## Overview
SmartQuiz is a Java-based console quiz application built using Object-Oriented Programming (OOP) concepts.
It allows users to answer multiple-choice questions, get instant feedback, and view their final score at the end of the game.
This project demonstrates Java classes, objects, encapsulation, arrays, and user input handling — making it ideal for beginners learning core Java development.

---

## Features
- Create and manage multiple-choice questions.
- Run a quiz with interactive input from the user.
- Display questions and options dynamically.
- Accept user answers (case-insensitive).
- Show feedback for each answer (Correct / Wrong).
- Display the final score at the end.

---

---

## Classes

### Question.java
- **Fields**: `questionText`, `options[]`, `correctAnswer`
- **Methods**:
  - `display()` → Prints the question and all options
  - `checkAnswer(String userAnswer)` → Returns true if the user input matches the correct answer

### Quiz.java
- **Fields**: `quizTitle`, `ArrayList<Question> questions`, `totalScore`
- **Methods**:
  - `addQuestion(Question question)` → Adds a question to the quiz
  - `startQuiz()` → Runs the quiz, takes input, updates score
  - `showScore()` → Returns the final score

### Main.java
- Creates sample questions and adds them to a quiz
- Starts the quiz and shows final score

---

## How to Run

1. Make sure you have **Java JDK installed** on your system.
2. Compile all Java files:
```bash
javac Main.java Question.java Quiz.java
```

## Future Improvements
- Add a User class to store player name and score history.
- Allow multiple quizzes with categories and difficulty levels.
- Add a timer for each question.
- Save high scores to a file.
- Add GUI interface using Java Swing or JavaFX.
