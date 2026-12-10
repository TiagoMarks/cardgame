package com.tiagomarks.cardgame.config;

import java.util.List;

import com.tiagomarks.cardgame.card.Edition;

public enum ActionEdition {
    REGULAR(List.of(Edition.REGULAR)),
    VENGEANCE(List.of(Edition.VENGEANCE)),
    REGULAR_AND_VENGEANCE(List.of(Edition.REGULAR, Edition.VENGEANCE));

    private final List<Edition> editions;

    ActionEdition(List<Edition> editions) {
        this.editions = editions;
    }

    public boolean includesEdition(Edition edition) {
        return editions.contains(edition);
    }

    public boolean includesRegular() {
        return this.includesEdition(Edition.REGULAR);
    }

    public boolean includesVengeance() {
        return this.includesEdition(Edition.VENGEANCE);
    }

}
