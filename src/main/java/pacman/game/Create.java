package pacman.game;

import pacman.model.Ghost;
import pacman.model.Item;
import pacman.model.Player;
import pacman.model.Wall;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Create {
    public Player createPlayer() {
        return new Player(40, 16, 'C');
    }

    public List<Ghost> createGhost() {
        List<Ghost> ghost = new ArrayList<>();
        ghost.add(new Ghost(13, 5, '\u2B2F'));
        ghost.add(new Ghost(56, 9, '\u2B2F'));
        ghost.add(new Ghost(39, 9, '\u2B2F'));
        ghost.add(new Ghost(27, 18, '\u2B2F'));
        ghost.add(new Ghost(52, 21, '\u2B2F'));
        return ghost;
    }

    public List<Item> createItem() {
        List<Item> item = new ArrayList<>();
        item.add(new Item(1, 1, '\u229A'));
        item.add(new Item(78, 1, '\u229A'));
        item.add(new Item(1, 21, '\u229A'));
        item.add(new Item(78, 21, '\u229A'));
        return item;
    }

    public List<Wall> createWall() {
        String path = "src/main/resources/Map.txt";
        File file = new File(path);
        List<Wall> wall = new ArrayList<>();
        try (Scanner in = new Scanner(file)) {
            int y = 0;
            while (in.hasNextLine()) {
                String line = in.nextLine();

                int x = 0;
                for (char c : line.toCharArray()) {
                    Wall wallObject = new Wall(x, y, c);
                    wall.add(wallObject);
                    x++;
                }
                y++;

            }
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
        return wall;
    }
}
