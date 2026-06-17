package com.game.game;

import java.util.Scanner;

import com.game.model.Difficulty;
import com.game.model.Player;
import com.game.service.LeaderboardService;
import com.game.service.StatisticsService;
import com.game.ui.ConsoleFormatter;

public class Game {

    public void start(String playerName) {

        Scanner scanner = new Scanner(System.in);

        Player player = new Player(playerName);

        Difficulty difficulty = selectDifficulty(scanner);

        Round round = new Round();

        round.play(player, difficulty);

        displayResults(player);

        saveGameData(player);
    }

    private Difficulty selectDifficulty(Scanner scanner) {

        ConsoleFormatter.title("SELECT DIFFICULTY");

        System.out.println("1. Easy");
        System.out.println("2. Medium");
        System.out.println("3. Hard");

        int choice;

        while (true) {

            System.out.print("\nChoice: ");

            if (scanner.hasNextInt()) {

                choice = scanner.nextInt();

                if (choice >= 1 && choice <= 3) {
                    break;
                }
            } else {
                scanner.next();
            }

            System.out.println("Invalid choice. Please select 1, 2, or 3.");
        }

        return switch (choice) {
            case 1 -> Difficulty.EASY;
            case 2 -> Difficulty.MEDIUM;
            case 3 -> Difficulty.HARD;
            default -> Difficulty.EASY;
        };
    }

    private void displayResults(Player player) {

        ConsoleFormatter.title("GAME RESULT");

        System.out.println("Player : " + player.getName());
        System.out.println("Score  : " + player.getScore());
    }

    private void saveGameData(Player player) {

        LeaderboardService leaderboardService =
                new LeaderboardService();

        leaderboardService.saveScore(
                player.getName(),
                player.getScore());

        StatisticsService statisticsService =
                new StatisticsService();

        statisticsService.recordGame();
    }
}