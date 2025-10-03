/**
 * Question class to represent a quiz question with options and correct answer
 */
public class Question {
    private String questionText;
    private String[] options;
    private int correctAnswer;
    
    public Question(String questionText, String[] options, int correctAnswer) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
    
    // Getter methods
    public String getQuestionText() {
        return questionText;
    }
    
    public String[] getOptions() {
        return options;
    }
    
    public int getCorrectAnswer() {
        return correctAnswer;
    }
    
    // Method to display question with options
    public void displayQuestion(int questionNumber) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("Question " + questionNumber + ": " + questionText);
        System.out.println("=".repeat(60));
        
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
    }
    
    // Method to check if the answer is correct
    public boolean isCorrectAnswer(int userAnswer) {
        return userAnswer == correctAnswer;
    }
}
