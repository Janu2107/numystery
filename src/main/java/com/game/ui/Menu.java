package com.game.ui;

import java.util.Scanner;

public class Menu {

    private final Scanner scanner =
            new Scanner(System.in);

    public int showMainMenu() {

        ConsoleFormatter.title(
                "NUMBER GUESSING GAME PRO");

        System.out.println(
                "1. Start Game");

        System.out.println(
                "2. View Leaderboard");

        System.out.println(
                "3. View Statistics");

        System.out.println(
                "4. Exit");

        System.out.print(
                "\nSelect Option: ");

        return scanner.nextInt();
    }
}