package com.tiagomarks.cardgame.config;

import java.util.List;

import com.tiagomarks.cardgame.card.Modifier;

public enum ModifierSet {
    POSITIVE(true, false),
    NEGATIVE(false, true),
    POSITIVE_AND_NEGATIVE(true, true);

    private final boolean positives;
    private final boolean negatives;

    ModifierSet(boolean positives, boolean negatives) {
        this.positives = positives;
        this.negatives = negatives;
    }

    public boolean includes(Modifier modifier) {
        return modifier.isNegative() ? negatives : positives;
    }

    public boolean hasPositiveMods() {
        return this.positives;
    }

    public boolean hasNegativeeMods() {
        return this.negatives;
    }
}
