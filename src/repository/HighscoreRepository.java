package repository;

import model.Highscore;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

public class HighscoreRepository {

    private static final String CSV_FILE = "src/data/highscores.csv";
    private final List<Highscore> highscores;

    public HighscoreRepository() {
        this.highscores = new ArrayList<>();
        loadFromCSV();
    }

    private void loadFromCSV() {
        highscores.clear();
        File file = new File(CSV_FILE);

        if (!file.exists()) {
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            boolean firstLine = true;
            while ((line = br.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                String[] fields = line.split(",", -1);
                if (fields.length < 2) continue;

                String name = fields[0];
                int score;
                try {
                    score = Integer.parseInt(fields[1]);
                }catch  (NumberFormatException e) {
                    continue;
                }
                highscores.add(new Highscore(name, score));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private void saveToCSV() {
        File file = new File(CSV_FILE);
        file.getParentFile().mkdirs();

        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            pw.println("name,score");
            for (Highscore h : highscores) {
                pw.printf("%s,%d%n", h.getName(), h.getScore());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void addHighscore(Highscore h) {
        highscores.add(h);
        saveToCSV();
    }
    public List<Highscore> getHighscores() {
        return highscores.stream()
                .sorted(Comparator.comparingInt(Highscore::getScore).reversed())
                .toList();
    }
}
