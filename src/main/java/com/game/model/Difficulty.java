package com.game.model;

public enum Difficulty {

    EASY(100, 10, 100),
    MEDIUM(100, 7, 200),
    HARD(100, 5, 300);

    private final int range;
    private final int attempts;
    private final int bonus;

    Difficulty(int range,
               int attempts,
               int bonus) {

        this.range = range;
        this.attempts = attempts;
        this.bonus = bonus;
    }

    public int getRange() {
        return range;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getBonus() {
        return bonus;
    }
}