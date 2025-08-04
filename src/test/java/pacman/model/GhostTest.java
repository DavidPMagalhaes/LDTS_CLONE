package pacman.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GhostTest {
    private Ghost ghost;

    @BeforeEach
    void setUp() {
        ghost = new Ghost(7,12, 'a');
    }

    @Test
    void confirmX() {
        int x = ghost.getX();
        assertEquals(7,x);
    }

    @Test
    void confirmY() {
        int y = ghost.getY();
        assertEquals(12,y);
    }

    @Test
    void confirmSymbol() {
        char symbol = ghost.getSymbol();
        assertEquals('a',symbol);
    }
}
