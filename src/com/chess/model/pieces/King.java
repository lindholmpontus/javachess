package com.chess.model.pieces;

import com.chess.model.Board;
import com.chess.model.Piece;
import com.chess.model.PieceColor;
import com.chess.model.PieceType;

public class King extends Piece {

    public King(PieceColor color) {
        super(color, PieceType.KING);
    }

    @Override
    public boolean isValidMove(Board board, int startX, int startY, int endX, int endY) {
        int diffX = Math.abs(endX - startX);
        int diffY = Math.abs(endY - startY);

        if (diffX > 1 || diffY > 1) {
            return false;
        }
        
        if (diffX == 0 && diffY == 0) {
            return false;
        }

        Piece target = board.getPiece(endX, endY);
        if (target != null && target.getColor() == color) {
            return false;
        }

        return true;
    }
}
