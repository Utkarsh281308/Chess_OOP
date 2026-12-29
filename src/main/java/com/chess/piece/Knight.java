package com.chess.piece;

public class Knight extends AbstractPiece implements movable {
    public Knight(PieceColor color) {
        super(color);
        this.name = "Knight";
    }

    @Override
    public List<Location> getPossibleMoves(Board board) {
        // Implementation for knight's possible moves
        System.out.println(this.getName() + "->getPossibleMoves");
        return null;
    }

    @Override
    public void makeMove(Square square) {
        // Implementation for making a knight move
        System.out.println(this.getName() + "->makeMove");
    }
}
