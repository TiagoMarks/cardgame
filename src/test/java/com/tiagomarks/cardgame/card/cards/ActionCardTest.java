package com.tiagomarks.cardgame.card.cards;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

import com.tiagomarks.cardgame.card.CardEffect;
import com.tiagomarks.cardgame.card.Edition;
import com.tiagomarks.cardgame.card.Timing;

class ActionCardTest {

    @Test
    void createsActionCard() {
        ActionCard card = new ActionCard(CardEffect.FREEZE, Timing.INSTANT, Edition.REGULAR);

        assertThat(card.cardEffect()).isEqualTo(CardEffect.FREEZE);
        assertThat(card.timing()).isEqualTo(Timing.INSTANT);
        assertThat(card.edition()).isEqualTo(Edition.REGULAR);
    }

    @Test
    void rejectsNullEffect() {
        assertThatThrownBy(() -> new ActionCard(null, Timing.INSTANT, Edition.REGULAR))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void rejectsNullTiming() {
        assertThatThrownBy(() -> new ActionCard(CardEffect.FREEZE, null, Edition.REGULAR))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void rejectsNullEdition() {
        assertThatThrownBy(() -> new ActionCard(CardEffect.FREEZE, Timing.INSTANT, null))
                .isInstanceOf(NullPointerException.class);
    }
}
