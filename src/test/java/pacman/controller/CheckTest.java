package pacman.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pacman.model.Ghost;
import pacman.model.Item;
import pacman.model.Player;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static pacman.controller.Check.checkAlive;
import static pacman.controller.Check.checkWon;

public class CheckTest {
    List<Ghost> ghosts = new ArrayList<>();
    Ghost ghost;
    Player playerSame;
    Player playerDifferent;
    List<Item> items = new ArrayList<>();
    List<Item> itemsEmpty = new ArrayList<>();
    Item item;

    @BeforeEach
    public void setUp() {
        ghost = new Ghost(7, 12, 'a');
        ghosts.add(ghost);
        playerSame = new Player(7,12,'A');
        playerDifferent = new Player(12,7,'B');
        item = new Item(1,2,'3');
        items.add(item);
        itemsEmpty.add(item);
        itemsEmpty.remove(item);
    }

    @Test
    void checkAliveTrue() {
        assertFalse(checkAlive(playerSame,ghosts));
        assertTrue(checkAlive(playerDifferent,ghosts));
    }

    @Test
    void checkWonTest() {
        assertTrue(checkWon(itemsEmpty));
        assertFalse(checkWon(items));
    }
}
