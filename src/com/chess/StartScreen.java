package com.chess;

import java.awt.*;
import javax.swing.*;

public class StartScreen extends JFrame {

    public interface StartListener {
        void onStart();
    }

    public StartScreen(StartListener listener) {
        setTitle("Chess");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ----- Main panel -----
        JPanel panel = new JPanel();
        panel.setBackground(new Color(30, 30, 30));  // mörk stil
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        add(panel);

        // ----- Titel -----
        JLabel title = new JLabel("Chess Game");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Serif", Font.BOLD, 46));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setBorder(BorderFactory.createEmptyBorder(40, 0, 20, 0));
        panel.add(title);

        // ----- Start-knapp -----
        JButton startBtn = new JButton("Start Game");
        startBtn.setFont(new Font("SansSerif", Font.BOLD, 24));
        startBtn.setFocusPainted(false);
        startBtn.setBackground(new Color(220, 180, 120));
        startBtn.setForeground(Color.BLACK);
        startBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        startBtn.setPreferredSize(new Dimension(200, 60));
        startBtn.setMaximumSize(new Dimension(200, 60));
        panel.add(startBtn);

        // ----- Event -----
        startBtn.addActionListener(e -> {
            dispose();
            listener.onStart();
        });
    }
}
