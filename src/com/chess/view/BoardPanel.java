package com.chess.view;

import com.chess.model.Board;
import com.chess.model.Piece;
import com.chess.model.PieceColor;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.swing.*;

public class BoardPanel extends JPanel {

    private Board board;
    private int tileSize = 60;
    private Point selectedSquare = null;
    private MoveListener moveListener;
    private Map<String, BufferedImage> pieceImages;
    private String turnMessage = null;
    private Timer turnMessageTimer;

    public interface MoveListener {

        void onMove(int startX, int startY, int endX, int endY);
    }

    public BoardPanel(Board board) {
        this.board = board;
        this.setPreferredSize(new Dimension(tileSize * 8, tileSize * 8));
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                handleMouseClick(e.getX(), e.getY());
            }
        });
        loadImages();
    }

    private void loadImages() {
        pieceImages = new HashMap<>();
        String[] colors = {"white", "black"};
        String[] types = {"pawn", "rook", "horse", "bishop", "queen", "king"};

        for (String color : colors) {
            for (String type : types) {
                String fileName = "/pieces_img/" + color + "_" + type + ".png";
                try {
                    BufferedImage img = ImageIO.read(getClass().getResourceAsStream(fileName));
                    String keyType = type.equals("horse") ? "knight" : type;
                    pieceImages.put(color + "_" + keyType, img);
                } catch (IOException | NullPointerException e) {
                    System.err.println("Could not load: " + fileName);
                }
            }
        }
    }

    public void setMoveListener(MoveListener listener) {
        this.moveListener = listener;
    }

    private void handleMouseClick(int x, int y) {
        int col = x / tileSize;
        int row = y / tileSize;

        if (col >= 0 && col < 8 && row >= 0 && row < 8) {
            if (selectedSquare == null) {
                Piece piece = board.getPiece(col, row);
                if (piece != null) {
                    selectedSquare = new Point(col, row);
                    repaint();
                }
            } else {
                if (moveListener != null) {
                    moveListener.onMove(selectedSquare.x, selectedSquare.y, col, row);
                }
                selectedSquare = null;
                repaint();
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {

                // Draw square
                if ((row + col) % 2 == 0) {
                    g.setColor(new Color(240, 217, 181));
                } else {
                    g.setColor(new Color(181, 136, 99));
                }
                g.fillRect(col * tileSize, row * tileSize, tileSize, tileSize);


                if (selectedSquare != null && selectedSquare.x == col && selectedSquare.y == row) {
                    g.setColor(new Color(255, 255, 0, 128));
                    g.fillRect(col * tileSize, row * tileSize, tileSize, tileSize);
                }

  
                Piece piece = board.getPiece(col, row);
                if (piece != null) {
                    drawPiece(g, piece, col, row);
                }
            }
        }

        if (turnMessage != null) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setFont(new Font("SansSerif", Font.BOLD, 36));

            String msg = turnMessage;

            FontMetrics fm = g2.getFontMetrics();
            int textWidth = fm.stringWidth(msg);
            int x = (getWidth() - textWidth) / 2;
            int y = getHeight() / 2;


            g2.setColor(new Color(0, 0, 0, 150));
            g2.drawString(msg, x + 3, y + 3);

            g2.setColor(Color.WHITE);
            g2.drawString(msg, x, y);
        }
    }

    public BufferedImage getPieceImage(String key) {
        return pieceImages.get(key);
    }

    private void drawPiece(Graphics g, Piece piece, int col, int row) {
        String color = (piece.getColor() == PieceColor.WHITE) ? "white" : "black";
        String type = piece.getType().toString().toLowerCase();
        String key = color + "_" + type;

        BufferedImage img = pieceImages.get(key);
        if (img != null) {

            g.drawImage(img, col * tileSize, row * tileSize, tileSize, tileSize, null);
        } else {

            String symbol = getPieceSymbol(piece);
            g.setColor(piece.getColor() == PieceColor.WHITE ? Color.WHITE : Color.BLACK);
            g.setFont(new Font("SansSerif", Font.BOLD, tileSize - 10));
            g.drawString(symbol, col * tileSize + 10, row * tileSize + tileSize - 10);
        }
    }

    private String getPieceSymbol(Piece piece) {
        switch (piece.getType()) {
            case PAWN:
                return "P";
            case ROOK:
                return "R";
            case KNIGHT:
                return "N";
            case BISHOP:
                return "B";
            case QUEEN:
                return "Q";
            case KING:
                return "K";
            default:
                return "?";
        }
    }

    public void showTurnMessage(String message) {
        turnMessage = message;
        if (turnMessageTimer != null && turnMessageTimer.isRunning()) {
            turnMessageTimer.stop();
        }
        turnMessageTimer = new Timer(1500, e -> {
            turnMessage = null;
            repaint();
        });
        turnMessageTimer.setRepeats(false);
        turnMessageTimer.start();

        repaint();
    }

}
