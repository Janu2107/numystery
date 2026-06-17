package com.game;

import com.game.controller.GameController;

public class Main {

    public static void main(String[] args) {

        GameController controller =
                new GameController();

        controller.startApplication();
    }
}