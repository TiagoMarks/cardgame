package com.tiagomarks.cardgame.card.cards;

import java.util.Optional;

public record NumberCard(int value, NumberEffect numberEffect)
        implements Card {

    public NumberCard {
        if (value < 0 || value > 13)
            throw new IllegalArgumentException("value must be between 0 and 13, got " + value);
    }

    public NumberCard(int value) {
        this(value, null);
    }

    public Optional<NumberEffect> cardEffectOpt() {
        return Optional.ofNullable(numberEffect);
    }
}
