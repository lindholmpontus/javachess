package com.chess;

import com.chess.controller.GameController;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StartScreen startScreen = new StartScreen(() -> {
                GameController controller = new GameController();
                controller.startGame();
            });

            startScreen.setVisible(true);
        });
    }
}
