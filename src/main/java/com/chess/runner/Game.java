package com.chess.runner;
import com.chess.board.*;
import com.chess.piece.*;


public class Game {
    public static void main(String[] args) {
        PieceColor color = PieceColor.BLACK;
        movable pawn = new Pawn(color);
        Queen queen = new Queen(color);
        Game.printPiece(pawn);
        Game.printPiece(queen);
    }

    public static void printPiece(movable piece) {
        piece.getPossibleMoves(null);
    }

}
