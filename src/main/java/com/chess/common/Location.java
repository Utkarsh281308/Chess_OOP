package com.chess.common;
import com.chess.common.File;
import com.chess.common.Location;
import com.chess.squares.Square;
import com.chess.squares.SquareColor;
import java.util.Objects;
public class Location {
    private final File file;
    private final Integer rank;

    public Location(File file, Integer rank) {
        this.file = file;
        this.rank = rank;
    } 
    public File getFile() {
        return file;
    }
    public Integer getRank() {
        return rank;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Location)) return false;
        Location location = (Location) o;
        return file == location.file &&
        Objects.equals(rank,location.rank);
    }
    
    @Override
    public String toString() {
        return "Location{" +
                "file=" + file +
                ", rank=" + rank +
                '}';
    }

}
