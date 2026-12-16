package com.tiagomarks.cardgame.game;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import com.tiagomarks.cardgame.card.CardEffect;
import com.tiagomarks.cardgame.card.Edition;
import com.tiagomarks.cardgame.card.Modifier;
import com.tiagomarks.cardgame.card.Timing;
import com.tiagomarks.cardgame.card.cards.ActionCard;
import com.tiagomarks.cardgame.card.cards.Card;
import com.tiagomarks.cardgame.card.cards.ModifierCard;
import com.tiagomarks.cardgame.card.cards.NumberCard;
import com.tiagomarks.cardgame.card.cards.NumberEffect;

class HandTest {

    private static final ActionCard FREEZE = new ActionCard(CardEffect.FREEZE, Timing.INSTANT, Edition.REGULAR);
    private static final ActionCard SECOND_CHANCE = new ActionCard(CardEffect.SECOND_CHANCE, Timing.HOLD_ROUND,
            Edition.REGULAR);
    private static final ModifierCard PLUS_4 = new ModifierCard(Modifier.PLUS_4);
    private static final NumberCard SPECIAL_13 = new NumberCard(13, NumberEffect.EXTRA_THIRTEEN);

    private Hand hand;

    @BeforeEach
    void setUp() {
        hand = new Hand();
    }

    // ---------- add / remove / clear / cards ----------

    @Test
    void newHandIsEmpty() {
        assertThat(hand.cards()).isEmpty();
        assertThat(hand.numberCards()).isEmpty();
        assertThat(hand.distinctNumberCount()).isZero();
    }

    @Test
    void addKeepsCardsInOrder() {
        hand.add(new NumberCard(5));
        hand.add(FREEZE);
        hand.add(PLUS_4);

        assertThat(hand.cards()).containsExactly(new NumberCard(5), FREEZE, PLUS_4);
    }

    @Test
    void removeReturnsTrueAndRemovesOnlyOneCopy() {
        hand.add(new NumberCard(5));
        hand.add(new NumberCard(5));

        assertThat(hand.remove(new NumberCard(5))).isTrue();
        assertThat(hand.cards()).containsExactly(new NumberCard(5));
    }

    @Test
    void removeReturnsFalseWhenCardNotInHand() {
        hand.add(new NumberCard(5));

        assertThat(hand.remove(FREEZE)).isFalse();
        assertThat(hand.cards()).hasSize(1);
    }

    @Test
    void clearReturnsRemovedCardsAndEmptiesHand() {
        hand.add(new NumberCard(1));
        hand.add(FREEZE);

        List<Card> removed = hand.clear();

        assertThat(removed).containsExactly(new NumberCard(1), FREEZE);
        assertThat(hand.cards()).isEmpty();
    }

    @Test
    void cardsReturnsUnmodifiableCopy() {
        hand.add(new NumberCard(1));
        List<Card> snapshot = hand.cards();

        assertThatThrownBy(() -> snapshot.add(FREEZE)).isInstanceOf(UnsupportedOperationException.class);

        hand.add(new NumberCard(2));
        assertThat(snapshot).hasSize(1); // a cópia não muda quando a mão muda
    }

    // ---------- numberCards / distinctNumberCount ----------

    @Test
    void numberCardsIgnoresActionsAndModifiers() {
        hand.add(new NumberCard(3));
        hand.add(FREEZE);
        hand.add(PLUS_4);
        hand.add(new NumberCard(8));

        assertThat(hand.numberCards()).containsExactly(new NumberCard(3), new NumberCard(8));
    }

    @Test
    void distinctNumberCountComparesByValueNotByEffect() {
        hand.add(new NumberCard(13));
        hand.add(SPECIAL_13);
        hand.add(new NumberCard(4));

        assertThat(hand.distinctNumberCount()).isEqualTo(2);
    }

    @Test
    void sixDistinctNumbersIsNotEnough() {
        for (int i = 0; i < 6; i++) {
            hand.add(new NumberCard(i));
        }
        assertThat(hand.hasSevenDistinctNumbers()).isFalse();
    }

    @Test
    void sevenDistinctNumbersIsEnough() {
        for (int i = 0; i < 7; i++) {
            hand.add(new NumberCard(i));
        }
        hand.add(PLUS_4);
        assertThat(hand.hasSevenDistinctNumbers()).isTrue();
    }

    @Test
    void sevenCardsWithARepeatedNumberIsNotEnough() {
        hand.add(SPECIAL_13);
        hand.add(new NumberCard(13));
        for (int i = 1; i <= 5; i++) {
            hand.add(new NumberCard(i));
        }
        assertThat(hand.hasSevenDistinctNumbers()).isFalse();
    }

    // ---------- hasSecondChance ----------

    @Test
    void hasSecondChanceIsFalseWithoutIt() {
        hand.add(FREEZE);
        hand.add(new NumberCard(5));
        assertThat(hand.hasSecondChance()).isFalse();
    }

    @Test
    void hasSecondChanceIsTrueWithIt() {
        hand.add(new NumberCard(5));
        hand.add(SECOND_CHANCE);
        assertThat(hand.hasSecondChance()).isTrue();
    }

    // ---------- wouldBust ----------

    @ParameterizedTest
    @ValueSource(ints = { 0, 1, 7, 12, 13 })
    void emptyHandNeverBusts(int value) {
        assertThat(hand.wouldBust(new NumberCard(value))).isFalse();
    }

    @Test
    void newNumberDoesNotBust() {
        hand.add(new NumberCard(5));
        assertThat(hand.wouldBust(new NumberCard(6))).isFalse();
    }

    @ParameterizedTest
    @ValueSource(ints = { 0, 1, 7, 12 })
    void repeatedNumberBusts(int value) {
        hand.add(new NumberCard(value));
        assertThat(hand.wouldBust(new NumberCard(value))).isTrue();
    }

    @Test
    void actionsAndModifiersDoNotCountForBust() {
        hand.add(FREEZE);
        hand.add(PLUS_4);
        assertThat(hand.wouldBust(new NumberCard(5))).isFalse();
    }

    @Test
    void normalSevenBustsEvenIfHandHasSpecialSeven() {
        // Regras: o 7 especial resolve-se antes; um 7 normal com o 7 especial na mão rebenta
        hand.add(new NumberCard(7, NumberEffect.RESET_TO_SEVEN));
        assertThat(hand.wouldBust(new NumberCard(7))).isTrue();
    }

    // Tabela do 13: só é seguro ter dois 13 se um deles for o especial

    @Test
    void normalThirteenOnNormalThirteenBusts() {
        hand.add(new NumberCard(13));
        assertThat(hand.wouldBust(new NumberCard(13))).isTrue();
    }

    @Test
    void specialThirteenOnNormalThirteenDoesNotBust() {
        hand.add(new NumberCard(13));
        assertThat(hand.wouldBust(SPECIAL_13)).isFalse();
    }

    @Test
    void normalThirteenOnSpecialThirteenDoesNotBust() {
        hand.add(SPECIAL_13);
        assertThat(hand.wouldBust(new NumberCard(13))).isFalse();
    }

    @Test
    void thirdThirteenAlwaysBusts() {
        hand.add(SPECIAL_13);
        hand.add(new NumberCard(13));
        assertThat(hand.wouldBust(new NumberCard(13))).isTrue();
    }

    @Test
    void wouldBustDoesNotChangeTheHand() {
        hand.add(new NumberCard(5));
        hand.wouldBust(new NumberCard(5));
        assertThat(hand.cards()).containsExactly(new NumberCard(5));
    }
}
