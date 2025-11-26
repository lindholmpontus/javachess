package com.chess.model;

public abstract class Piece {
    protected PieceColor color;
    protected PieceType type;
    protected boolean hasMoved;

    public Piece(PieceColor color, PieceType type) {
        this.color = color;
        this.type = type;
        this.hasMoved = false;
    }

    public PieceColor getColor() {
        return color;
    }

    public PieceType getType() {
        return type;
    }

    public boolean hasMoved() {
        return hasMoved;
    }

    public void setHasMoved(boolean hasMoved) {
        this.hasMoved = hasMoved;
    }

    public abstract boolean isValidMove(Board board, int startX, int startY, int endX, int endY);
}
