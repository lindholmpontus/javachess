package com.chess.view;

import java.awt.*;
import java.awt.image.BufferedImage;
import javax.swing.*;

public class InfoPanel extends JPanel {

    private JLabel turnLabel;

    private JPanel whiteCapturesPanel;
    private JPanel blackCapturesPanel;

    public InfoPanel() {
        setPreferredSize(new Dimension(200, 600));
        setBackground(new Color(40, 40, 40));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));


        turnLabel = new JLabel("White's turn");
        turnLabel.setForeground(Color.WHITE);
        turnLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        turnLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        turnLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(turnLabel);


        JLabel whiteTitle = makeSectionTitle("White captures:");
        add(whiteTitle);

        whiteCapturesPanel = makeCapturePanel();
        add(whiteCapturesPanel);


        JLabel blackTitle = makeSectionTitle("Black captures:");
        add(blackTitle);

        blackCapturesPanel = makeCapturePanel();
        add(blackCapturesPanel);

        add(Box.createVerticalGlue());
    }

    private JLabel makeSectionTitle(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.LIGHT_GRAY);
        label.setFont(new Font("SansSerif", Font.BOLD, 16));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setBorder(BorderFactory.createEmptyBorder(20, 0, 5, 0));
        return label;
    }

    private JPanel makeCapturePanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        panel.setBackground(new Color(40, 40, 40));
        return panel;
    }

    public void updateTurn(String turnText) {
        turnLabel.setText(turnText);
    }

    public void addCapturedPieceImage(BufferedImage img, boolean capturedByWhite) {
        Image scaled = img.getScaledInstance(32, 32, Image.SCALE_SMOOTH);
        JLabel pieceLabel = new JLabel(new ImageIcon(scaled));

        if (capturedByWhite) {
            whiteCapturesPanel.add(pieceLabel);
            whiteCapturesPanel.revalidate();
            whiteCapturesPanel.repaint();
        } else {
            blackCapturesPanel.add(pieceLabel);
            blackCapturesPanel.revalidate();
            blackCapturesPanel.repaint();
        }
    }
}
