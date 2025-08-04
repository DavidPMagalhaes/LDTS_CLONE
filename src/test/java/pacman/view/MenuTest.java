package pacman.view;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.terminal.Terminal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class MenuTest {

    private Menu menu;
    private Terminal terminal;

    @BeforeEach
    void setUp() {
        terminal = mock(Terminal.class);
        menu = new Menu();
    }

    @Test
    void createMenuEscapeTest() throws Exception {
        when(terminal.pollInput()).thenReturn(new KeyStroke(KeyType.Escape));
        menu.createMenu();
        KeyStroke keyStroke= terminal.pollInput();
        verify(terminal, times(1)).pollInput();
    }

    @Test
    void createMenuDisplayTest() throws Exception {
        when(terminal.getCursorPosition()).thenReturn(new TerminalPosition(5, 3));
        when(terminal.getCursorPosition()).thenReturn(new TerminalPosition(5, 4));
        when(terminal.getCursorPosition()).thenReturn(new TerminalPosition(5, 5));
        when(terminal.getCursorPosition()).thenReturn(new TerminalPosition(5, 6));
        when(terminal.getCursorPosition()).thenReturn(new TerminalPosition(5, 7));
        when(terminal.getCursorPosition()).thenReturn(new TerminalPosition(5, 8));
        when(terminal.getCursorPosition()).thenReturn(new TerminalPosition(30, 17));
        when(terminal.getCursorPosition()).thenReturn(new TerminalPosition(30, 18));
        menu.createMenu();
        verify(terminal, times(1)).setForegroundColor(TextColor.ANSI.YELLOW_BRIGHT);
        verify(terminal, times(1)).setForegroundColor(TextColor.ANSI.YELLOW);
        verify(terminal, times(1)).putString("ENTER: New Game");
        verify(terminal, times(1)).putString(" ESC: Exit Game");

    }
}