package pacman.model;

public class Item {
    private int x,y;
    private char symbol;
    public Item(int x, int y, char symbol) {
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
}
