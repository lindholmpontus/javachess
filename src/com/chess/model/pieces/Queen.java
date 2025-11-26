package com.chess.model.pieces;

import com.chess.model.Board;
import com.chess.model.Piece;
import com.chess.model.PieceColor;
import com.chess.model.PieceType;

public class Queen extends Piece {

    public Queen(PieceColor color) {
        super(color, PieceType.QUEEN);
    }

    @Override
    public boolean isValidMove(Board board, int startX, int startY, int endX, int endY) {
        boolean isDiagonal = Math.abs(startX - endX) == Math.abs(startY - endY);
        boolean isStraight = (startX == endX) || (startY == endY);

        if (!isDiagonal && !isStraight) {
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
