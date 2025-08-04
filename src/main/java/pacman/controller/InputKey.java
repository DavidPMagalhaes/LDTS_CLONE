package pacman.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.terminal.Terminal;

import java.io.IOException;

public class InputKey {
    public static KeyStroke getInputKey(Terminal terminal) throws InterruptedException, IOException {
        KeyStroke inputKey;
        do {
            Thread.sleep(5);
            inputKey = terminal.pollInput();
        } while (inputKey == null);
        return inputKey;
    }
}

