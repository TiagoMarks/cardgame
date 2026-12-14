package com.tiagomarks.cardgame.deck;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;

import com.tiagomarks.cardgame.card.cards.Card;

public class Deck {

    private final Deque<Card> drawPile;
    private final List<Card> discardPile;
    private final Random random;

    public Deck(List<Card> deck, Random random) {
        Objects.requireNonNull(deck, "a list of cards is need to create a deck");
        this.random = Objects.requireNonNull(random, "random is required");

        List<Card> shuffled = new ArrayList<>(deck);

        Collections.shuffle(shuffled, random);

        this.drawPile = new ArrayDeque<>(shuffled);
        this.discardPile = new ArrayList<>();
    }

    public Optional<Card> drawCard() {
        if (drawPile.isEmpty()) {
            resetDeck();
        }
        return Optional.ofNullable(drawPile.poll());
    }

    public void discard(Card card) {
        discardPile.add(card);
    }

    public void discardAll(Collection<Card> cards) {
        discardPile.addAll(cards);
    }

    private void resetDeck() {
        List<Card> reuse = new ArrayList<>(discardPile);
        Collections.shuffle(reuse, random);
        drawPile.addAll(reuse);
        discardPile.clear();
    }

    public int discardPilesSize() {
        return discardPile.size();
    }

    public int drawPilesSize() {
        return drawPile.size();
    }

}
