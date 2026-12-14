package com.tiagomarks.cardgame.config;

import java.util.Objects;

public record GameConfig(NumberRange numberRange, boolean numberEffects, ActionEdition actionEdition,
        boolean secondChance, ModifierSet modifierSet) {

    public GameConfig {
        Objects.requireNonNull(numberRange, "numberRange is required");
        Objects.requireNonNull(actionEdition, "ActionEdition is required ");
        Objects.requireNonNull(modifierSet, "ModifierSet is required");
    }

    public static GameConfig defaults() {
        return new GameConfig(NumberRange.ZERO_TO_TWELVE, false, ActionEdition.REGULAR, true, ModifierSet.POSITIVE);
    }

}
