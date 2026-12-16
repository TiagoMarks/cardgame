package com.tiagomarks.cardgame.game;

import java.util.List;

import com.tiagomarks.cardgame.card.cards.Card;

public class Player {

    private PlayerStatus status = PlayerStatus.ACTIVE;
    private final String name;
    private final Hand hand;
    private int totalScore = 0;

    public Player(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("The player needs a name");
        }
        this.hand = new Hand();
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Hand getHand() {
        return hand;
    }

    public PlayerStatus getStatus() {
        return status;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public boolean isActive() {
        return status == PlayerStatus.ACTIVE;
    }

    public void bust() {
        if (status == PlayerStatus.BUST) {
            throw new IllegalStateException("Player is already:" + status);
        }
        status = PlayerStatus.BUST;
    }

    public void stop() {
        if (status != PlayerStatus.ACTIVE) {
            throw new IllegalStateException("only active players can stop, this player is:" + status);
        }
        status = PlayerStatus.STOP;
    }

    public void addToScore(int points) {
        if (points < 0)
            throw new IllegalArgumentException("the point need to be positive");
        totalScore += points;
    }

    public List<Card> startNewRound() {
        status = PlayerStatus.ACTIVE;
        return hand.clear();
    }
}
