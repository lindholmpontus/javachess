package com.chess.model.pieces;

import com.chess.model.Board;
import com.chess.model.Piece;
import com.chess.model.PieceColor;
import com.chess.model.PieceType;

public class Pawn extends Piece {

    public Pawn(PieceColor color) {
        super(color, PieceType.PAWN);
    }

    @Override
    public boolean isValidMove(Board board, int startX, int startY, int endX, int endY) {
        int direction = (color == PieceColor.WHITE) ? -1 : 1; 
        
        int diffX = endX - startX;
        int diffY = endY - startY;


        if (diffX == 0) {
            if (diffY == direction) {
                return board.getPiece(endX, endY) == null;
            }
            if (diffY == 2 * direction) {
                int startRow = (color == PieceColor.WHITE) ? 6 : 1;
                if (startY == startRow) {
                    return board.getPiece(endX, endY) == null && board.getPiece(startX, startY + direction) == null;
                }
            }
        }
        else if (Math.abs(diffX) == 1 && diffY == direction) {
            Piece target = board.getPiece(endX, endY);
            return target != null && target.getColor() != color;
        }

        return false;
    }
}
