/**
 * Test class to demonstrate the Online Quiz App functionality
 * This class shows how the quiz works without requiring user input
 */
public class TestQuiz {
    public static void main(String[] args) {
        System.out.println("🧪 TESTING ONLINE QUIZ APP");
        System.out.println("=".repeat(50));
        
        // Test Question class
        System.out.println("\n1. Testing Question class...");
        Question testQuestion = new Question(
            "What is 2 + 2?",
            new String[]{"3", "4", "5", "6"},
            2
        );
        
        testQuestion.displayQuestion(1);
        System.out.println("Correct answer index: " + testQuestion.getCorrectAnswer());
        System.out.println("Is answer 2 correct? " + testQuestion.isCorrectAnswer(2));
        System.out.println("Is answer 1 correct? " + testQuestion.isCorrectAnswer(1));
        
        // Test OnlineQuizApp initialization
        System.out.println("\n2. Testing OnlineQuizApp initialization...");
        OnlineQuizApp quizApp = new OnlineQuizApp();
        System.out.println("✅ Quiz app initialized successfully!");
        System.out.println("✅ Questions loaded: " + quizApp.getQuestions().size());
        
        // Display sample questions
        System.out.println("\n3. Sample questions from the quiz:");
        for (int i = 0; i < Math.min(3, quizApp.getQuestions().size()); i++) {
            Question q = quizApp.getQuestions().get(i);
            System.out.println("\nQuestion " + (i + 1) + ": " + q.getQuestionText());
            String[] options = q.getOptions();
            for (int j = 0; j < options.length; j++) {
                System.out.println("  " + (j + 1) + ". " + options[j]);
            }
            System.out.println("  Correct answer: " + q.getCorrectAnswer());
        }
        
        System.out.println("\n✅ All tests completed successfully!");
        System.out.println("\nTo run the interactive quiz, use: java OnlineQuizApp");
    }
}
