package com.chess.view;

import java.awt.*;
import javax.swing.*;

public class GameOverPanel extends JPanel {

    private JButton restartButton;

    public GameOverPanel(String message, Runnable onRestart) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setOpaque(false);

        JLabel label = new JLabel(message);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("SansSerif", Font.BOLD, 48));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        restartButton = new JButton("Restart");
        restartButton.setFont(new Font("SansSerif", Font.BOLD, 24));
        restartButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        restartButton.addActionListener(e -> onRestart.run());

        add(Box.createVerticalGlue());
        add(label);
        add(restartButton);
        add(Box.createVerticalGlue());
    }

    @Override
    protected void paintComponent(Graphics g) {
        g.setColor(new Color(0, 0, 0, 180));
        g.fillRect(0, 0, getWidth(), getHeight());
        super.paintComponent(g);
    }
}
