package com.tiagomarks.cardgame.card.cards;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import com.tiagomarks.cardgame.card.CardEffect;
import com.tiagomarks.cardgame.card.Edition;
import com.tiagomarks.cardgame.card.Modifier;
import com.tiagomarks.cardgame.card.Timing;

class CardTest {

    // switch com pattern matching sobre a sealed interface: sem default.
    // Se acrescentares um 4.º tipo de carta, este método deixa de compilar.
    private static String describe(Card card) {
        return switch (card) {
            case NumberCard n -> "number " + n.value();
            case ActionCard a -> "action " + a.cardEffect();
            case ModifierCard m -> "modifier " + m.modifier();
        };
    }

    @Test
    void describesEveryKindOfCard() {
        assertThat(describe(new NumberCard(7))).isEqualTo("number 7");
        assertThat(describe(new ActionCard(CardEffect.FREEZE, Timing.INSTANT, Edition.REGULAR)))
                .isEqualTo("action FREEZE");
        assertThat(describe(new ModifierCard(Modifier.TIMES_2))).isEqualTo("modifier TIMES_2");
    }
}
