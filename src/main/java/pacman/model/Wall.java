package pacman.model;

import java.util.List;

public class Wall {
    private int x,y;
    private char symbol;

    public Wall(int x, int y, char symbol) {
        this.x=x;
        this.y=y;
        this.symbol = symbol;
    }

    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }

    public char getSymbol() {
        return symbol;
    }

    public static boolean wallHit(int futureX, int futureY, List<Wall> walls) {
        for (Wall wall : walls) {
            if (futureX == wall.getX() && futureY == wall.getY() && wall.getSymbol() != ' ') {
                return false;
            }
        }
        return true;
    }
}