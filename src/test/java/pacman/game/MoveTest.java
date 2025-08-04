package pacman.game;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.terminal.Terminal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pacman.model.Ghost;
import pacman.model.Item;
import pacman.model.Player;
import pacman.model.Wall;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class MoveTest {

    private KeyStroke keyStroke;
    private List<Wall> walls;

    @BeforeEach
    void setUp() {
        keyStroke = mock(KeyStroke.class);
        walls = new ArrayList<>();
    }

    @Test
    void moveLeftTest() throws IOException {
        Player player = new Player(5, 5, 'P');
        when(keyStroke.getKeyType()).thenReturn(KeyType.ArrowLeft);
        Move.movePlayer(player, keyStroke, walls, new ArrayList<>());
        assertEquals(4, player.getX());
    }

    @Test
    void moveDownTest() throws IOException {
        when(keyStroke.getKeyType()).thenReturn(KeyType.ArrowDown);
        Player player = new Player(1, 1, 'P');
        List<Item> items = new ArrayList<>();
        Move.movePlayer(player, keyStroke, walls, items);
        assertEquals(2, player.getY());
    }

    @Test
    void moveRightTest() throws IOException {
        when(keyStroke.getKeyType()).thenReturn(KeyType.ArrowRight);
        Player player = new Player(1, 1, 'P');
        Move.movePlayer(player, keyStroke, walls, new ArrayList<>());
        assertEquals(2, player.getX());
    }

    @Test
    void moveUpTest() throws IOException {
        when(keyStroke.getKeyType()).thenReturn(KeyType.ArrowUp);
        Player player = new Player(5, 5, 'P');
        Move.movePlayer(player, keyStroke, walls, new ArrayList<>());
        assertEquals(4, player.getY());
    }

    @Test
    void removeItemTest() throws IOException {
        when(keyStroke.getKeyType()).thenReturn(KeyType.ArrowRight);
        Player player = new Player(1, 1, 'a');
        Item item = new Item(1, 1, 'b');
        List<Item> items = new ArrayList<>();
        items.add(item);
        Move.movePlayer(player, keyStroke, walls, items);
        assertEquals(0, items.size());
    }

    @Test
    void moveGhostTest() throws IOException {
        Player player = new Player(1, 1, 'P');
        List<Ghost> ghosts = new ArrayList<>();
        ghosts.add(new Ghost(2, 2, 'G'));
        Terminal terminal = mock(Terminal.class);
        Move.moveGhost(player, ghosts, terminal, walls);
        assertTrue(ghosts.get(0).getX() != 2 || ghosts.get(0).getY() != 2);
    }
}