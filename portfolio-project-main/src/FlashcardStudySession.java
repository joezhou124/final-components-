import java.util.List;
import java.util.Scanner;

import components.flashcardset.FlashcardSet;
import components.flashcardset.FlashcardSet1L;

/**
 * Example of using {@code FlashcardSet} as a field in another class to model a
 * simple study session.
 */
public class FlashcardStudySession {

    /**
     * Underlying flashcard set used in this study session.
     */
    private final FlashcardSet cards;

    /**
     * Constructs a new study session with an empty flashcard set.
     *
     * @ensures <pre>
     * this.cards = {}
     * </pre>
     */
    public FlashcardStudySession() {
        this.cards = new FlashcardSet1L();
    }

    /**
     * Adds a flashcard to this session.
     *
     * @param question
     *            the question text
     * @param answer
     *            the answer text
     * @updates this.cards
     * @requires question and answer are not null and question not in this.cards
     * @ensures <pre>
     * this.cards = #this.cards union {(question, answer)}
     * </pre>
     */
    public void addCard(String question, String answer) {
        this.cards.addCard(question, answer);
    }

    /**
     * Runs an interactive quiz over all cards in random order.
     *
     * @param in
     *            scanner for user input
     */
    public void runQuiz(Scanner in) {
        List<String> quizOrder = this.cards.quiz();
        int correct = 0;

        for (String q : quizOrder) {
            System.out.println("Question: " + q);
            System.out.print("Your answer: ");
            String userAnswer = in.nextLine().trim();
            String actualAnswer = this.cards.getAnswer(q);
            if (userAnswer.equalsIgnoreCase(actualAnswer)) {
                System.out.println("Correct!");
                correct++;
            } else {
                System.out
                        .println("Incorrect. Correct answer: " + actualAnswer);
            }
            System.out.println();
        }

        System.out.println("You answered " + correct + " out of "
                + this.cards.size() + " correctly.");
    }

    /**
     * Simple driver for the study session.
     *
     * @param args
     *            command-line arguments (not used)
     */
    public static void main(String[] args) {
        FlashcardStudySession session = new FlashcardStudySession();
        session.addCard("Largest planet in the Solar System?", "Jupiter");
        session.addCard("Java keyword to inherit a class?", "extends");
        session.addCard("Binary of decimal 2?", "10");

        try (Scanner in = new Scanner(System.in)) {
            session.runQuiz(in);
        }
    }
}
