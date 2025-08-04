package pacman.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ItemTest {
    private Item item;

    @BeforeEach
    void setUp() {
        item = new Item(7,12, 'a');
    }

    @Test
    void confirmX() {
        int x = item.getX();
        assertEquals(7,x);
    }

    @Test
    void confirmY() {
        int y = item.getY();
        assertEquals(12,y);
    }

    @Test
    void confirmSymbol() {
        char symbol = item.getSymbol();
        assertEquals('a',symbol);
    }
}
