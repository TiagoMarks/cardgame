package com.tiagomarks.cardgame.deck;

import com.tiagomarks.cardgame.config.ActionEdition;
import com.tiagomarks.cardgame.config.GameConfig;
import com.tiagomarks.cardgame.config.ModifierSet;
import com.tiagomarks.cardgame.config.NumberRange;

import java.util.ArrayList;
import java.util.List;

import com.tiagomarks.cardgame.card.CardEffect;
import com.tiagomarks.cardgame.card.Edition;
import com.tiagomarks.cardgame.card.Modifier;
import com.tiagomarks.cardgame.card.Timing;
import com.tiagomarks.cardgame.card.cards.ActionCard;
import com.tiagomarks.cardgame.card.cards.Card;
import com.tiagomarks.cardgame.card.cards.ModifierCard;
import com.tiagomarks.cardgame.card.cards.NumberCard;
import com.tiagomarks.cardgame.card.cards.NumberEffect;

public final class DeckFactory {

    private DeckFactory() {
    }

    public static List<Card> create(GameConfig gameConfig) {
        List<Card> deck = new ArrayList<>();
        deck.addAll(numberCards(gameConfig.numberRange(), gameConfig.numberEffects()));
        deck.addAll(actionCards(gameConfig.actionEdition(), gameConfig.secondChance()));
        deck.addAll(modifierCards(gameConfig.modifierSet()));
        return deck;
    }

    private static List<Card> modifierCards(ModifierSet modifierSet) {
        List<Card> modifierCards = new ArrayList<>();
        for (Modifier mod : Modifier.values()) {
            if (modifierSet.includes(mod)) {
                modifierCards.add(new ModifierCard(mod));
            }
        }
        return modifierCards;
    }

    private static List<Card> actionCards(ActionEdition edition, boolean secondChance) {
        List<Card> actionCards = new ArrayList<>();
        if (edition.includesRegular()) {
            addCopies(actionCards, new ActionCard(CardEffect.FREEZE, Timing.INSTANT, Edition.REGULAR), 3);
            addCopies(actionCards, new ActionCard(CardEffect.FLIP_THREE, Timing.INSTANT, Edition.REGULAR), 3);
        }
        if (edition.includesVengeance()) {
            addCopies(actionCards, new ActionCard(CardEffect.DISCARD, Timing.INSTANT, Edition.VENGEANCE), 2);
            addCopies(actionCards, new ActionCard(CardEffect.JUST_ONE_MORE, Timing.INSTANT, Edition.VENGEANCE), 2);
            addCopies(actionCards, new ActionCard(CardEffect.FLIP_FOUR, Timing.INSTANT, Edition.VENGEANCE), 2);
            addCopies(actionCards, new ActionCard(CardEffect.SWAP, Timing.INSTANT, Edition.VENGEANCE), 2);
            addCopies(actionCards, new ActionCard(CardEffect.STEAL, Timing.INSTANT, Edition.VENGEANCE), 2);
        }
        if (secondChance) {
            addCopies(actionCards, new ActionCard(CardEffect.SECOND_CHANCE, Timing.HOLD_ROUND, Edition.REGULAR), 3);
        }
        return actionCards;
    }

    private static List<Card> numberCards(NumberRange numberRange, boolean numberEffects) {
        List<Card> numberCards = new ArrayList<>();
        for (int i = 0; i <= numberRange.maxValue(); i++) {
            int copies = (i == 0) ? 1 : i;
            NumberEffect effect = numberEffects ? effectFor(i) : null;

            if (effect != null) {
                numberCards.add(new NumberCard(i, effect));
                addCopies(numberCards, new NumberCard(i), copies - 1);
            } else {
                addCopies(numberCards, new NumberCard(i), copies);
            }
        }
        return numberCards;
    }

    private static void addCopies(List<Card> deck, Card card, int amount) {
        for (int i = 0; i < amount; i++) {
            deck.add(card);
        }
    }

    private static NumberEffect effectFor(int value) {
        return switch (value) {
            case 0 -> NumberEffect.ZERO_SCORE;
            case 7 -> NumberEffect.RESET_TO_SEVEN;
            case 13 -> NumberEffect.EXTRA_THIRTEEN;
            default -> null;
        };
    }

}
