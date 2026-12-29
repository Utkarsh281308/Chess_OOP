package com.chess.piece;
import com.chess.board.*;
import com.chess.common.*;
import com.chess.squares.*;
import java.util.List;

public interface movable {
    List<Location> getPossibleMoves(Board board);
    List<Location> getPossibleMoves(Board board, Square square);
    void makeMove(Square square);

}
