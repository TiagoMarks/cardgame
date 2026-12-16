package com.tiagomarks.cardgame.game;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import com.tiagomarks.cardgame.card.cards.Card;
import com.tiagomarks.cardgame.card.cards.NumberCard;

class PlayerTest {

    private Player player;

    @BeforeEach
    void setUp() {
        player = new Player("Tiago");
    }

    // ---------- construtor ----------

    @Test
    void newPlayerStartsActiveWithEmptyHandAndZeroScore() {
        assertThat(player.getName()).isEqualTo("Tiago");
        assertThat(player.getStatus()).isEqualTo(PlayerStatus.ACTIVE);
        assertThat(player.isActive()).isTrue();
        assertThat(player.getHand().cards()).isEmpty();
        assertThat(player.getTotalScore()).isZero();
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = { " ", "   ", "\t" })
    void nullOrBlankNameIsRejected(String name) {
        assertThatThrownBy(() -> new Player(name)).isInstanceOf(IllegalArgumentException.class);
    }

    // ---------- stop ----------

    @Test
    void activePlayerCanStop() {
        player.stop();
        assertThat(player.getStatus()).isEqualTo(PlayerStatus.STOP);
        assertThat(player.isActive()).isFalse();
    }

    @Test
    void stoppedPlayerCannotStopAgain() {
        player.stop();
        assertThatThrownBy(player::stop).isInstanceOf(IllegalStateException.class);
    }

    @Test
    void bustPlayerCannotStop() {
        player.bust();
        assertThatThrownBy(player::stop).isInstanceOf(IllegalStateException.class);
    }

    // ---------- bust ----------

    @Test
    void activePlayerCanBust() {
        player.bust();
        assertThat(player.getStatus()).isEqualTo(PlayerStatus.BUST);
        assertThat(player.isActive()).isFalse();
    }

    @Test
    void stoppedPlayerCanStillBust() {
        // ex.: JUST_ONE_MORE, STEAL ou SWAP depois de parar
        player.stop();
        player.bust();
        assertThat(player.getStatus()).isEqualTo(PlayerStatus.BUST);
    }

    @Test
    void bustPlayerCannotBustAgain() {
        player.bust();
        assertThatThrownBy(player::bust).isInstanceOf(IllegalStateException.class);
    }

    // ---------- pontuação ----------

    @Test
    void addToScoreAccumulates() {
        player.addToScore(30);
        player.addToScore(12);
        assertThat(player.getTotalScore()).isEqualTo(42);
    }

    @Test
    void addingZeroPointsIsAllowed() {
        player.addToScore(0);
        assertThat(player.getTotalScore()).isZero();
    }

    @Test
    void negativePointsAreRejected() {
        assertThatThrownBy(() -> player.addToScore(-5)).isInstanceOf(IllegalArgumentException.class);
        assertThat(player.getTotalScore()).isZero();
    }

    // ---------- nova ronda ----------

    @Test
    void startNewRoundReturnsCardsEmptiesHandAndReactivates() {
        player.getHand().add(new NumberCard(5));
        player.getHand().add(new NumberCard(9));
        player.bust();

        List<Card> returned = player.startNewRound();

        assertThat(returned).containsExactly(new NumberCard(5), new NumberCard(9));
        assertThat(player.getHand().cards()).isEmpty();
        assertThat(player.getStatus()).isEqualTo(PlayerStatus.ACTIVE);
    }

    @Test
    void startNewRoundKeepsTotalScore() {
        player.addToScore(50);
        player.stop();

        player.startNewRound();

        assertThat(player.getTotalScore()).isEqualTo(50);
    }
}
