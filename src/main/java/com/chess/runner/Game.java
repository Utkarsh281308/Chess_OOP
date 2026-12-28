package com.chess.runner;
import com.chess.board.Board;
import com.chess.common.File;
import com.chess.common.Location;
import com.chess.squares.Square;
import com.chess.squares.SquareColor;

public class Game {
    public static void main(String[] args) {
        Board board = new Board();
        board.printBoard();
    }

}
