package repository;

import model.Highscore;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class HighscoreRepository {

    private final File file = new File("src/data/highscores.csv");

    public HighscoreRepository() {
        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                try (PrintWriter pw = new PrintWriter(file)) {
                    pw.println("Name,Score");
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    public List<Highscore> getHighscores() {
        List<Highscore> highscores = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            br.readLine();
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;

                String[] parts = line.split(",");
                String name = parts[0];
                int score = Integer.parseInt(parts[1]);
                highscores.add(new Highscore(name, score));
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
        return highscores;
    }

    public void addHighscore(Highscore h) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file, true))) {
            pw.println(h.getName() + "," + h.getScore());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

