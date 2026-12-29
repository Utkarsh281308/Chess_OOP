package com.chess.runner;
import com.chess.board.Board;
import com.chess.common.File;
import com.chess.common.Location;
import com.chess.squares.Square;
import com.chess.squares.SquareColor;
import com.chess.piece.PieceColor;
import com.chess.piece.AbstractPiece;
import com.chess.piece.Pawn;
import com.chess.piece.Queen;


public class Game {
    public static void main(String[] args) {
        PieceColor color = PieceColor.BLACK;
        Pawn pawn = new Pawn(color);
        Queen queen = new Queen(color);
        Game.printPiece(pawn);
        Game.printPiece(queen);
    }

    public static void printPiece(AbstractPiece piece) {
        System.out.println(piece.toString());
    }

}
