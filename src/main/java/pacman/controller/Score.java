package pacman.controller;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Score {
    public static List<Integer> initScoreList() {
        String path = "docs/Highscore.txt";
        File file = new File(path);
        List<Integer> list = new ArrayList<>();
        try (Scanner in = new Scanner(file)) {
            while (in.hasNextLine()) {
                String line = in.nextLine();
                list.add(Integer.parseInt(line));
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
        return list;
    }

    public static void initTXT(long startTime) throws IOException {
        final String time = Long.toString((System.currentTimeMillis() - startTime) / 1000);
        try {
            FileWriter write = new FileWriter("docs/Highscore.txt", true);
            BufferedWriter print_line = new BufferedWriter(write);
            Date now = new Date();
            String year = String.valueOf(now.getYear() + 1900);
            print_line.write( now.getDate() + "/" + now.getMonth() + "/" + year + " | " + time);
            print_line.newLine();
            print_line.flush();
            print_line.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}