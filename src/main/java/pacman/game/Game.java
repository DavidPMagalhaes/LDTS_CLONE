package pacman.game;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.terminal.Terminal;
import pacman.controller.Check;
import pacman.controller.InputKey;
import pacman.controller.Score;
import pacman.model.Ghost;
import pacman.model.Item;
import pacman.model.Player;
import pacman.model.Wall;
import pacman.view.View;

import java.io.IOException;
import java.util.List;

public class Game <T> {
    View view = new View() {
        @Override
        public Terminal createTerminal() throws IOException {
            return super.createTerminal();
        }
    };
    Create create = new Create();
    Move move = new Move();
    Check check = new Check();
    InputKey inputKey = new InputKey();
    Score score = new Score();
    public void Game(Terminal terminal) throws IOException, InterruptedException {
        List<Wall> walls = create.createWall();
        Player player = create.createPlayer();
        List<Ghost> ghosts = create.createGhost();
        List<Item> items = create.createItem();
        long startTime = System.currentTimeMillis();
        view.drawThings(terminal,player,ghosts,walls, items, startTime);
        boolean win = false;
        while (check.checkAlive(player,ghosts) && !win) {
            KeyStroke keyStroke = inputKey.getInputKey(terminal);
            move.movePlayer(player, keyStroke, walls, items);
            move.moveGhost(player, ghosts, terminal, walls);
            view.drawThings(terminal,player,ghosts,walls, items, startTime);
            win=false;
            if (check.checkWon(items) && player.getX()==40 && player.getY()==12) {
                win=true;
            }
        }
        if (check.checkAlive(player, ghosts)) {
            score.initTXT(startTime);
            List<Integer> scoreList = score.initScoreList();
            view.WinScreen(terminal, startTime, scoreList);
        } else {
            view.DeathScreen(terminal, startTime);
        }
    }
}
