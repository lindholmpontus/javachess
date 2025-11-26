package com.chess.controller;

import com.chess.model.Game;
import com.chess.model.Piece;
import com.chess.model.PieceColor;
import com.chess.view.BoardPanel;
import com.chess.view.ChessFrame;
import com.chess.view.InfoPanel;
import java.awt.image.BufferedImage;

public class GameController implements BoardPanel.MoveListener {

    private Game game;
    private ChessFrame frame;
    private BoardPanel boardPanel;
    private InfoPanel infoPanel;

    public GameController() {
        this.game = new Game();
        this.boardPanel = new BoardPanel(game.getBoard());
        this.boardPanel.setMoveListener(this);

        this.frame = new ChessFrame();
        this.frame.setBoardPanel(boardPanel);
        this.infoPanel = frame.getInfoPanel();
    }

    public void startGame() {
        frame.setVisible(true);
        infoPanel.updateTurn("White's turn");
    }

    @Override
    public void onMove(int startX, int startY, int endX, int endY) {
        if (game.makeMove(startX, startY, endX, endY)) {
            boardPanel.repaint();
            Piece captured = game.getLastCaptured();
            if (captured != null) {
                String color = (captured.getColor() == PieceColor.WHITE) ? "white" : "black";
                String type = captured.getType().toString().toLowerCase();
                String key = color + "_" + type;

                BufferedImage img = boardPanel.getPieceImage(key);

                boolean capturedByWhite = (captured.getColor() == PieceColor.BLACK);

                infoPanel.addCapturedPieceImage(img, capturedByWhite);
            }
            if (game.getCurrentTurn() == PieceColor.WHITE) {
                infoPanel.updateTurn("White's turn");
            } else {
                infoPanel.updateTurn("Black's turn");
            }
            if (game.isGameOver()) {
                String winner = (game.getCurrentTurn() == PieceColor.WHITE)
                        ? "White wins!"
                        : "Black wins!";

                frame.showGameOver(winner, this::restartGame);
            }

        }

    }

    public void restartGame() {
        frame.hideGameOver();
        this.game = new Game();
        BoardPanel newBoardPanel = new BoardPanel(game.getBoard());
        newBoardPanel.setMoveListener(this);
        frame.setBoardPanel(newBoardPanel);
        this.boardPanel = newBoardPanel;
        this.infoPanel = frame.getInfoPanel();
        infoPanel.updateTurn("White's turn");
        frame.revalidate();
        frame.repaint();
    }

}
