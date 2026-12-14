package com.tiagomarks.cardgame.deck;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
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
import com.tiagomarks.cardgame.config.ActionEdition;
import com.tiagomarks.cardgame.config.GameConfig;
import com.tiagomarks.cardgame.config.ModifierSet;
import com.tiagomarks.cardgame.config.NumberRange;

class DeckFactoryTest {

    // ---------- helpers ----------

    private static GameConfig config(NumberRange range, boolean effects) {
        return new GameConfig(range, effects, ActionEdition.REGULAR, true, ModifierSet.POSITIVE);
    }

    // Fica só com as cartas de número. Assim estes testes continuam válidos
    // quando a fábrica passar a incluir ações e modificadores.
    private static List<NumberCard> numberCards(List<Card> deck) {
        return deck.stream()
                .filter(card -> card instanceof NumberCard)
                .map(card -> (NumberCard) card)
                .toList();
    }

    private static List<NumberCard> specialCards(List<Card> deck) {
        return numberCards(deck).stream()
                .filter(card -> card.numberEffect() != null)
                .toList();
    }

    // ---------- quantidades ----------

    @Test
    void zeroToTwelveHas79NumberCards() {
        List<Card> deck = DeckFactory.create(config(NumberRange.ZERO_TO_TWELVE, false));
        assertThat(numberCards(deck)).hasSize(79);
    }

    @Test
    void zeroToThirteenHas92NumberCards() {
        List<Card> deck = DeckFactory.create(config(NumberRange.ZERO_TO_THIRTEEN, false));
        assertThat(numberCards(deck)).hasSize(92);
    }

    @Test
    void defaultsUseZeroToTwelve() {
        List<Card> deck = DeckFactory.create(GameConfig.defaults());
        assertThat(numberCards(deck)).hasSize(79);
    }

    @ParameterizedTest(name = "com efeitos = {0}")
    @ValueSource(booleans = { false, true })
    void eachNumberNAppearsNTimesAndZeroOnce(boolean effects) {
        List<Card> deck = DeckFactory.create(config(NumberRange.ZERO_TO_THIRTEEN, effects));

        // Conta quantas cartas há de cada valor: {0=1, 1=1, 2=2, 3=3, ...}
        Map<Integer, Long> countByValue = numberCards(deck).stream()
                .collect(Collectors.groupingBy(NumberCard::value, Collectors.counting()));

        assertThat(countByValue.get(0)).isEqualTo(1L);
        for (int value = 1; value <= 13; value++) {
            assertThat(countByValue.get(value)).as("cópias do %d", value).isEqualTo((long) value);
        }
    }

    @Test
    void zeroToTwelveHasNoThirteen() {
        List<Card> deck = DeckFactory.create(config(NumberRange.ZERO_TO_TWELVE, true));
        assertThat(numberCards(deck)).noneMatch(card -> card.value() == 13);
    }

    // ---------- cartas especiais ----------

    @Test
    void withoutEffectsThereAreNoSpecialCards() {
        List<Card> deck = DeckFactory.create(config(NumberRange.ZERO_TO_THIRTEEN, false));
        assertThat(specialCards(deck)).isEmpty();
    }

    @Test
    void zeroToThirteenWithEffectsHasThreeSpecialCards() {
        List<Card> deck = DeckFactory.create(config(NumberRange.ZERO_TO_THIRTEEN, true));

        Map<NumberEffect, Integer> valueByEffect = specialCards(deck).stream()
                .collect(Collectors.toMap(NumberCard::numberEffect, NumberCard::value));

        assertThat(valueByEffect).containsExactlyInAnyOrderEntriesOf(Map.of(
                NumberEffect.ZERO_SCORE, 0,
                NumberEffect.RESET_TO_SEVEN, 7,
                NumberEffect.EXTRA_THIRTEEN, 13));
    }

    @Test
    void zeroToTwelveWithEffectsHasNoSpecialThirteen() {
        List<Card> deck = DeckFactory.create(config(NumberRange.ZERO_TO_TWELVE, true));

        assertThat(specialCards(deck))
                .extracting(NumberCard::numberEffect)
                .containsExactlyInAnyOrder(NumberEffect.ZERO_SCORE, NumberEffect.RESET_TO_SEVEN);
    }

    @Test
    void effectsDoNotChangeTheNumberOfCards() {
        int without = numberCards(DeckFactory.create(config(NumberRange.ZERO_TO_THIRTEEN, false))).size();
        int with = numberCards(DeckFactory.create(config(NumberRange.ZERO_TO_THIRTEEN, true))).size();
        assertThat(with).isEqualTo(without);
    }

    // ================= cartas de ação =================

    private static GameConfig actions(ActionEdition edition, boolean secondChance) {
        return new GameConfig(NumberRange.ZERO_TO_TWELVE, false, edition, secondChance, ModifierSet.POSITIVE);
    }

    private static List<ActionCard> actionCards(List<Card> deck) {
        return deck.stream()
                .filter(card -> card instanceof ActionCard)
                .map(card -> (ActionCard) card)
                .toList();
    }

    // Conta quantas cartas de ação há de cada efeito: {FREEZE=3, FLIP_THREE=3, ...}
    private static Map<CardEffect, Long> countByEffect(List<Card> deck) {
        return actionCards(deck).stream()
                .collect(Collectors.groupingBy(ActionCard::cardEffect, Collectors.counting()));
    }

    @Test
    void regularWithSecondChanceHasThreeOfEachRegularAction() {
        List<Card> deck = DeckFactory.create(actions(ActionEdition.REGULAR, true));

        assertThat(countByEffect(deck)).containsExactlyInAnyOrderEntriesOf(Map.of(
                CardEffect.FREEZE, 3L,
                CardEffect.FLIP_THREE, 3L,
                CardEffect.SECOND_CHANCE, 3L));
    }

    @Test
    void vengeanceWithSecondChanceHasTwoOfEachVengeanceActionPlusSecondChances() {
        List<Card> deck = DeckFactory.create(actions(ActionEdition.VENGEANCE, true));

        assertThat(countByEffect(deck)).containsExactlyInAnyOrderEntriesOf(Map.of(
                CardEffect.DISCARD, 2L,
                CardEffect.STEAL, 2L,
                CardEffect.JUST_ONE_MORE, 2L,
                CardEffect.FLIP_FOUR, 2L,
                CardEffect.SWAP, 2L,
                CardEffect.SECOND_CHANCE, 3L));
    }

    @Test
    void regularAndVengeanceWithoutSecondChanceHas16Actions() {
        List<Card> deck = DeckFactory.create(actions(ActionEdition.REGULAR_AND_VENGEANCE, false));

        assertThat(actionCards(deck)).hasSize(16);
        assertThat(countByEffect(deck)).doesNotContainKey(CardEffect.SECOND_CHANCE);
    }

    @ParameterizedTest
    @EnumSource(ActionEdition.class)
    void withoutSecondChanceThereAreNoSecondChances(ActionEdition edition) {
        List<Card> deck = DeckFactory.create(actions(edition, false));
        assertThat(countByEffect(deck)).doesNotContainKey(CardEffect.SECOND_CHANCE);
    }

    @Test
    void secondChanceIsHeldForTheRoundAndRegular() {
        List<Card> deck = DeckFactory.create(actions(ActionEdition.VENGEANCE, true));

        assertThat(actionCards(deck))
                .filteredOn(card -> card.cardEffect() == CardEffect.SECOND_CHANCE)
                .hasSize(3)
                .allSatisfy(card -> {
                    assertThat(card.timing()).isEqualTo(Timing.HOLD_ROUND);
                    assertThat(card.edition()).isEqualTo(Edition.REGULAR);
                });
    }

    @Test
    void allOtherActionsAreInstant() {
        List<Card> deck = DeckFactory.create(actions(ActionEdition.REGULAR_AND_VENGEANCE, true));

        assertThat(actionCards(deck))
                .filteredOn(card -> card.cardEffect() != CardEffect.SECOND_CHANCE)
                .allSatisfy(card -> assertThat(card.timing()).isEqualTo(Timing.INSTANT));
    }

    // ================= cartas de modificador =================

    private static List<Modifier> modifiers(ModifierSet modifierSet) {
        GameConfig config = new GameConfig(NumberRange.ZERO_TO_TWELVE, false, ActionEdition.REGULAR, true, modifierSet);
        return DeckFactory.create(config).stream()
                .filter(card -> card instanceof ModifierCard)
                .map(card -> ((ModifierCard) card).modifier())
                .toList();
    }

    @Test
    void positiveHasTheSixPositiveModifiers() {
        assertThat(modifiers(ModifierSet.POSITIVE)).containsExactlyInAnyOrder(
                Modifier.TIMES_2, Modifier.PLUS_2, Modifier.PLUS_4,
                Modifier.PLUS_6, Modifier.PLUS_8, Modifier.PLUS_10);
    }

    @Test
    void negativeHasTheSixNegativeModifiers() {
        assertThat(modifiers(ModifierSet.NEGATIVE)).containsExactlyInAnyOrder(
                Modifier.DIVIDE_2, Modifier.MINUS_2, Modifier.MINUS_4,
                Modifier.MINUS_6, Modifier.MINUS_8, Modifier.MINUS_10);
    }

    @Test
    void positiveAndNegativeHasAllTwelveModifiersOnce() {
        assertThat(modifiers(ModifierSet.POSITIVE_AND_NEGATIVE))
                .hasSize(12)
                .doesNotHaveDuplicates()
                .containsExactlyInAnyOrder(Modifier.values());
    }

    // ================= baralho completo =================

    @Test
    void defaultDeckHas94Cards() {
        // 79 números + 9 ações (3 FREEZE, 3 FLIP_THREE, 3 SECOND_CHANCE) + 6 modificadores positivos
        assertThat(DeckFactory.create(GameConfig.defaults())).hasSize(94);
    }

    @Test
    void everythingOnWithoutSecondChanceHas120Cards() {
        // 92 números + 16 ações + 12 modificadores
        GameConfig config = new GameConfig(NumberRange.ZERO_TO_THIRTEEN, true,
                ActionEdition.REGULAR_AND_VENGEANCE, false, ModifierSet.POSITIVE_AND_NEGATIVE);
        assertThat(DeckFactory.create(config)).hasSize(120);
    }
}
