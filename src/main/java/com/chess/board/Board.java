package com.chess.board;
import com.chess.common.File;
import com.chess.common.Location;
import com.chess.squares.Square;
import com.chess.squares.SquareColor;

public class Board {
    private static final int BOARD_SIZE = 8;
    Square[][] boardSquares = new Square[BOARD_SIZE][BOARD_SIZE];

    public Board() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            int column = 0;
            SquareColor squareColor = (i % 2 == 0) ? SquareColor.LIGHT : SquareColor.DARK;

            for (File file : File.values()) {
                Square newSquare = new Square(new Location(file, BOARD_SIZE - i), squareColor);
                boardSquares[i][column] = newSquare;
                squareColor = (squareColor == SquareColor.LIGHT) ? SquareColor.DARK : SquareColor.LIGHT;
                column++;
            }
        }
    }
    public void printBoard(){
        for(Square[] row : boardSquares){
            for(Square square : row){
                System.out.print(square);
            }
            System.out.println();
        }
    }

}
