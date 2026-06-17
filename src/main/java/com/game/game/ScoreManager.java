package com.game.game;

import com.game.model.Difficulty;
import com.game.model.Player;

public class ScoreManager {

    public void updateScore(Player player,
                            Difficulty difficulty,
                            int attemptsLeft) {

        int score =
                difficulty.getBonus()
                        + (attemptsLeft * 20);

        player.addScore(score);
    }
}