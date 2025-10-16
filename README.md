# Java Console Quiz Project

## Overview
This is a simple **console-based Quiz application** developed in Java.  
It demonstrates basic **Object-Oriented Programming (OOPs)** concepts such as **classes, objects, encapsulation, and ArrayLists**.

The quiz allows users to answer multiple-choice questions, calculates their score, and displays the result.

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
