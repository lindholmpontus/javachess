package com.chess.model.pieces;

import com.chess.model.Board;
import com.chess.model.Piece;
import com.chess.model.PieceColor;
import com.chess.model.PieceType;

public class Bishop extends Piece {

    public Bishop(PieceColor color) {
        super(color, PieceType.BISHOP);
    }

    @Override
    public boolean isValidMove(Board board, int startX, int startY, int endX, int endY) {
        if (Math.abs(startX - endX) != Math.abs(startY - endY)) {
            return false;
        }

        if (!board.isPathClear(startX, startY, endX, endY)) {
            return false;
        }

        Piece target = board.getPiece(endX, endY);
        if (target != null && target.getColor() == color) {
            return false;
        }

        return true;
    }
}
