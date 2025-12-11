package components.flashcardset;

import java.util.List;

/**
 * Enhanced interface for a set of flashcards that can be studied.
 *
 * Extends the kernel operations with secondary "convenience" methods that can
 * be implemented using only the kernel and Standard methods.
 */
public interface FlashcardSet extends FlashcardSetKernel {

    /**
     * Returns a random question from this set without removing it.
     *
     * @return a random question in this set
     * @requires this.size() > 0
     * @ensures <pre>
     * nextRandom is a question that appears in this
     * and this = #this
     * </pre>
     */
    String nextRandom();

    /**
     * Randomly shuffles the internal ordering used to iterate over this set.
     *
     * @updates this
     * @requires true
     * @ensures <pre>
     * the multiset of (question, answer) pairs in this is equal to the one
     * in #this, but the internal ordering used by iteration may differ
     * </pre>
     */
    void shuffle();

    /**
     * Produces an ordered "quiz" view of this set.
     *
     * @return list of questions in quiz order
     * @requires true
     * @ensures <pre>
     * quiz.size() = this.size()
     * and every element of quiz is a question that appears in this
     * and every question in this appears exactly once in quiz
     * and this = #this
     * </pre>
     */
    List<String> quiz();
}
