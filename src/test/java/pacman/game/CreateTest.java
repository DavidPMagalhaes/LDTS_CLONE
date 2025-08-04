package pacman.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pacman.model.Ghost;
import pacman.model.Item;
import pacman.model.Player;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CreateTest {
    Player player;
    List<Ghost> ghost;
    List<Item> item;
    Create create = new Create();

    @BeforeEach
    public void setup() {
        player = new Player(40,16,'C');
        ghost = new ArrayList<>();
        ghost.add(new Ghost(13, 5, '\u2B2F'));
        ghost.add(new Ghost(56, 9, '\u2B2F'));
        ghost.add(new Ghost(39, 9, '\u2B2F'));
        ghost.add(new Ghost(27, 18, '\u2B2F'));
        ghost.add(new Ghost(52, 21, '\u2B2F'));
        item = new ArrayList<>();
        item.add(new Item(1, 1, '\u229A'));
        item.add(new Item(78, 1, '\u229A'));
        item.add(new Item(1, 21, '\u229A'));
        item.add(new Item(78, 21, '\u229A'));
    }

    @Test
    public void createPlayerTest() {
        Player temp = create.createPlayer();
        assertEquals(player.getX(),temp.getX());
        assertEquals(player.getY(),temp.getY());
        assertEquals(player.getSymbol(),temp.getSymbol());
    }

    @Test
    public void createGhostTest() {
        List<Ghost> temp = create.createGhost();
        for (int i = 0; i<5; i++){
            assertEquals(ghost.get(i).getX(),temp.get(i).getX());
            assertEquals(ghost.get(i).getY(),temp.get(i).getY());
            assertEquals(ghost.get(i).getSymbol(),temp.get(i).getSymbol());
        }
    }

    @Test
    public void createItemsTest() {
        List<Item> temp = create.createItem();
        for (int i = 0; i<4; i++){
            assertEquals(item.get(i).getX(),temp.get(i).getX());
            assertEquals(item.get(i).getY(),temp.get(i).getY());
            assertEquals(item.get(i).getSymbol(),temp.get(i).getSymbol());
        }
    }
}
