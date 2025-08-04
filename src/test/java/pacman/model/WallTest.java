package pacman.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pacman.game.Create;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class WallTest {
    private List<Wall> wall;
    private Create create = new Create();

    @BeforeEach
    void setUp() {
        wall = new ArrayList<>();
        wall.add(new Wall(7,12, 'a'));
    }

    @Test
    void confirmX() {
        int x = wall.get(0).getX();
        assertEquals(7,x);
    }

    @Test
    void confirmY() {
        int y = wall.get(0).getY();
        assertEquals(12,y);
    }

    @Test
    void confirmSymbol() {
        char symbol = wall.get(0).getSymbol();
        assertEquals('a',symbol);
    }

    @Test
    public void testWallHit() {
        ArrayList walls = new ArrayList();
        Wall wall = new Wall(75, 75, ' ');
        walls.add(wall);
        Wall wall1 = new Wall(45, 45, '!');
        walls.add(wall1);
        Wall wall2 = new Wall(0, 0, '\u00E9');
        walls.add(wall2);
        boolean actual = Wall.wallHit(Integer.MAX_VALUE, 0, walls);
        assertTrue(actual);
    }
}

