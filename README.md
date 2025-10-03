# Online Quiz App - Java Console Application

## 📋 Project Overview

This is a console-based quiz application built in Java as part of Task 8 for the Java Developer Internship at Elevate & Labs. The application provides an interactive quiz experience with multiple-choice questions across various topics.

## 🎯 Features

- **Multiple Choice Questions**: 12 carefully crafted questions covering:
  - Java Programming
  - General Knowledge
  - Science
  - History
- **Interactive Console Interface**: User-friendly command-line interface
- **Scoring System**: Real-time scoring with immediate feedback
- **Question Shuffling**: Random question order for variety
- **Performance Analysis**: Detailed results with performance messages
- **Play Again Option**: Option to restart the quiz
- **Input Validation**: Robust error handling for user inputs

## 🏗️ Project Structure

```
Task 8/
├── OnlineQuizApp.java    # Main application class
├── Question.java         # Question model class
└── README.md            # Project documentation
```

## 🚀 How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Command line terminal

### Compilation and Execution

1. **Compile the Java files:**
   ```bash
   javac *.java
   ```

2. **Run the application:**
   ```bash
   java OnlineQuizApp
   ```

## 🎮 How to Play

1. **Start the Application**: Run the compiled Java program
2. **Enter Your Name**: Provide your name when prompted
3. **Read Instructions**: Review the quiz instructions
4. **Answer Questions**: Choose from 4 options (1-4) for each question
5. **Get Feedback**: Receive immediate feedback after each answer
6. **View Results**: See your final score and performance analysis
7. **Play Again**: Option to restart with new questions

## 📊 Sample Questions

The quiz includes questions like:
- Java programming concepts (variables, classes, data types)
- General knowledge (capitals, planets, famous people)
- Science facts (chemical symbols, physics, biology)
- Historical events and figures

## 🔧 Technical Implementation

### Key Java Concepts Used

1. **Object-Oriented Programming**:
   - Classes and objects
   - Encapsulation with private fields and public methods
   - Constructor overloading

2. **Collections Framework**:
   - `ArrayList` for storing questions
   - `Collections.shuffle()` for randomizing questions

3. **Control Flow**:
   - `for` loops for iteration
   - `while` loops for input validation
   - `if-else` statements for decision making
   - `switch-case` equivalent logic

4. **Exception Handling**:
   - `InputMismatchException` for invalid input
   - `InterruptedException` for thread sleep

5. **String Manipulation**:
   - String methods for formatting and validation
   - StringBuilder equivalent operations

### Design Patterns

- **Model-View Pattern**: Separate Question model from main application logic
- **Template Method**: Structured quiz flow with customizable question handling

## 📈 Scoring System

- **Perfect Score (10/10)**: "PERFECT SCORE! You're a quiz master!"
- **Excellent (8-9/10)**: "OUTSTANDING! Excellent performance!"
- **Good (6-7/10)**: "GOOD JOB! Well done!"
- **Fair (4-5/10)**: "FAIR! Keep practicing!"
- **Needs Improvement (0-3/10)**: "KEEP TRYING! Don't give up!"

## 🎨 User Experience Features

- **Visual Elements**: Emojis and formatting for better readability
- **Progress Indication**: Clear question numbering and progress
- **Immediate Feedback**: Real-time correct/incorrect responses
- **Error Handling**: Graceful handling of invalid inputs
- **Pause Between Questions**: 1-second pause for better UX
- **Detailed Results**: Comprehensive performance analysis

## 🔍 Code Quality

- **Clean Code**: Well-structured, readable code
- **Comments**: Comprehensive documentation
- **Error Handling**: Robust input validation
- **Modularity**: Separate concerns with different classes
- **Extensibility**: Easy to add new questions or features

## 🚀 Future Enhancements

Potential improvements for the application:
- Timer for each question
- Difficulty levels (Easy, Medium, Hard)
- Category selection
- High score tracking
- Question database from external file
- GUI implementation
- Multiplayer support

## 📝 Learning Outcomes

This project demonstrates understanding of:
- Java fundamentals and OOP concepts
- Collections framework usage
- Control flow and logic implementation
- User input handling and validation
- Console application development
- Code organization and structure

## 👨‍💻 Developer

**Mann Maheshwari**  
Java Developer Intern - Elevate & Labs

---

*This project was created as part of Task 8 for the Java Developer Internship program.*
