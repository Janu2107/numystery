package com.game.util;

import java.util.Scanner;

public class InputValidator {

    public static int getInt(
            Scanner scanner,
            String message) {

        while (true) {

            System.out.print(
                    message);

            if (scanner.hasNextInt()) {

                return scanner.nextInt();
            }

            System.out.println(
                    "Invalid input");

            scanner.next();
        }
    }
}