package controller;

import model.Highscore;
import repository.HighscoreRepository;

import javax.swing.*;
import java.util.List;

public class HighscoreController {

    private final HighscoreRepository repo;

    public HighscoreController(HighscoreRepository repo) {
        this.repo = repo;
    }

    public void showHighscores(JFrame parent, int lastScore) {
        List<Highscore> highscores = repo.getHighscores();
        StringBuilder sb = new StringBuilder();

        for (Highscore h : highscores) {
            sb.append(h.getName())
                    .append(" - ")
                    .append(h.getScore())
                    .append("\n");
        }

        if (lastScore > 0) {
            sb.append("\nDein aktueller Score: ").append(lastScore);
        }

        JOptionPane.showMessageDialog(
                parent,
                sb.toString(),
                "Highscores",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}

