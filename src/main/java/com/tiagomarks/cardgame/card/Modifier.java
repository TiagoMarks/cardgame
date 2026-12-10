package com.tiagomarks.cardgame.card;

public enum Modifier {
    MINUS_2(ModifierType.SUBTRACT, 2),
    MINUS_4(ModifierType.SUBTRACT, 4),
    MINUS_6(ModifierType.SUBTRACT, 6),
    MINUS_8(ModifierType.SUBTRACT, 8),
    MINUS_10(ModifierType.SUBTRACT, 10),
    DIVIDE_2(ModifierType.DIVIDE, 2),
    TIMES_2(ModifierType.MULTIPLY, 2),
    PLUS_2(ModifierType.ADD, 2),
    PLUS_4(ModifierType.ADD, 4),
    PLUS_6(ModifierType.ADD, 6),
    PLUS_8(ModifierType.ADD, 8),
    PLUS_10(ModifierType.ADD, 10);

    private final ModifierType type;
    private final int amount;

    Modifier(ModifierType type, int amount) {
        this.type = type;
        this.amount = amount;
    }

    public int amount() {
        return amount;
    }

    public int applyTo(int score) {
        int result = switch (type) {
            case ADD -> score + amount;
            case SUBTRACT -> score - amount;
            case MULTIPLY -> score * amount;
            case DIVIDE -> score / amount;
        };
        return Math.max(0, result);
    }

    public boolean isNegative() {
        return type == ModifierType.SUBTRACT || type == ModifierType.DIVIDE;
    }

}
