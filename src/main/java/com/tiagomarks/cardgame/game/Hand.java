package com.tiagomarks.cardgame.game;

import java.util.ArrayList;
import java.util.List;

import com.tiagomarks.cardgame.card.CardEffect;
import com.tiagomarks.cardgame.card.cards.ActionCard;
import com.tiagomarks.cardgame.card.cards.Card;
import com.tiagomarks.cardgame.card.cards.NumberCard;
import com.tiagomarks.cardgame.card.cards.NumberEffect;

public class Hand {

    private final List<Card> cards = new ArrayList<>();

    public void add(Card card) {
        cards.add(card);
    }

    public boolean remove(Card card) {
        return cards.remove(card);
    }

    public List<Card> clear() {
        List<Card> removed = List.copyOf(cards);
        cards.clear();
        return removed;
    }

    public List<Card> cards() {
        return List.copyOf(cards);
    }

    public List<NumberCard> numberCards() {
        return cards.stream()
                .filter(NumberCard.class::isInstance)
                .map(NumberCard.class::cast)
                .toList();
    }

    public long distinctNumberCount() {
        return cards.stream()
                .filter(NumberCard.class::isInstance)
                .map(NumberCard.class::cast)
                .map(NumberCard::value)
                .distinct()
                .count();
    }

    public boolean hasSevenDistinctNumbers() {
        return this.distinctNumberCount() >= 7;
    }

    public boolean hasSecondChance() {
        return cards.stream()
                .filter(ActionCard.class::isInstance)
                .map(ActionCard.class::cast)
                .anyMatch(ac -> ac.cardEffect() == CardEffect.SECOND_CHANCE);
    }

    public boolean wouldBust(NumberCard card) {
        long sameNumberCard = this.numberCards().stream().filter(c -> c.value() == card.value()).count();

        if (sameNumberCard == 0)
            return false;
        if (card.value() != 13)
            return true;

        boolean incomingIsSpecial = card.numberEffect() == NumberEffect.EXTRA_THIRTEEN;
        boolean handHasSpecial = numberCards().stream()
                .anyMatch(c -> c.numberEffect() == NumberEffect.EXTRA_THIRTEEN);

        return !((incomingIsSpecial || handHasSpecial) && sameNumberCard == 1);
    }
}
