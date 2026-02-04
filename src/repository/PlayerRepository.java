package repository;

import model.Player;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository für die Verwaltung von Spielerdaten.
 * Synchronisiert automatisch mit player.csv und highscores.csv bei jeder Änderung.
 */
public class PlayerRepository {

    /** Interne Liste aller Spieler */
    private final List<Player> players = new ArrayList<>();

    /** CSV-Datei für Spieler */
    private final File playerFile = new File("src/data/player.csv");

    /**
     * Konstruktor
     * Lädt Spieler beim Start aus der CSV-Datei.
     */
    public PlayerRepository() {
        loadFromCSV();
    }

    /**
     * Sucht einen Spieler anhand des Namens.
     *
     * @param name Name des Spielers
     * @return Player-Objekt oder null, falls nicht gefunden
     */
    public Player findByName(String name) {
        for (Player p : players) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }

    /**
     * Fügt einen neuen Spieler hinzu.
     * Speichert automatisch in die CSV-Dateien.
     *
     * @param p Spieler-Objekt
     */
    public void add(Player p) {
        players.add(p);
        saveToCSV();
        syncHighscoresCSV();
    }

    /**
     * Aktualisiert alle Spieler in der CSV-Datei.
     */
    public void update() {
        saveToCSV();
        syncHighscoresCSV();
    }

    /**
     * Synchronisiert die Highscores-Datei mit der aktuellen Spielerliste.
     * Setzt Highscores aller Spieler in highscores.csv.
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

    /**
     * Aktualisiert den Highscore eines Spielers.
     * Wenn Spieler nicht existiert, wird er neu angelegt.
     * Score wird nur erhöht, falls neuer Score größer ist.
     *
     * @param name Name des Spielers
     * @param newScore Neuer Score
     */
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

    /**
     * Lädt Spieler aus der CSV-Datei.
     * Falls Datei nicht existiert, wird sie erstellt.
     */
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
            br.readLine(); // Header überspringen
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

    /**
     * Speichert alle Spieler in der CSV-Datei.
     */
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

    /**
     * Gibt alle Spieler zurück.
     *
     * @return Liste aller Spieler
     */
    public List<Player> getAll() {
        return players;
    }

    /**
     * Entfernt einen Spieler anhand des Indexes.
     * Aktualisiert die CSV-Dateien.
     *
     * @param index Index des Spielers in der Liste
     */
    public void remove(int index) {
        players.remove(index);
        saveToCSV();
        syncHighscoresCSV();
    }
}










