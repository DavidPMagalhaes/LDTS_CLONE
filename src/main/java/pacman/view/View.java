package pacman.view;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import pacman.game.Game;
import pacman.model.Ghost;
import pacman.model.Item;
import pacman.model.Player;
import pacman.model.Wall;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import static pacman.controller.InputKey.getInputKey;

public abstract class View<T> {
    public Terminal createTerminal() throws IOException {
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory();
        Terminal terminal = terminalFactory.createTerminal();
        terminal.setCursorVisible(false);
        return terminal;
    }

    public static void drawThings(Terminal terminal, Player player, List<Ghost> ghost, List<Wall> walls, List<Item> item, long startTime) throws IOException {
        for (Wall wall : walls) {
            terminal.setForegroundColor(TextColor.ANSI.BLUE);
            terminal.setCursorPosition(wall.getX(), wall.getY());
            terminal.putCharacter(wall.getSymbol());
            terminal.resetColorAndSGR();
        }
        terminal.resetColorAndSGR();
        terminal.setCursorPosition(player.getOldX(), player.getOldY());
        terminal.putCharacter(' ');
        terminal.setForegroundColor(new TextColor.RGB(255, 233, 0));
        terminal.setCursorPosition(player.getX(), player.getY());
        terminal.putCharacter(player.getSymbol());
        terminal.resetColorAndSGR();
        terminal.flush();
        int i=0;
        int[] colors = new int[]{255,0,0,255,184,255,0,255,255,255,184,82,72,204,26};
        for (Ghost monster : ghost) {
            terminal.setForegroundColor(new TextColor.RGB(colors[i], colors[i+1], colors[i+2]));
            terminal.setCursorPosition(monster.getOldX(), monster.getOldY());
            terminal.putCharacter(' ');
            terminal.setCursorPosition(monster.getX(), monster.getY());
            terminal.putCharacter(monster.getSymbol());
            i=i+3;
        }
        terminal.flush();
        for (Item items : item) {
            terminal.setForegroundColor(new TextColor.RGB(255, 6, 0));
            terminal.setCursorPosition(items.getX(), items.getY());
            terminal.putCharacter(items.getSymbol());
            terminal.resetColorAndSGR();
        }
        if (item.size() == 0) {
            terminal.setCursorPosition(terminal.getCursorPosition().withColumn(40).withRow(12));
            terminal.resetColorAndSGR();
            terminal.enableSGR(SGR.BOLD);
            terminal.setForegroundColor(TextColor.ANSI.GREEN);
            terminal.enableSGR(SGR.BLINK);
            terminal.putCharacter('\u2691');
            terminal.resetColorAndSGR();
            terminal.flush();
        }
        terminal.setCursorPosition(terminal.getCursorPosition().withColumn(1).withRow(24));
        String timeCount = "TOTAL TIME: " + Long.toString((System.currentTimeMillis() - startTime) / 1000) + " SEC ";
        terminal.putString(timeCount);
        terminal.setCursorPosition(terminal.getCursorPosition().withColumn(20).withRow(24));
        String itemsStat = "   FRUIT LEFT: " + item.size();
        terminal.putString(itemsStat);
        terminal.resetColorAndSGR();
        terminal.flush();
    }
    public static void WinScreen(Terminal terminal, long startTime, List<Integer> highscoreList) throws IOException, InterruptedException {
        terminal.resetColorAndSGR();
        terminal.enableSGR(SGR.BOLD);
        terminal.setForegroundColor(TextColor.ANSI.GREEN);
        terminal.enableSGR(SGR.BLINK);
        terminal.setCursorPosition(terminal.getCursorPosition().withColumn(35).withRow(9));
        String message1 = "CONGRATULATIONS";
        terminal.putString(message1);
        terminal.setCursorPosition(terminal.getCursorPosition().withColumn(35).withRow(11));
        String message2 = "TIME: " + Long.toString((System.currentTimeMillis() - startTime) / 1000) + " Seconds";
        terminal.putString(message2);
        terminal.resetColorAndSGR();
        terminal.setForegroundColor(TextColor.ANSI.GREEN);
        terminal.enableSGR(SGR.BOLD);
        terminal.setCursorPosition(terminal.getCursorPosition().withColumn(35).withRow(13));
        String message3 = "FASTEST TIMES: ";
        terminal.putString(message3);
        terminal.resetColorAndSGR();
        terminal.setForegroundColor(TextColor.ANSI.GREEN);
        terminal.setCursorPosition(terminal.getCursorPosition().withColumn(40).withRow(14));
        Collections.sort(highscoreList);
        int row = 0, i = 0;
        for (Integer s : highscoreList) {
            String score = Integer.toString(s);
            for (char c : score.toCharArray()) {
                terminal.putCharacter(c);
            }
            row++;
            terminal.putCharacter(' ');
            terminal.putCharacter('S');
            terminal.setCursorPosition(terminal.getCursorPosition().withColumn(40).withRow(14 + row));
            i++;
            if (i==4) {
                break;
            }
        }
        terminal.setForegroundColor(TextColor.ANSI.GREEN);
        terminal.enableSGR(SGR.BOLD);
        terminal.setCursorPosition(terminal.getCursorPosition().withColumn(35).withRow(16+5));
        String message4 = "New Game: ENTER";
        terminal.putString(message4);
        terminal.setForegroundColor(TextColor.ANSI.GREEN);
        terminal.enableSGR(SGR.BOLD);
        terminal.setCursorPosition(terminal.getCursorPosition().withColumn(37).withRow(17+5));
        String message5 = "Exit: ESC";
        terminal.putString(message5);
        terminal.flush();
        terminal.resetColorAndSGR();
        while (true) {
            KeyStroke inputKey = getInputKey(terminal);
            switch (inputKey.getKeyType()) {
                case Enter:
                    Game game = new Game();
                    game.Game(terminal);
                    break;
                case Escape:
                    System.exit(0);
                    break;
                default:
                    break;
            }
        }
    }

    public static void DeathScreen(Terminal terminal, long startTime) throws IOException, InterruptedException {
        terminal.resetColorAndSGR();
        terminal.enableSGR(SGR.BOLD);
        terminal.setForegroundColor(TextColor.ANSI.RED);
        terminal.enableSGR(SGR.BLINK);
        terminal.setCursorPosition(terminal.getCursorPosition().withColumn(33).withRow(12));
        String message1 = "Game Over";
        terminal.putString(message1);
        terminal.resetColorAndSGR();
        terminal.setForegroundColor(TextColor.ANSI.RED);
        terminal.enableSGR(SGR.BLINK);
        terminal.setForegroundColor(TextColor.ANSI.GREEN);
        terminal.enableSGR(SGR.BOLD);
        terminal.setCursorPosition(terminal.getCursorPosition().withColumn(30).withRow(14));
        String message4 = "New Game: ENTER";
        terminal.putString(message4);
        terminal.setForegroundColor(TextColor.ANSI.GREEN);
        terminal.enableSGR(SGR.BOLD);
        terminal.setCursorPosition(terminal.getCursorPosition().withColumn(32).withRow(16));
        String message5 = "Exit: ESC";
        terminal.putString(message5);
        terminal.flush();
        while (true) {
            KeyStroke inputKey = getInputKey(terminal);
            switch (inputKey.getKeyType()) {
                case Enter:
                    Game game = new Game();
                    game.Game(terminal);
                    break;
                case Escape:
                    System.exit(0);
                    break;
                default:
                    break;
            }
        }
    }
}