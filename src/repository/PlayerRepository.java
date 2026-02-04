package repository;

import model.Player;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
/**
 * Repository für die Verwaltung von Spielerdaten.
 * Synchronisiert automatisch mit highscores.csv bei jeder Änderung.
 */
public class PlayerRepository {

    private final List<Player> players = new ArrayList<>();
    private final File playerFile = new File("src/data/player.csv");

    public PlayerRepository() {
        loadFromCSV();
    }

    public Player findByName(String name) {
        for (Player p : players) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }

    public void add(Player p) {
        players.add(p);
        saveToCSV();
        syncHighscoresCSV();
    }

    public void update(Player p) {
        saveToCSV();
        syncHighscoresCSV();
    }

    /**
     * Aktualisiert den Highscore eines Spielers.
     * Erstellt einen neuen Spieler falls nicht vorhanden.
     * Score wird nur erhöht, wenn newScore > aktueller Highscore.
     */
    private void syncHighscoresCSV() {
        File highscoreFile = new File("src/data/highscores.csv");

        try (PrintWriter pw = new PrintWriter(new FileWriter(highscoreFile))) {
            pw.println("Name,Score");
            for (Player p : players) {
                pw.println(p.getName() + "," + p.getHighScore());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void updateHighScore(String name, int newScore) {
        Player p = findByName(name);
        if (p == null) {
            p = new Player(name, newScore);
            players.add(p);
        } else {
            if (newScore > p.getHighScore()) {
                p.setHighScore(newScore);
            }
        }
        saveToCSV();
        syncHighscoresCSV();
    }

    private void loadFromCSV() {
        players.clear();

        if (!playerFile.exists()) {
            try {
                playerFile.getParentFile().mkdirs();
                try (PrintWriter pw = new PrintWriter(playerFile)) {
                    pw.println("Name,HighScore");
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(playerFile))) {
            br.readLine(); // Header
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] parts = line.split(",");
                players.add(new Player(parts[0], Integer.parseInt(parts[1])));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void saveToCSV() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(playerFile))) {
            pw.println("Name,HighScore");
            for (Player p : players) {
                pw.println(p.getName() + "," + p.getHighScore());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Player> getAll() {
        return players;
    }

    public void remove(int index) {
        players.remove(index);
        saveToCSV();
        syncHighscoresCSV();
    }
}









