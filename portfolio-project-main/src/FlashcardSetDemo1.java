import components.flashcardset.FlashcardSet;
import components.flashcardset.FlashcardSet1L;

/**
 * Simple demo program that constructs a {@code FlashcardSet}, adds some
 * flashcards, and demonstrates several operations.
 */
public final class FlashcardSetDemo1 {

    /**
     * Private constructor to prevent instantiation.
     */
    private FlashcardSetDemo1() {
        // no code needed
    }

    /**
     * Main method demonstrating basic use of {@code FlashcardSet}.
     *
     * @param args
     *            command-line arguments (not used)
     */
    public static void main(String[] args) {
        FlashcardSet cards = new FlashcardSet1L();

        cards.addCard("Capital of France?", "Paris");
        cards.addCard("2 + 2?", "4");
        cards.addCard("Color of the sky?", "Blue");

        System.out.println("All cards: " + cards);
        System.out.println("Size: " + cards.size());

        String randomQuestion = cards.nextRandom();
        System.out.println("Random question: " + randomQuestion);
        System.out.println("Answer: " + cards.getAnswer(randomQuestion));

        System.out.println("Quiz order: " + cards.quiz());
    }
}
