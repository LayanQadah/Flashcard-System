import java.util.ArrayList;
import java.util.List;

public class RecentMistakesFirstSorter implements CardOrganizer {
    @Override
    public List<Card> organize(List<Card> cards) {
        List<Card> sortedCards = new ArrayList<>();
        
        //الأخطاءاول 
        for (Card card : cards) {
            if (!card.answeredCorrectly) {
                sortedCards.add(card);
            }
        }
        
        // ثم الإجابات الصحيحة
        for (Card card : cards) {
            if (card.answeredCorrectly) {
                sortedCards.add(card);
            }
        }
        
        return sortedCards;
    }
}