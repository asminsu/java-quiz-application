package repository;

import model.Player;

import java.util.ArrayList;
import java.util.List;
import java.io.*;

public class PlayerRepository {

    private final List<Player> players = new ArrayList<>();
    private final File playerFile = new File("src/data/player.csv");
    private final File highscoreFile = new File("src/data/highscores.csv");

    public PlayerRepository() {
        loadFromCSV();
    }

    public List<Player> getAll() {
        return players;
    }

    public void add(Player p) {
        players.add(p);
        saveAll();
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

    public void loadFromCSV() {
        players.clear();

        File source = playerFile.exists() ? playerFile : highscoreFile;
        if (!source.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(source))) {
            br.readLine(); // Header überspringen
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length != 2) continue;
                String name = parts[0];
                int score = Integer.parseInt(parts[1]);
                players.add(new Player(name, score));
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
        if (!playerFile.exists() && source.getName().equals("highscores.csv")) {
            saveAll();
        }
    }

    public void saveAll() {
        saveToCSV(playerFile);
        saveToCSV(highscoreFile);
    }

    public void saveToCSV(File file) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            pw.println("Name,HighScore");
            for (Player p : players) {
                pw.println(p.getName() + "," + p.getHighScore());
            }
        }  catch (IOException e) {
            e.printStackTrace();
        }
    }
}
