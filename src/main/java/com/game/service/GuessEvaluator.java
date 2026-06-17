package com.game.service;

public class GuessEvaluator {

    public String evaluate(
            int guess,
            int target) {

        if (guess == target)
            return "CORRECT";

        return guess > target
                ? "HIGH"
                : "LOW";
    }
}