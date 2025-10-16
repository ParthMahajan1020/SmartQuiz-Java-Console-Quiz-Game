public class Main {
    public static void main(String[] args) {
        User user = new User();
        user.enterName();

        Quiz quiz = new Quiz(user);
        quiz.startQuiz();
    }
}
