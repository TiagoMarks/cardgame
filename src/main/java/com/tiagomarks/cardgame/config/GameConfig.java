package com.tiagomarks.cardgame.config;

import java.util.Objects;

public record GameConfig(NumberRange numberRange, boolean numberEffects, ActionEdition actionEdition,
        boolean secondChance, ModifierSet modifierSet) {

    public GameConfig {
        Objects.requireNonNull(numberRange);
        Objects.requireNonNull(actionEdition);
        Objects.requireNonNull(modifierSet);
    }

}
