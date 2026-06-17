package com.game.service;

import java.util.Random;

public class NumberGenerator {

    private final Random random =
            new Random();

    public int generate(int max) {

        return random.nextInt(max)
                + 1;
    }
}