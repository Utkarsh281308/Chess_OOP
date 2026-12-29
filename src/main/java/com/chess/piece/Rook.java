package com.chess.piece;
public class Rook extends AbstractPiece implements movable {
    public Rook(PieceColor color) {
        super(color);
        this.name = "Rook";
    }

    @Override
    public List<Location> getPossibleMoves(Board board) {
        // Implementation for rook's possible moves
        System.out.println(this.getName() + "->getPossibleMoves");
        return null;
    }

    @Override
    public List<Location> getPossibleMoves(Board board, Square square) {
        return null;
    }

    @Override
    public void makeMove(Square square) {
        // Implementation for making a rook move
        System.out.println(this.getName() + "->makeMove");
    }
}
