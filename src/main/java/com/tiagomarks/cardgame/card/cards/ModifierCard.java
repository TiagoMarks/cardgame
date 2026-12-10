package com.tiagomarks.cardgame.card.cards;

import java.util.Objects;

import com.tiagomarks.cardgame.card.Modifier;

public record ModifierCard(Modifier modifier)
        implements Card {

    public ModifierCard {
        Objects.requireNonNull(modifier, "modifier is required");
    }
}
