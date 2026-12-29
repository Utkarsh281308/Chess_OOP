package com.chess.piece;
import com.chess.board.*;
import com.chess.common.*;
import com.chess.squares.*;
import java.util.List;
import com.chess.piece.*;

public class Pawn extends AbstractPiece implements movable {
    public Pawn(PieceColor color) {
        super(color);
        this.name = "Pawn";
    }

    @Override
    public List<Location> getPossibleMoves(Board board) {
        // Implementation for pawn's possible moves
        System.out.println(this.getName() + "->getPossibleMoves");
        return null;
    }

    @Override
    public void makeMove(Square square) {
        // Implementation for making a pawn move
        System.out.println(this.getName() + "->makeMove");
    }
}

