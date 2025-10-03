import java.util.*;

/**
 * Online Quiz Application - Console-based quiz system
 * Features: Multiple choice questions, scoring, result display
 */
public class OnlineQuizApp {
    private List<Question> questions;
    private int score;
    private String playerName;
    private Scanner scanner;
    
    // Package-private access for testing
    List<Question> getQuestions() {
        return questions;
    }
    
    public OnlineQuizApp() {
        this.questions = new ArrayList<>();
        this.score = 0;
        this.scanner = new Scanner(System.in);
        initializeQuestions();
    }
    
    /**
     * Initialize quiz questions with various topics
     */
    private void initializeQuestions() {
        // Java Programming Questions
        questions.add(new Question(
            "What is the correct way to declare a variable in Java?",
            new String[]{"int x = 5;", "int x = 5", "variable x = 5;", "x = 5;"},
            1
        ));
        
        questions.add(new Question(
            "Which keyword is used to create a class in Java?",
            new String[]{"class", "Class", "new", "create"},
            1
        ));
        
        questions.add(new Question(
            "What is the size of int in Java?",
            new String[]{"16 bits", "32 bits", "64 bits", "8 bits"},
            2
        ));
        
        // General Knowledge Questions
        questions.add(new Question(
            "What is the capital of France?",
            new String[]{"London", "Berlin", "Paris", "Madrid"},
            3
        ));
        
        questions.add(new Question(
            "Which planet is known as the Red Planet?",
            new String[]{"Venus", "Mars", "Jupiter", "Saturn"},
            2
        ));
        
        questions.add(new Question(
            "Who painted the Mona Lisa?",
            new String[]{"Vincent van Gogh", "Pablo Picasso", "Leonardo da Vinci", "Michelangelo"},
            3
        ));
        
        // Science Questions
        questions.add(new Question(
            "What is the chemical symbol for water?",
            new String[]{"H2O", "CO2", "NaCl", "O2"},
            1
        ));
        
        questions.add(new Question(
            "What is the speed of light in vacuum?",
            new String[]{"300,000 km/s", "150,000 km/s", "450,000 km/s", "600,000 km/s"},
            1
        ));
        
        questions.add(new Question(
            "Which gas makes up most of Earth's atmosphere?",
            new String[]{"Oxygen", "Carbon Dioxide", "Nitrogen", "Hydrogen"},
            3
        ));
        
        // History Questions
        questions.add(new Question(
            "In which year did World War II end?",
            new String[]{"1944", "1945", "1946", "1947"},
            2
        ));
        
        questions.add(new Question(
            "Who was the first person to walk on the moon?",
            new String[]{"Buzz Aldrin", "Neil Armstrong", "John Glenn", "Yuri Gagarin"},
            2
        ));
        
        questions.add(new Question(
            "Which country hosted the 2020 Summer Olympics?",
            new String[]{"China", "Japan", "Brazil", "United Kingdom"},
            2
        ));
    }
    
    /**
     * Start the quiz application
     */
    public void startQuiz() {
        displayWelcomeMessage();
        getPlayerName();
        displayInstructions();
        
        // Shuffle questions for variety
        Collections.shuffle(questions);
        
        // Take only first 10 questions for the quiz
        List<Question> quizQuestions = questions.subList(0, Math.min(10, questions.size()));
        
        for (int i = 0; i < quizQuestions.size(); i++) {
            Question currentQuestion = quizQuestions.get(i);
            currentQuestion.displayQuestion(i + 1);
            
            int userAnswer = getUserAnswer();
            
            if (currentQuestion.isCorrectAnswer(userAnswer)) {
                System.out.println("✅ Correct! Well done!");
                score++;
            } else {
                System.out.println("❌ Incorrect! The correct answer was: " + 
                    currentQuestion.getOptions()[currentQuestion.getCorrectAnswer() - 1]);
            }
            
            // Add a small pause between questions
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        
        displayResults();
        askToPlayAgain();
    }
    
    /**
     * Display welcome message
     */
    private void displayWelcomeMessage() {
        System.out.println("🎯".repeat(20));
        System.out.println("    WELCOME TO ONLINE QUIZ APP    ");
        System.out.println("🎯".repeat(20));
        System.out.println("Test your knowledge across various topics!");
        System.out.println("Topics: Java Programming, General Knowledge, Science, History");
    }
    
    /**
     * Get player's name
     */
    private void getPlayerName() {
        System.out.print("\nEnter your name: ");
        try {
            playerName = scanner.nextLine().trim();
        } catch (Exception e) {
            playerName = "Anonymous Player";
        }
        if (playerName.isEmpty()) {
            playerName = "Anonymous Player";
        }
        System.out.println("Hello, " + playerName + "! Let's begin the quiz! 🚀");
    }
    
    /**
     * Display quiz instructions
     */
    private void displayInstructions() {
        System.out.println("\n📋 QUIZ INSTRUCTIONS:");
        System.out.println("• You will be asked 10 multiple-choice questions");
        System.out.println("• Each question has 4 options (1, 2, 3, 4)");
        System.out.println("• Enter the number of your chosen answer");
        System.out.println("• You'll get immediate feedback after each question");
        System.out.println("• Your final score will be displayed at the end");
        System.out.println("\nPress Enter to start the quiz...");
        try {
            scanner.nextLine();
        } catch (Exception e) {
            // Continue if input fails
        }
    }
    
    /**
     * Get user's answer for current question
     */
    private int getUserAnswer() {
        int answer = 0;
        boolean validInput = false;
        
        while (!validInput) {
            System.out.print("\nEnter your answer (1-4): ");
            try {
                answer = scanner.nextInt();
                if (answer >= 1 && answer <= 4) {
                    validInput = true;
                } else {
                    System.out.println("❌ Please enter a number between 1 and 4!");
                }
            } catch (InputMismatchException e) {
                System.out.println("❌ Please enter a valid number!");
                scanner.nextLine(); // Clear the invalid input
            }
        }
        scanner.nextLine(); // Clear the newline character
        return answer;
    }
    
    /**
     * Display final results
     */
    private void displayResults() {
        System.out.println("\n" + "🏆".repeat(20));
        System.out.println("           QUIZ RESULTS           ");
        System.out.println("🏆".repeat(20));
        
        System.out.println("Player: " + playerName);
        System.out.println("Score: " + score + "/10");
        System.out.println("Percentage: " + (score * 10) + "%");
        
        // Display performance message
        String performanceMessage = getPerformanceMessage(score);
        System.out.println("\n" + performanceMessage);
        
        // Display detailed breakdown
        System.out.println("\n📊 PERFORMANCE BREAKDOWN:");
        if (score >= 8) {
            System.out.println("🌟 Excellent! You have outstanding knowledge!");
        } else if (score >= 6) {
            System.out.println("👍 Good job! You have solid knowledge!");
        } else if (score >= 4) {
            System.out.println("📚 Not bad! Keep learning and practicing!");
        } else {
            System.out.println("💪 Don't give up! Review the topics and try again!");
        }
    }
    
    /**
     * Get performance message based on score
     */
    private String getPerformanceMessage(int score) {
        if (score == 10) {
            return "🎉 PERFECT SCORE! You're a quiz master! 🎉";
        } else if (score >= 8) {
            return "🌟 OUTSTANDING! Excellent performance! 🌟";
        } else if (score >= 6) {
            return "👍 GOOD JOB! Well done! 👍";
        } else if (score >= 4) {
            return "📚 FAIR! Keep practicing! 📚";
        } else {
            return "💪 KEEP TRYING! Don't give up! 💪";
        }
    }
    
    /**
     * Ask if player wants to play again
     */
    private void askToPlayAgain() {
        System.out.print("\nWould you like to play again? (y/n): ");
        try {
            String playAgain = scanner.nextLine().toLowerCase().trim();
            
            if (playAgain.equals("y") || playAgain.equals("yes")) {
                System.out.println("\n🔄 Starting a new quiz...");
                score = 0; // Reset score
                startQuiz();
            } else {
                System.out.println("\n👋 Thank you for playing, " + playerName + "! Goodbye! 👋");
            }
        } catch (Exception e) {
            System.out.println("\n👋 Thank you for playing, " + playerName + "! Goodbye! 👋");
        }
    }
    
    /**
     * Main method to run the application
     */
    public static void main(String[] args) {
        OnlineQuizApp quizApp = new OnlineQuizApp();
        quizApp.startQuiz();
    }
}
