package pacman.model;

import java.util.List;

import static pacman.model.Wall.wallHit;

public class Player{
    private int x,y, oldX, oldY;
    private char symbol;

    public Player(int x, int y, char symbol) {
        this.x=x;
        this.y=y;
        this.symbol = symbol;
        this.oldX = x;
        this.oldY = y;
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

    public int getOldX() {
        return oldX;
    }

    public int getOldY() {
        return oldY;
    }

    public void up(List<Wall> walls) {
        int futureX = x;
        int futureY = y-1;
        if (wallHit(futureX, futureY, walls)) {
            oldX = x;
            oldY = y;
            y--;
        } else {
            oldX = x;
            oldY = y;
        }
    }

    public void down(List<Wall> walls) {
        int futureX = x;
        int futureY = y+1;
        if (wallHit(futureX, futureY, walls)) {
            oldX = x;
            oldY = y;
            y++;
        } else {
            oldX = x;
            oldY = y;
        }
    }

    public void left(List<Wall> walls) {
        int futureX = x - 1;
        int futureY = y;
        if (wallHit(futureX, futureY, walls)) {
            oldX = x;
            oldY = y;
            x--;
        } else {
            oldX = x;
            oldY = y;
        }
    }

    public void right(List<Wall> walls) {
        int futureX = x + 1;
        int futureY = y;
        if (wallHit(futureX, futureY, walls)) {
            oldX = x;
            oldY = y;
            x++;
        } else {
            oldX = x;
            oldY = y;
        }
    }
}
