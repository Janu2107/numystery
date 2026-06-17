package com.game;

import com.game.service.GuessEvaluator;

class GuessEvaluatorTest {

    @org.junit.Test
    void shouldReturnCorrect() {

        GuessEvaluator evaluator =
                new GuessEvaluator();

        assertEquals(
                "CORRECT",
                evaluator.evaluate(10, 10));
    }

    private void assertEquals(String string, String evaluate) {
        throw new UnsupportedOperationException("Unimplemented method 'assertEquals'");
    }

    @org.junit.Test
    void shouldReturnHigh() {

        GuessEvaluator evaluator =
                new GuessEvaluator();

        assertEquals(
                "HIGH",
                evaluator.evaluate(20, 10));
    }

    @org.junit.Test
    void shouldReturnLow() {

        GuessEvaluator evaluator =
                new GuessEvaluator();

        assertEquals(
                "LOW",
                evaluator.evaluate(5, 10));
    }
}