package com.chess.piece;

public class PieceColor {
    public static final PieceColor WHITE = new PieceColor("White");
    public static final PieceColor BLACK = new PieceColor("Black");

    private final String name;

    private PieceColor(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
