package pacman.model;

import com.googlecode.lanterna.terminal.Terminal;

import java.io.IOException;
import java.util.List;
import java.util.Random;

import static pacman.model.Wall.wallHit;

public class Ghost {
    private int x, y, oldX, oldY;
    private char symbol;

    public Ghost(int x, int y, char symbol) {
        this.x = x;
        this.y = y;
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

    public void approach(Player player, List<Wall> walls) {
        oldX=x; oldY=y;
        int diffX= this.x - player.getX();
        int diffY= this.y - player.getY();
        if (diffX > diffY) {
            horizontal(diffX, walls);
        } else if (diffX < diffY) {
            vertical(diffY, walls);
        } else {
            diagonal(diffX, diffY, walls);
        }
    }

    private void diagonal(int diffX, int diffY, List<Wall> walls) {
        if (diffX < 0) {
            if (wallHit(x+1, y, walls)) {
                this.x += 1;
            }
        } else {
            if (wallHit(x-1, y, walls)) {
                this.x -= 1;
            }
        }
        if (diffY < 0) {
            if (wallHit(x, y+1, walls)) {
                this.y += 1;
            }
        } else {
            if (wallHit(x, y-1, walls)) {
                this.y -= 1;
            }
        }
    }

    private void vertical(int diffY, List<Wall> walls) {
        if (diffY < 0) {
            if (wallHit(x, y+1, walls)) {
                this.y += 1;
            }
        } else {
            if (wallHit(x, y-1, walls)) {
                this.y -= 1;
            }
        }
    }

    private void horizontal(int diffX, List<Wall> walls) {
        if (diffX < 0) {
            if (wallHit(x+1, y, walls)) {
                this.x += 1;
            }
        } else {
            if (wallHit(x-1, y, walls)) {
                this.x -= 1;
            }
        }
    }

    public void random(Player player, Terminal terminal, List<Wall> walls) throws IOException {
        oldX=x; oldY=y;
        int diffX=this.x-player.getX();
        int diffY = this.y - player.getY();
        Random random = new Random();
        if (diffX < 3 && diffY < 3) {
            approach(player, walls);
        } else {
            int rand = random.nextInt(5);
            switch (rand) {
                case 1:
                    if (wallHit(x+1, y, walls)) {
                        this.x += 1;
                    }
                    break;
                case 2:
                    if (wallHit(x, y+1, walls)) {
                        this.y += 1;
                    }
                    break;
                case 3:
                    if (wallHit(x-1, y, walls)) {
                        this.x -= 1;
                    }
                    break;
                case 4:

                    if (wallHit(x, y-1, walls)) {
                        this.y -= 1;
                    }
                    break;
            }
        }
    }
}