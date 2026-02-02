package repository;

import model.Highscore;
import model.Player;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Repository für die Verwaltung von Highscores.
 * Speichert Highscores in einer CSV-Datei und synchronisiert automatisch mit player.csv.
 */

 public class HighscoreRepository {

    private final File file = new File("src/data/highscores.csv");
    private final File playerFile = new File("src/data/player.csv");
    private final List<Highscore> highscores;

    public HighscoreRepository() {
        this.highscores = new ArrayList<>();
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
        loadFromCSV();
    }

    private void loadFromCSV() {
        highscores.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            br.readLine(); // Header überspringen
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;

                String[] parts = line.split(",");
                if (parts.length < 2) continue;
                String name = parts[0];
                int score = Integer.parseInt(parts[1]);
                highscores.add(new Highscore(name, score));
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
    }

    private void saveToCSV() {
        // Highscores speichern
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            pw.println("Name,Score");
            for (Highscore h : highscores) {
                pw.println(h.getName() + "," + h.getScore());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Auch Player CSV synchronisieren
        saveToPlayerCSV();
    }

    private void saveToPlayerCSV() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(playerFile))) {
            pw.println("Name,HighScore");
            for (Highscore h : highscores) {
                pw.println(h.getName() + "," + h.getScore());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Highscore findByName(String name) {
        return highscores.stream()
                .filter(hs -> hs.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public void updateOrAddHighscore(String name, int newScore) {
        Highscore existing = findByName(name);
        if (existing != null) {
            // Nur aktualisieren wenn neuer Score höher ist
            if (newScore > existing.getScore()) {
                existing.setScore(newScore);
                saveToCSV();
            }
        } else {
            highscores.add(new Highscore(name, newScore));
            saveToCSV();
        }
    }

    public void addHighscore(Highscore h) {
        highscores.add(h);
        saveToCSV();
    }

    /**
     * Gibt alle Highscores sortiert nach Punktzahl (absteigend) zurück.
     */
    public List<Highscore> getHighscores() {
        return highscores.stream()
                .sorted(Comparator.comparingInt(Highscore::getScore).reversed())
                .toList();
    }
}
