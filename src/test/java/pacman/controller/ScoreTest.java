package pacman.controller;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ScoreTest {

    @Test
    void initScoreListTest() {
        Score score = new Score();
        List<Integer> list = score.initScoreList();
        assertEquals(ArrayList.class, list.getClass());
    }
}
