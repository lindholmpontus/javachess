package com.chess.model;

import com.chess.model.pieces.*;

public class Board {
    private Piece[][] grid;

    public Board() {
        grid = new Piece[8][8];
        resetBoard();
    }

    public void resetBoard() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                grid[i][j] = null;
            }
        }

        for (int i = 0; i < 8; i++) {
            grid[i][6] = new Pawn(PieceColor.WHITE);
            grid[i][1] = new Pawn(PieceColor.BLACK);
        }


        grid[0][7] = new Rook(PieceColor.WHITE);
        grid[7][7] = new Rook(PieceColor.WHITE);
        grid[0][0] = new Rook(PieceColor.BLACK);
        grid[7][0] = new Rook(PieceColor.BLACK);

        grid[1][7] = new Knight(PieceColor.WHITE);
        grid[6][7] = new Knight(PieceColor.WHITE);
        grid[1][0] = new Knight(PieceColor.BLACK);
        grid[6][0] = new Knight(PieceColor.BLACK);

        grid[2][7] = new Bishop(PieceColor.WHITE);
        grid[5][7] = new Bishop(PieceColor.WHITE);
        grid[2][0] = new Bishop(PieceColor.BLACK);
        grid[5][0] = new Bishop(PieceColor.BLACK);

        grid[3][7] = new Queen(PieceColor.WHITE);
        grid[3][0] = new Queen(PieceColor.BLACK);

        grid[4][7] = new King(PieceColor.WHITE);
        grid[4][0] = new King(PieceColor.BLACK);
    }

    public Piece getPiece(int x, int y) {
        if (x < 0 || x >= 8 || y < 0 || y >= 8) {
            return null;
        }
        return grid[x][y];
    }

    public void setPiece(int x, int y, Piece piece) {
        if (x >= 0 && x < 8 && y >= 0 && y < 8) {
            grid[x][y] = piece;
        }
    }
    
    public boolean isPathClear(int startX, int startY, int endX, int endY) {
        int diffX = endX - startX;
        int diffY = endY - startY;
        
        int stepX = Integer.compare(diffX, 0);
        int stepY = Integer.compare(diffY, 0);
        
        int currentX = startX + stepX;
        int currentY = startY + stepY;
        
        while (currentX != endX || currentY != endY) {
            if (getPiece(currentX, currentY) != null) {
                return false;
            }
            currentX += stepX;
            currentY += stepY;
        }
        
        return true;
    }
}
