package pacman.controller;

import pacman.model.Ghost;
import pacman.model.Item;
import pacman.model.Player;

import java.util.List;

public class Check {
    public static boolean checkAlive(Player player, List<Ghost> ghosts) {
        for (Ghost ghost : ghosts) {
            if (ghost.getX() == player.getX() && ghost.getY() == player.getY()) {
                return false;
            }
        }
        return true;
    }
    public static boolean checkWon(List<Item> loots) {
        if (loots.size() == 0) {
            return true;
        }
        return false;
    }
}
