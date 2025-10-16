import java.util.ArrayList;

public class Quiz {
    private ArrayList<Question> questions;
    private User user;

    public Quiz(User user) {
        this.user = user;
        questions = new ArrayList<>();
        loadQuestions();
    }

    // Add questions here
    private void loadQuestions() {
        questions.add(new Question("Which planet is known as the Red Planet?", new String[]{"Mercury", "Venus", "Earth", "Mars"}, "D"));
        questions.add(new Question("Which gas do plants absorb during photosynthesis?", new String[]{"Oxygen", "Carbon Dioxide", "Nitrogen", "Hydrogen"}, "B"));
        questions.add(new Question("What is the capital of Japan?", new String[]{"Seoul", "Beijing", "Tokyo", "Bangkok"}, "C"));
        questions.add(new Question("Who wrote the national anthem of India?", new String[]{"Rabindranath Tagore", "Bankim Chandra Chatterjee", "Mahatma Gandhi", "Sarojini Naidu"}, "A"));
        questions.add(new Question("Which is the largest ocean on Earth?", new String[]{"Atlantic", "Indian", "Arctic", "Pacific"}, "D"));
        questions.add(new Question("What is H2O commonly known as?", new String[]{"Hydrogen", "Oxygen", "Water", "Salt"}, "C"));
        questions.add(new Question("Who discovered gravity?", new String[]{"Galileo Galilei", "Isaac Newton", "Albert Einstein", "Charles Darwin"}, "B"));
        questions.add(new Question("Which organ purifies blood in the human body?", new String[]{"Heart", "Liver", "Kidney", "Lungs"}, "C"));
        questions.add(new Question("Which is the smallest prime number?", new String[]{"0", "1", "2", "3"}, "C"));
        questions.add(new Question("Which continent is known as the 'Dark Continent'?", new String[]{"Asia", "Africa", "Europe", "Australia"}, "B"));
        questions.add(new Question("Which is the hardest natural substance on Earth?", new String[]{"Gold", "Iron", "Diamond", "Platinum"}, "C"));
        questions.add(new Question("What is the national fruit of India?", new String[]{"Banana", "Apple", "Mango", "Orange"}, "C"));
        questions.add(new Question("Which part of the computer is considered its brain?", new String[]{"RAM", "CPU", "GPU", "Motherboard"}, "B"));
        questions.add(new Question("Which metal is liquid at room temperature?", new String[]{"Mercury", "Iron", "Aluminum", "Copper"}, "A"));
        questions.add(new Question("Which planet is closest to the Sun?", new String[]{"Venus", "Mercury", "Earth", "Mars"}, "B"));
        questions.add(new Question("Who invented the light bulb?", new String[]{"Thomas Edison", "Alexander Bell", "Nikola Tesla", "James Watt"}, "A"));
        questions.add(new Question("Which festival is known as the 'Festival of Lights'?", new String[]{"Holi", "Eid", "Diwali", "Christmas"}, "C"));
        questions.add(new Question("Which language has the most native speakers in the world?", new String[]{"English", "Spanish", "Hindi", "Mandarin Chinese"}, "D"));
        questions.add(new Question("Which vitamin is produced when human skin is exposed to sunlight?", new String[]{"Vitamin A", "Vitamin B", "Vitamin C", "Vitamin D"}, "D"));
        questions.add(new Question("Which is the largest desert in the world?", new String[]{"Sahara", "Gobi", "Antarctica", "Thar"}, "C"));
        questions.add(new Question("Who painted the Mona Lisa?", new String[]{"Vincent Van Gogh", "Leonardo da Vinci", "Pablo Picasso", "Michelangelo"}, "B"));
        questions.add(new Question("What is the chemical symbol of gold?", new String[]{"Ag", "G", "Au", "Go"}, "C"));
        questions.add(new Question("Which planet has the most moons?", new String[]{"Earth", "Jupiter", "Saturn", "Mars"}, "C"));
        questions.add(new Question("Who is known as the Father of Computers?", new String[]{"Charles Babbage", "Alan Turing", "Bill Gates", "Steve Jobs"}, "A"));
        questions.add(new Question("Which Indian city is known as the Silicon Valley of India?", new String[]{"Hyderabad", "Mumbai", "Bengaluru", "Pune"}, "C"));
    }


    // Run the quiz
    public void startQuiz() {
        for (Question q : questions) {
            q.displayQuestion();
            String userChoice = user.getUserChoice();

            if (userChoice.equalsIgnoreCase(q.getCorrectAnswer())) {
                System.out.println("✅ Correct!\n");
                user.increaseScore();
            } else {
                System.out.println("❌ Wrong! The correct answer was: " + q.getCorrectAnswer() + "\n");
            }

            System.out.println("---------------------------------------------");
        }

        user.showFinalScore(questions.size());
    }
}
