package com.tiagomarks.cardgame.card.cards;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import com.tiagomarks.cardgame.card.cards.NumberEffect;

class NumberCardTest {

    @ParameterizedTest
    @ValueSource(ints = { 0, 1, 7, 12, 13 })
    void acceptsValuesFromZeroToThirteen(int value) {
        assertThat(new NumberCard(value).value()).isEqualTo(value);
    }

    @ParameterizedTest
    @ValueSource(ints = { -1, 14, 100 })
    void rejectsValuesOutsideZeroToThirteen(int value) {
        assertThatThrownBy(() -> new NumberCard(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(String.valueOf(value));
    }

    @Test
    void cardWithoutEffectHasEmptyOptional() {
        assertThat(new NumberCard(5).cardEffectOpt()).isEmpty();
    }

    @Test
    void cardWithEffectExposesIt() {
        NumberCard card = new NumberCard(5, NumberEffect.RESET_TO_SEVEN);
        assertThat(card.cardEffectOpt()).contains(NumberEffect.RESET_TO_SEVEN);
    }

    @Test
    void cardsWithSameValuesAreEqual() {
        // Records comparam pelos campos: dois "7" são iguais.
        assertThat(new NumberCard(7)).isEqualTo(new NumberCard(7));
        assertThat(new NumberCard(7)).isNotEqualTo(new NumberCard(8));
    }
}
