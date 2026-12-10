package com.tiagomarks.cardgame.card.cards;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

import com.tiagomarks.cardgame.card.Modifier;

class ModifierCardTest {

    @Test
    void wrapsModifier() {
        assertThat(new ModifierCard(Modifier.PLUS_10).modifier()).isEqualTo(Modifier.PLUS_10);
    }

    @Test
    void rejectsNullModifier() {
        assertThatThrownBy(() -> new ModifierCard(null))
                .isInstanceOf(NullPointerException.class)
                .hasMessage("modifier is required");
    }
}
