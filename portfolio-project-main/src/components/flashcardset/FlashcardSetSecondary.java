package components.flashcardset;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/**
 * Abstract class implementing the secondary (enhanced) methods for
 * {@code FlashcardSet} using only the kernel and Standard methods.
 */
public abstract class FlashcardSetSecondary implements FlashcardSet {

    @Override
    public final String nextRandom() {
        assert this.size() > 0 : "Violation of: this.size() > 0";

        Random random = new Random();
        int targetIndex = random.nextInt(this.size());

        Iterator<String> questions = this.questionIterator();
        int index = 0;
        String result = null;

        while (questions.hasNext()) {
            String q = questions.next();
            if (index == targetIndex) {
                result = q;
                break;
            }
            index++;
        }

        assert result != null : "Violation of: result must be a question";
        return result;
    }

    @Override
    public final void shuffle() {
        if (this.size() <= 1) {
            return;
        }

        // Collect all questions
        List<String> questions = new ArrayList<>();
        Iterator<String> it = this.questionIterator();
        while (it.hasNext()) {
            questions.add(it.next());
        }

        // Collect answers corresponding to questions
        List<String> answers = new ArrayList<>();
        for (String q : questions) {
            // Precondition of getAnswer is satisfied because q comes from this
            answers.add(this.getAnswer(q));
        }

        // Shuffle in parallel
        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < questions.size(); i++) {
            indices.add(i);
        }
        Collections.shuffle(indices);

        // Rebuild this using shuffled indices
        this.clear();
        for (int i : indices) {
            this.addCard(questions.get(i), answers.get(i));
        }
    }

    @Override
    public final List<String> quiz() {
        // Build a random order of questions without modifying this
        List<String> questions = new ArrayList<>();
        Iterator<String> it = this.questionIterator();
        while (it.hasNext()) {
            questions.add(it.next());
        }

        List<String> quizOrder = new ArrayList<>(questions);
        Collections.shuffle(quizOrder);

        // this must not be changed, and we did not call any mutating method
        return quizOrder;
    }

    @Override
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FlashcardSet{");

        Iterator<String> it = this.questionIterator();
        boolean first = true;
        while (it.hasNext()) {
            String q = it.next();
            if (!first) {
                sb.append(", ");
            }
            first = false;
            sb.append('"').append(q).append('"');
            sb.append(" -> ");
            sb.append('"').append(this.getAnswer(q)).append('"');
        }

        sb.append('}');
        return sb.toString();
    }

    @Override
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlashcardSet)) {
            return false;
        }

        FlashcardSet other = (FlashcardSet) obj;

        if (this.size() != other.size()) {
            return false;
        }

        Iterator<String> it = this.questionIterator();
        while (it.hasNext()) {
            String q = it.next();
            if (!other.hasQuestion(q)) {
                return false;
            }
            String thisAnswer = this.getAnswer(q);
            String otherAnswer = other.getAnswer(q);
            if (!thisAnswer.equals(otherAnswer)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final int hashCode() {
        int result = 1;
        final int prime = 31;

        Iterator<String> it = this.questionIterator();
        while (it.hasNext()) {
            String q = it.next();
            String a = this.getAnswer(q);
            int pairHash = q.hashCode() ^ a.hashCode();
            result = prime * result + pairHash;
        }

        return result;
    }
}
