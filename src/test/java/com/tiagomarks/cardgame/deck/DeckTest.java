package com.tiagomarks.cardgame.deck;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import org.junit.jupiter.api.Test;

import com.tiagomarks.cardgame.card.cards.Card;
import com.tiagomarks.cardgame.card.cards.NumberCard;
import com.tiagomarks.cardgame.config.GameConfig;

class DeckTest {

    private static final long seed = 42;
    private final List<Card> cards = DeckFactory.create(GameConfig.defaults());
    private final Deck deck = new Deck(cards, new Random(seed));

    @Test
    void testDeckPilesSize() {
        assertThat(deck.drawPilesSize()).isEqualTo(94);
        assertThat(deck.discardPilesSize()).isZero();
    }

    @Test
    void testDrawAndDiscard() {
        Card card = deck.drawCard().get();
        assertThat(deck.drawPilesSize()).isEqualTo(93);
        assertThat(deck.discardPilesSize()).isZero();
        deck.discard(card);
        assertThat(deck.discardPilesSize()).isEqualTo(1);
    }

    @Test
    void testSameSeedGeneratesSameDeck() {
        Deck sameSeedDeck1 = new Deck(cards, new Random(seed));
        Deck sameSeedDeck2 = new Deck(cards, new Random(seed));
        assertThat(sameSeedDeck1.drawCard().get()).isEqualTo(sameSeedDeck2.drawCard().get());
        assertThat(sameSeedDeck1.drawPilesSize()).isEqualTo(sameSeedDeck2.drawPilesSize());
        List<Card> deck1Cards = new ArrayList<>();
        List<Card> deck2Cards = new ArrayList<>();

        int size = sameSeedDeck1.drawPilesSize();

        for (int i = 0; i < size; i++) {
            deck1Cards.add(sameSeedDeck1.drawCard().get());
            deck2Cards.add(sameSeedDeck2.drawCard().get());
        }

        assertThat(deck1Cards).isEqualTo(deck2Cards);
    }

    @Test
    void testEmptyDraw() {
        List<Card> cards = List.of(new NumberCard(0));
        Deck emptyDeck = new Deck(cards, new Random(seed));

        // confirm the card in in the deck
        assertThat(emptyDeck.drawPilesSize()).isEqualTo(1);

        // Draw the card and store it in the discard
        Card card = emptyDeck.drawCard().get();
        emptyDeck.discard(card);

        // Confirm we draw the card and discarded it
        assertThat(emptyDeck.drawPilesSize()).isZero();
        assertThat(emptyDeck.discardPilesSize()).isEqualTo(1);

        // confirm if we ask to draw we are drawing the card in the discard.
        assertThat(card).isEqualTo(emptyDeck.drawCard().get());

        assertThat(emptyDeck.discardPilesSize()).isZero();
        assertThat(emptyDeck.drawPilesSize()).isZero();
        assertThat(emptyDeck.drawCard()).isEmpty();

    }

}
