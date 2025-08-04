package pacman.view;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.terminal.Terminal;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import pacman.model.Ghost;
import pacman.model.Item;
import pacman.model.Player;
import pacman.model.Wall;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.*;

public class ViewTest {

    @Test
    void deathGameOverMessageTest() throws IOException {
        Terminal terminal = Mockito.mock(Terminal.class);
        try {
            View.DeathScreen(terminal, 0);
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
        verify(terminal, times(1)).setCursorPosition(anyInt(), anyInt());
        verify(terminal, times(1)).putString(anyString());
    }

    @Test
    void winNewGameMessageTest() {
        Terminal terminal = Mockito.mock(Terminal.class);
        List<Integer> highscoreList = new ArrayList<>();
        highscoreList.add(10);
        highscoreList.add(20);
        highscoreList.add(30);
        highscoreList.add(40);
        try {
            View.WinScreen(terminal, 0, highscoreList);
            verify(terminal).putString("New Game: ENTER");
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test
    void windDisplayScoreTest() {
        Terminal terminal = Mockito.mock(Terminal.class);
        List<Integer> highscoreList = new ArrayList<>();
        highscoreList.add(10);
        highscoreList.add(20);
        highscoreList.add(30);
        highscoreList.add(40);
        try {
            View.WinScreen(terminal, 0, highscoreList);
            verify(terminal).putString("TIME: 0 Seconds");
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test
    void winDisplayBestTest() throws IOException {
        Terminal terminal = Mockito.mock(Terminal.class);
        List<Integer> highscoreList = new ArrayList<>();
        highscoreList.add(10);
        highscoreList.add(20);
        highscoreList.add(30);
        highscoreList.add(40);
        try {
            View.WinScreen(terminal, 0, highscoreList);
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
        verify(terminal, times(1)).setCursorPosition(any());
        verify(terminal, times(1)).putString(anyString());
    }

    @Test
    void drawThingsPlayerTest() throws IOException {
        Terminal terminal = Mockito.mock(Terminal.class);
        Player player = Mockito.mock(Player.class);
        List<Ghost> ghost = new ArrayList<>();
        List<Wall> walls = new ArrayList<>();
        List<Item> item = new ArrayList<>();
        long startTime = 0;
        try {
            View.drawThings(terminal, player, ghost, walls, item, startTime);
        } catch (IOException e) {
            e.printStackTrace();
        }
        verify(terminal).setCursorPosition(anyInt(), anyInt());
        verify(terminal).putCharacter(anyChar());
    }

    @Test
    void drawThingsGhostsTest() {
        Terminal terminal = Mockito.mock(Terminal.class);
        Player player = Mockito.mock(Player.class);
        List<Ghost> ghost = new ArrayList<>();
        List<Wall> walls = new ArrayList<>();
        List<Item> item = new ArrayList<>();
        long startTime = 0;
        Ghost ghost1 = Mockito.mock(Ghost.class);
        ghost.add(ghost1);
        try {
            View.drawThings(terminal, player, ghost, walls, item, startTime);
            verify(terminal).setForegroundColor(any());
            verify(terminal).setCursorPosition(anyInt(), anyInt());
            verify(terminal).putCharacter(anyChar());
            verify(terminal).flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    void drawThingsItemsTest() {
        Terminal terminal = Mockito.mock(Terminal.class);
        Player player = Mockito.mock(Player.class);
        List<Ghost> ghost = new ArrayList<>();
        List<Wall> walls = new ArrayList<>();
        List<Item> item = new ArrayList<>();
        long startTime = 0;
        try {
            View.drawThings(terminal, player, ghost, walls, item, startTime);
            verify(terminal, times(1)).setForegroundColor(any());
            verify(terminal, times(1)).setCursorPosition(anyInt(), anyInt());
            verify(terminal, times(1)).putCharacter(anyChar());
            verify(terminal, times(1)).resetColorAndSGR();
            verify(terminal, times(1)).flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    void drawThingsWallsTest() {
        Terminal terminal = Mockito.mock(Terminal.class);
        Player player = Mockito.mock(Player.class);
        List<Ghost> ghost = new ArrayList<>();
        List<Wall> walls = new ArrayList<>();
        List<Item> item = new ArrayList<>();
        long startTime = 0;
        Wall wall1 = new Wall(1, 1, '#');
        Wall wall2 = new Wall(2, 2, '#');
        Wall wall3 = new Wall(3, 3, '#');
        walls.add(wall1);
        walls.add(wall2);
        walls.add(wall3);
        try {
            View.drawThings(terminal, player, ghost, walls, item, startTime);
            verify(terminal).setForegroundColor(TextColor.ANSI.BLUE);
            verify(terminal).setCursorPosition(1, 1);
            verify(terminal).putCharacter('#');
            verify(terminal).setCursorPosition(2, 2);
            verify(terminal).putCharacter('#');
            verify(terminal).setCursorPosition(3, 3);
            verify(terminal).putCharacter('#');
            verifyNoMoreInteractions(terminal);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
