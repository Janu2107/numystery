package com.game.game;

import java.util.Scanner;

import com.game.model.Difficulty;
import com.game.model.Player;
import com.game.service.GuessEvaluator;
import com.game.service.NumberGenerator;

public class Round {

    @SuppressWarnings("resource")
    public void play(Player player,
                     Difficulty difficulty) {

        Scanner scanner =
                new Scanner(System.in);

        NumberGenerator generator =
                new NumberGenerator();

        GuessEvaluator evaluator =
                new GuessEvaluator();

        int target =
                generator.generate(
                        difficulty.getRange());

        int maxAttempts =
                difficulty.getAttempts();

        for (int attempt = 1;
             attempt <= maxAttempts;
             attempt++) {

            System.out.print(
                    "Enter Guess: ");

            int guess =
                    scanner.nextInt();

            String result =
                    evaluator.evaluate(
                            guess,
                            target);

            if ("CORRECT".equals(result)) {

                System.out.println(
                        "Correct!");

                ScoreManager manager =
                        new ScoreManager();

                manager.updateScore(
                        player,
                        difficulty,
                        maxAttempts - attempt);

                return;
            }

            System.out.println(
                    result.equals("HIGH")
                            ? "Too High"
                            : "Too Low");
        }

        System.out.println(
                "Number was: "
                        + target);
    }
}