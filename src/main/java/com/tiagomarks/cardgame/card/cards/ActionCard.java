package com.tiagomarks.cardgame.card.cards;

import java.util.Objects;

import com.tiagomarks.cardgame.card.CardEffect;
import com.tiagomarks.cardgame.card.Edition;
import com.tiagomarks.cardgame.card.Timing;

public record ActionCard(CardEffect cardEffect, Timing timing, Edition edition)
        implements Card {
    public ActionCard {
        Objects.requireNonNull(cardEffect, "card effect is required");
        Objects.requireNonNull(timing, "timing is required");
        Objects.requireNonNull(edition, "card set/edition is required");
    }
}
