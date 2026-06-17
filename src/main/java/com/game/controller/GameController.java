package com.game.controller;

import java.util.Scanner;

import com.game.game.Game;
import com.game.service.LeaderboardService;
import com.game.service.StatisticsService;
import com.game.ui.Menu;

public class GameController {

    private final Menu menu = new Menu();

    public void startApplication() {

        boolean running = true;

        while (running) {

            int option = menu.showMainMenu();

            switch (option) {

                case 1:
                    startGame();
                    break;

                case 2:
                    showLeaderboard();
                    break;

                case 3:
                    showStatistics();
                    break;

                case 4:
                    exitApplication();
                    running = false;
                    break;

                default:
                    System.out.println("\nInvalid Option!");
            }
        }
    }

    private void startGame() {

        @SuppressWarnings("resource")
        Scanner scanner = new Scanner(System.in);

        System.out.print("\nEnter Player Name: ");
        String playerName = scanner.nextLine().trim();

        if (playerName.isEmpty()) {

            System.out.println("Player name cannot be empty.");
            return;
        }

        Game game = new Game();
        game.start(playerName);
    }

    private void showLeaderboard() {

        LeaderboardService leaderboardService =
                new LeaderboardService();

        leaderboardService.displayLeaderboard();
    }

    private void showStatistics() {

        StatisticsService statisticsService =
                new StatisticsService();

        statisticsService.showStatistics();
    }

    private void exitApplication() {

        System.out.println();
        System.out.println("==============================");
        System.out.println(" Thank You For Playing!");
        System.out.println("==============================");
    }
}