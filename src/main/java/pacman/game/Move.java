package pacman.game;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.terminal.Terminal;
import pacman.model.Ghost;
import pacman.model.Item;
import pacman.model.Player;
import pacman.model.Wall;

import java.io.IOException;
import java.util.List;

public class Move {
    public static void movePlayer(Player player, KeyStroke keyStroke, List<Wall> wall, List<Item> item)  throws IOException {
        for (int i = 0; i < item.size(); i++) {
            if (player.getX() == item.get(i).getX() && player.getY() == item.get(i).getY()) {
                item.remove(i);
            }
        }
        switch (keyStroke.getKeyType()) {
            case ArrowUp:
                player.up(wall);
                break;
            case ArrowDown:
                player.down(wall);
                break;
            case ArrowLeft:
                player.left(wall);
                break;
            case ArrowRight:
                player.right(wall);
                break;
            case Escape:
                System.exit(0);
                break;
            default:
                break;
        }
    }


    public static void moveGhost(Player player, List<Ghost> ghosts, Terminal terminal, List<Wall> wall) throws IOException {
        for (Ghost ghost : ghosts) {
            ghost.random(player, terminal, wall);
        }
    }


}
