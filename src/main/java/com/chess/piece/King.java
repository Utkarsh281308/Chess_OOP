package com.chess.piece;

public class King extends AbstractPiece implements movable {
    public King(PieceColor color) {
        super(color);
        this.name = "King";
    }

    @Override
    public List<Location> getPossibleMoves(Board board) {
        // Implementation for king's possible moves
        System.out.println(this.getName() + "->getPossibleMoves");
        return null;
    }

    @Override
    public void makeMove(Square square) {
        // Implementation for making a king move
        System.out.println(this.getName() + "->makeMove");
    }
}


