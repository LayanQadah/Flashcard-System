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
const testCards: Card[] = [
    { answeredCorrectly: true },
    { answeredCorrectly: false },
    { answeredCorrectly: true },
    { answeredCorrectly: false },
];

console.log("Result After Order:", newRecentMistakesFirstSorter.organize(testCards));


