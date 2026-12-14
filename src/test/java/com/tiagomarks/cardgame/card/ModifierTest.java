package com.tiagomarks.cardgame.card;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;

class ModifierTest {

    // Um teste parametrizado: corre uma vez por linha do CSV.
    // Colunas: modificador, pontuação inicial, resultado esperado.
    @ParameterizedTest(name = "{0} aplicado a {1} = {2}")
    @CsvSource({
            "PLUS_2,   10, 12",
            "PLUS_4,   10, 14",
            "PLUS_6,   10, 16",
            "PLUS_8,   10, 18",
            "PLUS_10,  10, 20",
            "MINUS_2,  10,  8",
            "MINUS_4,  10,  6",
            "MINUS_6,  10,  4",
            "MINUS_8,  10,  2",
            "MINUS_10,  12,  2",
            "TIMES_2,  10, 20",
            "DIVIDE_2, 10,  5",
    })
    void appliesOperationToScore(Modifier modifier, int score, int expected) {
        assertThat(modifier.applyTo(score)).isEqualTo(expected);
    }

    @Test
    @DisplayName("a pontuação nunca fica abaixo de 0")
    void scoreNeverGoesBelowZero() {
        assertThat(Modifier.MINUS_10.applyTo(9)).isZero();
        assertThat(Modifier.MINUS_4.applyTo(0)).isZero();
    }

    @Test
    @DisplayName("a divisão arredonda para baixo")
    void divisionRoundsDown() {
        assertThat(Modifier.DIVIDE_2.applyTo(7)).isEqualTo(3);
    }

    @ParameterizedTest
    @EnumSource(value = Modifier.class, names = { "MINUS_2", "MINUS_4", "MINUS_6", "MINUS_8", "MINUS_10", "DIVIDE_2" })
    void subtractAndDivideAreNegative(Modifier modifier) {
        assertThat(modifier.isNegative()).isTrue();
    }

    @ParameterizedTest
    @EnumSource(value = Modifier.class, names = { "PLUS_2", "PLUS_4", "PLUS_6", "PLUS_8", "PLUS_10", "TIMES_2" })
    void addAndMultiplyArePositive(Modifier modifier) {
        assertThat(modifier.isNegative()).isFalse();
    }

    @Test
    @DisplayName("existem exatamente 12 modificadores")
    void hasTwelveModifiers() {
        assertThat(Modifier.values()).hasSize(12);
        assertThat(Arrays.stream(Modifier.values()).filter(Modifier::isNegative)).hasSize(6);
    }
}
