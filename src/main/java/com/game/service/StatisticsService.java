package com.game.service;

import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class StatisticsService {

    public void recordGame() {

        try {

            File file =
                    new File("statistics.txt");

            int count = 0;

            if (file.exists()) {

                Scanner scanner =
                        new Scanner(file);

                if (scanner.hasNextInt()) {

                    count =
                            scanner.nextInt();
                }

                scanner.close();
            }

            FileWriter writer =
                    new FileWriter(
                            file);

            writer.write(
                    String.valueOf(
                            count + 1));

            writer.close();

        } catch (Exception e) {

            System.out.println(
                    "Unable to save statistics");
        }
    }

    public void showStatistics() {

    try {

        File file = new File("statistics.txt");

        if (!file.exists()) {

            System.out.println("\nNo statistics available.");
            return;
        }

        Scanner scanner = new Scanner(file);

        int gamesPlayed = scanner.nextInt();

        System.out.println();
        System.out.println("===== STATISTICS =====");
        System.out.println("Games Played : " + gamesPlayed);
        System.out.println("======================");

        scanner.close();

    } catch (Exception e) {

        System.out.println("Unable to load statistics.");
    }
}
    
}