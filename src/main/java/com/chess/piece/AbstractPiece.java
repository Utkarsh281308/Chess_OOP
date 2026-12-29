package com.chess.piece;
import com.chess.squares.Square;

public abstract class AbstractPiece {
    protected String name;
    protected PieceColor color;
    protected Square currentSquare;

    public AbstractPiece(PieceColor color) {
        this.color = color;
    }
    public String getName() {
        return name;
    }
    public PieceColor getColor() {
        return color;
    }
    public Square getCurrentSquare() {
        return currentSquare;
    }
    public void setCurrentSquare(Square currentSquare) {
        this.currentSquare = currentSquare;
    }
    @Override
    public String toString() {
        return name + '{' +
                "name='" + name + '\'' +
                ", color=" + color +
                ", currentSquare=" + currentSquare +
                '}';
    }

}
