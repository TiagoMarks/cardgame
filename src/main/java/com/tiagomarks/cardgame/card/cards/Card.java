package com.tiagomarks.cardgame.card.cards;

public sealed interface Card permits NumberCard, ActionCard, ModifierCard {
}
