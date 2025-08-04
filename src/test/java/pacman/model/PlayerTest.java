package pacman.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerTest {
    private Player player;

    @BeforeEach
    void setUp() {
        player = new Player(7,12, 'a');
    }

    @Test
    void confirmX() {
        int x = player.getX();
        assertEquals(7,x);
    }

    @Test
    void confirmY() {
        int y = player.getY();
        assertEquals(12,y);
    }

    @Test
    void confirmSymbol() {
        char symbol = player.getSymbol();
        assertEquals('a',symbol);
    }
}
