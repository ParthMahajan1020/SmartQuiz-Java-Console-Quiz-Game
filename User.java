import java.util.Scanner;

public class User {
    private String name;
    private int score;

    public User() {
        this.score = 0; // start score at 0
    }

    // Get user's name
    public void enterName() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        this.name = sc.nextLine().trim();
        System.out.println("Welcome, " + name + "! Let's start the quiz.\n");
    }

    // Increase score when answer is correct
    public void increaseScore() {
        score++;
    }

    // Get current score
    public int getScore() {
        return score;
    }

    // Get user name
    public String getName() {
        return name;
    }

    // Ask for user's choice
    public String getUserChoice() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your choice (A, B, C, D): ");
        return sc.nextLine().trim().toUpperCase(); // ensures consistent case
    }

    // Display final result
    public void showFinalScore(int totalQuestions) {
        System.out.println("\n-----------------------------------------");
        System.out.println("Quiz Finished!");
        System.out.println("Player: " + name);
        System.out.println("Your Score: " + score + " / " + totalQuestions);
        System.out.println("-----------------------------------------");
    }
}

