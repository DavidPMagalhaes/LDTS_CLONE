package pacman.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.terminal.Terminal;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public final class InputKeyTest {
    @Test
    public void testGetInputKey() throws IOException, InterruptedException {
        Terminal terminalMock = mock(Terminal.class);
        KeyStroke keyStrokeMock = mock(KeyStroke.class);
        (when(terminalMock.pollInput())).thenReturn(keyStrokeMock);

        KeyStroke actual = InputKey.getInputKey(terminalMock);
        assertEquals(keyStrokeMock, actual);
    }
}
