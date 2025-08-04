package pacman.view;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.terminal.Terminal;
import pacman.game.Game;

import java.io.IOException;

import static pacman.controller.InputKey.getInputKey;

public class Menu {
    View view = new View() {
        @Override
        public Terminal createTerminal() throws IOException {
            return super.createTerminal();
        }
    };
    public void createMenu() throws Exception {
        Terminal terminal = view.createTerminal();
        terminal.setForegroundColor(TextColor.ANSI.YELLOW_BRIGHT);
        terminal.setCursorPosition(terminal.getCursorPosition().withColumn(5).withRow(3));
        String l1 = ".______      ___       ______        .___  ___.      ___      .__   __.";
        String l2 = "|   _  \\    /   \\     /      |       |   \\/   |     /   \\     |  \\ |  |";
        String l3 = "|  |_)  |  /  ^  \\   |  ,----' ______|  \\  /  |    /  ^  \\    |   \\|  |";
        String l4 = "|   ___/  /  /_\\  \\  |  |     |______|  |\\/|  |   /  /_\\  \\   |  . `  |";
        String l5 = "|  |     /  _____  \\ |  `----.       |  |  |  |  /  _____  \\  |  |\\   | ";
        String l6 = "| _|    /__/     \\__\\ \\______|       |__|  |__| /__/     \\__\\ |__| \\__| ";
        terminal.putString(l1);
        terminal.setCursorPosition(terminal.getCursorPosition().withColumn(5).withRow(4));
        terminal.putString(l2);
        terminal.setCursorPosition(terminal.getCursorPosition().withColumn(5).withRow(5));
        terminal.putString(l3);
        terminal.setCursorPosition(terminal.getCursorPosition().withColumn(5).withRow(6));
        terminal.putString(l4);
        terminal.setCursorPosition(terminal.getCursorPosition().withColumn(5).withRow(7));
        terminal.putString(l5);
        terminal.setCursorPosition(terminal.getCursorPosition().withColumn(5).withRow(8));
        terminal.putString(l6);
        terminal.setCursorPosition(terminal.getCursorPosition().withColumn(30).withRow(17));
        terminal.setForegroundColor(TextColor.ANSI.YELLOW);
        String c1 = "ENTER: New Game";
        terminal.putString(c1);
        terminal.setCursorPosition(terminal.getCursorPosition().withColumn(30).withRow(18));
        String c2 = " ESC: Exit Game";
        terminal.putString(c2);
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
