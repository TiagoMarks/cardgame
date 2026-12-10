package com.tiagomarks.cardgame.config;

public enum NumberRange {
    ZERO_TO_TWELVE(12),
    ZERO_TO_THIRTEEN(13);

    private final int maxValue;

    NumberRange(int value) {
        this.maxValue = value;
    }

    public int maxValue() {
        return maxValue;
    }
}
