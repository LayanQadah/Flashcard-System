interface Card {
    question: string;
    answeredCorrectly: boolean;
}

interface CardOrganizer {
    organize(cards: Card[]): Card[];
}

export const newRecentMistakesFirstSorter: CardOrganizer = {
    organize(cards: Card[]): Card[] {
        const mistakes = cards.filter(card => !card.answeredCorrectly);
        const corrects = cards.filter(card => card.answeredCorrectly);
        return [...mistakes, ...corrects];
    }
};

