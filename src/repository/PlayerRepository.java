package repository;

import model.Player;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PlayerRepository {

    private final List<Player> players = new ArrayList<>();
    private final File playerFile = new File("src/data/player.csv");
    private final File highscoreFile = new File("src/data/highscores.csv");

    public PlayerRepository() {
        loadFromCSV();
    }

    public Player findByName(String name) {
        for (Player player : players) {
            if (player.getName().equalsIgnoreCase(name)) {
                return player;
            }
        }
        return null;
    }

    public List<Player> getAll() {
        return players;
    }

    public void add(Player p) {
        players.add(p);
        saveAll(); // speichert jetzt beide Dateien
    }

    public void remove(int index) {
        players.remove(index);
        saveAll();
    }

    public void update(int index, String newName, int newScore) {
        Player p = players.get(index);
        p.setName(newName);
        p.setHighScore(newScore);
        saveAll();
    }

    // --- CSV laden nur aus player.csv ---
    public void loadFromCSV() {
        players.clear();

        if (!playerFile.exists()) {
            try {
                playerFile.getParentFile().mkdirs();
                playerFile.createNewFile();
                // Header schreiben, falls Datei neu ist
                try (PrintWriter pw = new PrintWriter(playerFile)) {
                    pw.println("Name,HighScore");
                }
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }
        }

        try (BufferedReader br = new BufferedReader(new FileReader(playerFile))) {
            br.readLine(); // Header überspringen
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] parts = line.split(",");
                if (parts.length != 2) continue;
                String name = parts[0];
                int score = Integer.parseInt(parts[1]);
                players.add(new Player(name, score));
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
    }

    // --- Alles speichern (public) ---
    public void saveAll() {
        saveToCSV(playerFile);     // Primärdatei
        saveToCSV(highscoreFile);  // Highscore-Datei
    }

    // --- private Methode für CSV schreiben ---
    private void saveToCSV(File file) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            pw.println("Name,HighScore");
            for (Player p : players) {
                pw.println(p.getName() + "," + p.getHighScore());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}




