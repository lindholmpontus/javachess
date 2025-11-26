package com.chess.model;

import java.awt.Point;

public class Game {

    private Board board;
    private PieceColor currentTurn;
    private boolean isGameOver;
    private Piece lastCaptured;
    private PieceColor winner;

    public Game() {
        this.board = new Board();
        this.currentTurn = PieceColor.WHITE;
        this.isGameOver = false;
    }

    public Piece getLastCaptured() {
        return lastCaptured;
    }

    public PieceColor getCurrentPlayer() {
        return currentTurn;
    }

    public Board getBoard() {
        return board;
    }

    public PieceColor getCurrentTurn() {
        return currentTurn;
    }

    public boolean isGameOver() {
        return isGameOver;
    }

    public boolean makeMove(int startX, int startY, int endX, int endY) {
        if (isGameOver) {
            return false;
        }

        Piece piece = board.getPiece(startX, startY);
        if (piece == null || piece.getColor() != currentTurn) {
            return false;
        }


        if (isValidMove(startX, startY, endX, endY)) {

            Piece target = board.getPiece(endX, endY);
            lastCaptured = target;
            board.setPiece(endX, endY, piece);
            board.setPiece(startX, startY, null);
            piece.setHasMoved(true);


            PieceColor opponentColor = (currentTurn == PieceColor.WHITE) ? PieceColor.BLACK : PieceColor.WHITE;


            if (isCheckmate(opponentColor)) {
                isGameOver = true;
                winner = currentTurn;         
                return true;                     

            } else if (isInCheck(opponentColor)) {
                System.out.println("Check!");
            }

            currentTurn = opponentColor;
            return true;
        }

        return false;
    }

    private boolean isValidMove(int startX, int startY, int endX, int endY) {
        Piece piece = board.getPiece(startX, startY);
        if (piece == null) {
            return false;
        }

        if (!piece.isValidMove(board, startX, startY, endX, endY)) {
            return false;
        }


        Piece target = board.getPiece(endX, endY);
        board.setPiece(endX, endY, piece);
        board.setPiece(startX, startY, null);

        boolean inCheck = isInCheck(piece.getColor());


        board.setPiece(startX, startY, piece);
        board.setPiece(endX, endY, target);

        return !inCheck;
    }

    public boolean isInCheck(PieceColor color) {
        Point kingPos = findKing(color);
        if (kingPos == null) {
            return false; 

        }
        return isSquareAttacked(kingPos.x, kingPos.y,
                (color == PieceColor.WHITE) ? PieceColor.BLACK : PieceColor.WHITE);
    }

    private Point findKing(PieceColor color) {
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece p = board.getPiece(x, y);
                if (p != null && p.getType() == PieceType.KING && p.getColor() == color) {
                    return new Point(x, y);
                }
            }
        }
        return null;
    }

    private boolean isSquareAttacked(int x, int y, PieceColor attackerColor) {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Piece p = board.getPiece(i, j);
                if (p != null && p.getColor() == attackerColor) {
                    if (p.isValidMove(board, i, j, x, y)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean isCheckmate(PieceColor color) {
        if (!isInCheck(color)) {
            return false;
        }

        for (int startX = 0; startX < 8; startX++) {
            for (int startY = 0; startY < 8; startY++) {
                Piece p = board.getPiece(startX, startY);
                if (p != null && p.getColor() == color) {
                    for (int endX = 0; endX < 8; endX++) {
                        for (int endY = 0; endY < 8; endY++) {
                            if (isValidMove(startX, startY, endX, endY)) {
                                return false; 
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public PieceColor getWinner() {
        return (currentTurn == PieceColor.WHITE)
                ? PieceColor.WHITE
                : PieceColor.BLACK;
    }

}
