package components.flashcardset;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.Test;

/**
 * Tests for the secondary methods implemented in {@code FlashcardSetSecondary}.
 */
public class FlashcardSetTest {

    /**
     * Creates a set with three sample flashcards.
     *
     * @return populated set
     */
    private FlashcardSet createTypical() {
        FlashcardSet s = new FlashcardSet1L();
        s.addCard("Q1", "A1");
        s.addCard("Q2", "A2");
        s.addCard("Q3", "A3");
        return s;
    }

    @Test
    public void testNextRandomIsMember() {
        FlashcardSet s = this.createTypical();
        String q = s.nextRandom();
        assertTrue(s.hasQuestion(q));
    }

    @Test
    public void testShufflePreservesContent() {
        FlashcardSet s = this.createTypical();

        // Capture content before shuffle
        Set<String> beforeQuestions = new HashSet<>();
        List<String> beforeQuiz = s.quiz();
        beforeQuestions.addAll(beforeQuiz);

        s.shuffle();

        // Capture content after shuffle
        Set<String> afterQuestions = new HashSet<>();
        List<String> afterQuiz = s.quiz();
        afterQuestions.addAll(afterQuiz);

        assertEquals(beforeQuestions, afterQuestions);
        assertEquals(beforeQuestions.size(), afterQuestions.size());
    }

    @Test
    public void testQuizReturnsAllQuestionsExactlyOnce() {
        FlashcardSet s = this.createTypical();

        List<String> quizOrder = s.quiz();
        assertEquals(s.size(), quizOrder.size());

        Set<String> uniqueQuestions = new HashSet<>(quizOrder);
        assertEquals(s.size(), uniqueQuestions.size());

        for (String q : quizOrder) {
            assertTrue(s.hasQuestion(q));
        }
    }

    @Test
    public void testToStringContainsQuestionsAndAnswers() {
        FlashcardSet s = this.createTypical();
        String text = s.toString();

        assertTrue(text.contains("Q1"));
        assertTrue(text.contains("A1"));
        assertTrue(text.contains("Q2"));
        assertTrue(text.contains("A2"));
        assertTrue(text.contains("Q3"));
        assertTrue(text.contains("A3"));
    }

    @Test
    public void testEqualsSameContent() {
        FlashcardSet s1 = this.createTypical();
        FlashcardSet s2 = new FlashcardSet1L();
        s2.addCard("Q1", "A1");
        s2.addCard("Q2", "A2");
        s2.addCard("Q3", "A3");

        assertTrue(s1.equals(s2));
        assertTrue(s2.equals(s1));
    }

    @Test
    public void testHashCodeConsistentWithEquals() {
        FlashcardSet s1 = this.createTypical();
        FlashcardSet s2 = new FlashcardSet1L();
        s2.addCard("Q1", "A1");
        s2.addCard("Q2", "A2");
        s2.addCard("Q3", "A3");

        assertTrue(s1.equals(s2));
        assertEquals(s1.hashCode(), s2.hashCode());
    }
}
