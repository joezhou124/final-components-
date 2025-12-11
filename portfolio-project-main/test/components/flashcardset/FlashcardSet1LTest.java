package components.flashcardset;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Iterator;

import org.junit.Test;

/**
 * Tests for the kernel and Standard methods of {@code FlashcardSet1L}.
 */
public class FlashcardSet1LTest {

    /**
     * Creates an empty {@code FlashcardSet}.
     *
     * @return new empty set
     */
    private FlashcardSet createEmpty() {
        return new FlashcardSet1L();
    }

    /**
     * Creates a set with three sample flashcards.
     *
     * @return populated set
     */
    private FlashcardSet createTypical() {
        FlashcardSet s = this.createEmpty();
        s.addCard("A", "1");
        s.addCard("B", "2");
        s.addCard("C", "3");
        return s;
    }

    @Test
    public void testConstructorInitialSizeZero() {
        FlashcardSet s = this.createEmpty();
        assertEquals(0, s.size());
    }

    @Test
    public void testAddCardSizeAndHasQuestion() {
        FlashcardSet s = this.createEmpty();
        s.addCard("Q1", "A1");
        assertEquals(1, s.size());
        assertTrue(s.hasQuestion("Q1"));
        assertFalse(s.hasQuestion("Q2"));
    }

    @Test
    public void testGetAnswerAfterAdd() {
        FlashcardSet s = this.createEmpty();
        s.addCard("Capital of France?", "Paris");
        assertEquals("Paris", s.getAnswer("Capital of France?"));
    }

    @Test
    public void testRemoveCardDecreasesSize() {
        FlashcardSet s = this.createTypical();
        s.removeCard("B");
        assertEquals(2, s.size());
        assertFalse(s.hasQuestion("B"));
        assertTrue(s.hasQuestion("A"));
        assertTrue(s.hasQuestion("C"));
    }

    @Test
    public void testQuestionIteratorVisitsAllQuestions() {
        FlashcardSet s = this.createTypical();
        Iterator<String> it = s.questionIterator();
        int count = 0;
        while (it.hasNext()) {
            String q = it.next();
            assertTrue(s.hasQuestion(q));
            count++;
        }
        assertEquals(s.size(), count);
    }

    @Test
    public void testClearEmptiesSet() {
        FlashcardSet s = this.createTypical();
        s.clear();
        assertEquals(0, s.size());
        assertFalse(s.hasQuestion("A"));
    }

    @Test
    public void testNewInstanceIsEmptyAndIndependent() {
        FlashcardSet s = this.createTypical();
        FlashcardSet t = s.newInstance();

        assertEquals(0, t.size());
        t.addCard("X", "Y");
        assertEquals(1, t.size());
        assertEquals(3, s.size());
    }

    @Test
    public void testTransferFromMovesAllCards() {
        FlashcardSet source = this.createTypical();
        FlashcardSet target = this.createEmpty();

        target.transferFrom(source);

        assertEquals(3, target.size());
        assertEquals(0, source.size());
        assertTrue(target.hasQuestion("A"));
        assertTrue(target.hasQuestion("B"));
        assertTrue(target.hasQuestion("C"));
    }
}
