package com.chess.piece;
import com.chess.board.*;
import com.chess.common.*;
import com.chess.squares.*;
import java.util.List;
import java.util.Collections;

public class Queen extends AbstractPiece implements movable {

    private movable bishop;
    private movable rook;
    public Queen(PieceColor color) {
        super(color);
        this.name = "Queen";
    }
    public Queen(PieceColor color, movable bishop, movable rook) {
        super(color);
        this.bishop = bishop;
        this.rook = rook;
    }

    @Override
    public List<Location> getPossibleMoves(Board board) {
        // Implementation for queen's possible moves
        List<Location> moveCandidates = Collections.emptyList();
        moveCandidates.addAll(rook.getPossibleMoves(board, this.getCurrentSquare()));
        moveCandidates.addAll(bishop.getPossibleMoves(board, this.getCurrentSquare()));
        return moveCandidates;
    }

    @Override
    public List<Location> getPossibleMoves(Board board, Square square) {
        return null;
    }

    @Override
    public void makeMove(Square square) {
        // Implementation for making a queen move
        Square current = this.getCurrentSquare();
        this.setCurrentSquare(square);
        current.reset();
    }
}


