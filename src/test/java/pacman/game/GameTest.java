package pacman.game;

import com.googlecode.lanterna.terminal.Terminal;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

public final class GameTest { // All tests fail because of setCursorPosition

    @Test
    void gameWhenPlayerIsDeadThenDrawDeathScreen() throws IOException, InterruptedException {
        Terminal terminal = mock(Terminal.class);
        Game game = new Game();
        game.Game(terminal);
        verify(terminal).setCursorPosition(anyInt(), anyInt());
    }

    @Test
    public void testGame_CreateCreateWall() throws IOException, InterruptedException {
        Game game = new Game();
        game.create = new Create();
        Terminal terminalMock = mock(Terminal.class);
        game.Game(terminalMock);
    }

    @Test
    public void testGame1() {
        Game game = new Game();
        Create create = new Create();
        game.create = create;
        Terminal terminalMock = mock(Terminal.class);
    }
}
