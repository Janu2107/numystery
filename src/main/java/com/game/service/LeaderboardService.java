package com.game.service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;

public class LeaderboardService {

    public void saveScore(String name,
                          int score) {

        try (FileWriter writer =
                     new FileWriter(
                             "leaderboard.txt",
                             true)) {

            writer.write(
                    name + "," +
                    score + "\n");

        } catch (Exception e) {

            System.out.println(
                    "Unable to save score");
        }
    }

    public void displayLeaderboard() {

    System.out.println();
    System.out.println(
            "===== LEADERBOARD =====");

    try (BufferedReader reader =
                 new BufferedReader(
                         new FileReader(
                                 "leaderboard.txt"))) {

        String line;

        int rank = 1;

        while ((line =
                reader.readLine())
                != null) {

            String[] data =
                    line.split(",");

            System.out.printf(
                    "%d. %-15s %s%n",
                    rank++,
                    data[0],
                    data[1]);
        }

    } catch (Exception e) {

        System.out.println(
                "No leaderboard data found.");
    }

    System.out.println(
            "=======================");
}
}