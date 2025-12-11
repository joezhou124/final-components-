package components.flashcardset;

import java.util.Iterator;

import components.standard.Standard;

/**
 * Kernel interface for a set of flashcards.
 *
 * @mathsubtype <pre>
 * FlashcardSet is finite set of (question, answer) pairs
 * where each question is unique
 * </pre>
 */
public interface FlashcardSetKernel extends Standard<FlashcardSet> {

    /**
     * Adds a new flashcard with the given question and answer.
     *
     * @param question
     *            the question text
     * @param answer
     *            the answer text
     * @updates this
     * @requires question is not null, answer is not null, and this does not
     *           already contain {@code question}
     * @ensures <pre>
     * this = #this union {(question, answer)}
     * </pre>
     */
    void addCard(String question, String answer);

    /**
     * Removes the flashcard whose question matches the given question.
     *
     * @param question
     *            the question of the flashcard to remove
     * @updates this
     * @requires this contains a flashcard with {@code question}
     * @ensures <pre>
     * there exists some {@code answer} such that
     * (question, answer) is in #this
     * and
     * this = #this \ {(question, answer)}
     * </pre>
     */
    void removeCard(String question);

    /**
     * Gets the answer associated with the given question.
     *
     * @param question
     *            the question whose answer is desired
     * @return the answer text
     * @requires this contains a flashcard with {@code question}
     * @ensures <pre>
     * (question, getAnswer) is in #this
     * and this = #this
     * </pre>
     */
    String getAnswer(String question);

    /**
     * Gets the number of flashcards in this set.
     *
     * @return the size of this set
     * @ensures <pre>
     * size = |this|
     * and this = #this
     * </pre>
     */
    int size();

    /**
     * Reports whether this set contains a flashcard with the given question.
     *
     * @param question
     *            the question to check
     * @return true if this contains a flashcard with {@code question}
     * @ensures <pre>
     * hasQuestion =
     *   (there exists some answer such that (question, answer) is in this)
     * and this = #this
     * </pre>
     */
    boolean hasQuestion(String question);

    /**
     * Returns an iterator over all questions in this set.
     *
     * @return iterator of questions
     * @ensures <pre>
     * the iterator visits each question that appears in this exactly once,
     * in some implementation-dependent order, and this = #this
     * </pre>
     */
    Iterator<String> questionIterator();
}
