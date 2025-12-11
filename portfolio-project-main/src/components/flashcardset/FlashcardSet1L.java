package components.flashcardset;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Concrete implementation of {@code FlashcardSet} using a {@code List}
 * representation.
 *
 * <p>
 * <b>Representation:</b> <pre>
 * private List<Flashcard> cards
 * </pre>
 *
 * <b>Convention:</b>
 * <ul>
 * <li>{@code cards} is not null</li>
 * <li>for all valid indices i, j with i != j, {@code cards.get(i).question} is
 * not null, {@code cards.get(i).answer} is not null, and
 * {@code !cards.get(i).question.equals(cards.get(j).question)}</li>
 * </ul>
 *
 * <b>Correspondence:</b> <pre>
 * this represents the set of pairs
 *   {(c.question, c.answer) | c in cards}
 * </pre>
 */
public class FlashcardSet1L extends FlashcardSetSecondary {

    /**
     * Simple record-like class to hold question/answer pairs.
     */
    private static final class Flashcard {
        private final String question;
        private final String answer;

        private Flashcard(String question, String answer) {
            this.question = question;
            this.answer = answer;
        }
    }

    /**
     * The list representing this flashcard set.
     */
    private List<Flashcard> cards;

    /**
     * Default constructor.
     *
     * @ensures <pre>
     * this = {}
     * </pre>
     */
    public FlashcardSet1L() {
        this.cards = new ArrayList<>();
    }

    @Override
    public final void addCard(String question, String answer) {
        assert question != null : "Violation of: question is not null";
        assert answer != null : "Violation of: answer is not null";
        assert !this
                .hasQuestion(question) : "Violation of: question not in this";

        this.cards.add(new Flashcard(question, answer));
    }

    @Override
    public final void removeCard(String question) {
        assert question != null : "Violation of: question is not null";
        assert this.hasQuestion(question) : "Violation of: this has question";

        int indexToRemove = -1;
        for (int i = 0; i < this.cards.size(); i++) {
            Flashcard c = this.cards.get(i);
            if (c.question.equals(question)) {
                indexToRemove = i;
                break;
            }
        }
        assert indexToRemove >= 0 : "Violation of: question found";

        this.cards.remove(indexToRemove);
    }

    @Override
    public final String getAnswer(String question) {
        assert question != null : "Violation of: question is not null";
        assert this.hasQuestion(question) : "Violation of: this has question";

        for (Flashcard c : this.cards) {
            if (c.question.equals(question)) {
                return c.answer;
            }
        }

        // Should never reach here because of the precondition.
        throw new AssertionError("getAnswer: question not found");
    }

    @Override
    public final int size() {
        return this.cards.size();
    }

    @Override
    public final boolean hasQuestion(String question) {
        if (question == null) {
            return false;
        }
        for (Flashcard c : this.cards) {
            if (c.question.equals(question)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final Iterator<String> questionIterator() {
        // Use an anonymous inner class over the underlying list iterator
        final Iterator<Flashcard> repIterator = this.cards.iterator();
        return new Iterator<String>() {

            @Override
            public boolean hasNext() {
                return repIterator.hasNext();
            }

            @Override
            public String next() {
                Flashcard c = repIterator.next();
                return c.question;
            }

            @Override
            public void remove() {
                throw new UnsupportedOperationException("remove");
            }
        };
    }

    // -------- Standard<FlashcardSet> methods --------

    @Override
    public final FlashcardSet newInstance() {
        return new FlashcardSet1L();
    }

    @Override
    public final void clear() {
        this.cards.clear();
    }

    @Override
    public final void transferFrom(FlashcardSet source) {
        assert source != null : "Violation of: source is not null";
        assert source != this : "Violation of: source is not this";
        assert source instanceof FlashcardSet1L : ""
                + "Violation of: source is of dynamic type FlashcardSet1L";

        FlashcardSet1L localSource = (FlashcardSet1L) source;
        this.cards = localSource.cards;
        localSource.cards = new ArrayList<>();
    }
}
