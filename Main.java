import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Card> cards = new ArrayList<>();
        cards.add(new Card("Q1", true));
        cards.add(new Card("Q2", false));
        cards.add(new Card("Q3", true));
        cards.add(new Card("Q4", false));

        RecentMistakesFirstSorter sorter = new RecentMistakesFirstSorter();
        List<Card> result = sorter.organize(cards);

        System.out.println("Result (Mistakes first):");
        for (Card c : result) {
            System.out.println(c.question + " - Correct: " + c.answeredCorrectly);
        }
    }
}