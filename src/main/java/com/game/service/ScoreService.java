package com.game.service;

import com.game.model.Player;

public class ScoreService {

    public void addScore(
            Player player,
            int attemptsLeft) {

        player.addScore(
                attemptsLeft * 20);
    }
}