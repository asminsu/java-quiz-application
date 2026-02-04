package repository;

import model.Player;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Repository für Highscores.
 * Nutzt PlayerRepository als Basis, daher bleiben alle Scores konsistent.
 */
public class HighscoreRepository {

    private final PlayerRepository playerRepo;

    public HighscoreRepository(PlayerRepository playerRepo) {
        this.playerRepo = playerRepo;
    }

    /**
     * Gibt den Highscore eines Spielers zurück.
     * Falls der Spieler noch keinen Score hat, wird "0" zurückgegeben.
     */
    public String getUserHighscore(String name) {
        Player p = playerRepo.findByName(name);
        if (p == null) return "0"; // kein Spieler
        return String.valueOf(p.getHighScore());
    }

    /**
     * Aktualisiert den Highscore eines Spielers.
     * Neuer Score wird nur gesetzt, wenn er höher ist als der aktuelle.
     */
    public void updateOrAddHighscore(String name, int newScore) {
        playerRepo.updateHighScore(name, newScore);
    }

    /**
     * Liefert alle Highscores sortiert absteigend zurück.
     */
    public List<Player> getHighscores() {
        return playerRepo.getAll().stream()
                .sorted(Comparator.comparingInt(Player::getHighScore).reversed())
                .collect(Collectors.toList());
    }
}











