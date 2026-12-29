package com.chess.piece;

public class Bishop extends AbstractPiece implements movable {
    public Bishop(PieceColor color) {
        super(color);
        this.name = "Bishop";
    }

    @Override
    public List<Location> getPossibleMoves(Board board, Square square) {
        return null;
    }

    @Override
    public List<Location> getPossibleMoves(Board board) {
        // Implementation for bishop's possible moves
        System.out.println(this.getName() + "->getPossibleMoves");
        return null;
    }

    @Override
    public void makeMove(Square square) {
        // Implementation for making a bishop move
        System.out.println(this.getName() + "->makeMove");
    }
}

