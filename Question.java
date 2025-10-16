public class Question {
    private String question;
    private String[] options;
    private String correctAnswer;

    public Question(String question, String[] options, String correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer.toUpperCase(); // store in uppercase
    }

    public void displayQuestion() {
        System.out.println("Q: " + question);
        char optionLabel = 'A';
        for (String option : options) {
            System.out.println(optionLabel + ". " + option);
            optionLabel++;
        }
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }
}


