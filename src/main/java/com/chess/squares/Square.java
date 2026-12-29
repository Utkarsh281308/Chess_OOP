package com.chess.squares;
import com.chess.common.File;
import com.chess.common.Location;
import com.chess.squares.Square;
import com.chess.squares.SquareColor;

public class Square {
    private final Location location;
    private final SquareColor squareColor;
    private boolean isOccupied;

    public Square(Location location, SquareColor squareColor) {
        this.location = location;
        this.squareColor = squareColor;
        this.isOccupied = false;
    }

    public void reset() {
        this.isOccupied = false;
    }

    public Location getLocation() {
        return location;
    }

    public SquareColor getSquareColor() {
        return squareColor;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }
    @Override
    public String toString() {
        return "Square{" +
                ", squareColor=" + squareColor +
                ", location=" + location +
                ", isOccupied=" + isOccupied +
                '}';
    }
}
