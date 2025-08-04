package pacman;

import pacman.model.Audio.MusicPlayer;
import pacman.view.Menu;

import java.io.IOException;

public class Start {
    public static void main(String[] args) throws Exception {
        Menu menu = new Menu();
        menu.createMenu();
        MusicPlayer musicPlayer = new MusicPlayer("Music/jam_backingTrack.wav");
        musicPlayer.startMusic();
    }
}
