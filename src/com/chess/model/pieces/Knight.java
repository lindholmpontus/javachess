package com.chess.model.pieces;

import com.chess.model.Board;
import com.chess.model.Piece;
import com.chess.model.PieceColor;
import com.chess.model.PieceType;

public class Knight extends Piece {

    public Knight(PieceColor color) {
        super(color, PieceType.KNIGHT);
    }

    @Override
    public boolean isValidMove(Board board, int startX, int startY, int endX, int endY) {
        int diffX = Math.abs(endX - startX);
        int diffY = Math.abs(endY - startY);

        if (!((diffX == 1 && diffY == 2) || (diffX == 2 && diffY == 1))) {
            return false;
        }

        Piece target = board.getPiece(endX, endY);
        if (target != null && target.getColor() == color) {
            return false;
        }

        return true;
    }
}
