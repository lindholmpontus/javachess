package com.chess.view;

import java.awt.*;
import javax.swing.*;

public class ChessFrame extends JFrame {

    private BoardPanel boardPanel;
    private InfoPanel infoPanel;
    private GameOverPanel gameOverPanel;

    public InfoPanel getInfoPanel() {
        return infoPanel;
    }

    public ChessFrame() {
        setTitle("Java Chess");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);
        setSize(800, 600);
        setLocationRelativeTo(null);
    }

    public void setBoardPanel(BoardPanel boardPanel) {
        getContentPane().removeAll();

        this.boardPanel = boardPanel;
        this.infoPanel = new InfoPanel();

        infoPanel.setPreferredSize(new Dimension(200, boardPanel.getPreferredSize().height));

        setLayout(new BorderLayout());
        add(boardPanel, BorderLayout.CENTER);
        add(infoPanel, BorderLayout.EAST);
        pack();
        setLocationRelativeTo(null);
        revalidate();
        repaint();
    }

    public void showGameOver(String message, Runnable onRestart) {
        gameOverPanel = new GameOverPanel(message, onRestart);
        gameOverPanel.setBounds(0, 0, getWidth(), getHeight());
        gameOverPanel.setVisible(true);
        getLayeredPane().add(gameOverPanel, JLayeredPane.POPUP_LAYER);
        repaint();
    }

    public void hideGameOver() {
        if (gameOverPanel != null) {
            getLayeredPane().remove(gameOverPanel);
            gameOverPanel = null;
            repaint();
        }
    }

}
