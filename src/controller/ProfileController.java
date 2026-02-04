package controller;

import main.MainMenu;
import model.Player;
import repository.PlayerRepository;
import view.ProfileView;

import javax.swing.*;

public class ProfileController {

    private final ProfileView view;
    private final PlayerRepository repo;

    public ProfileController(ProfileView view, PlayerRepository repo) {
        this.view = view;
        this.repo = repo;
        loadPlayers();

        // Buttons
        view.getAddButton().addActionListener(e -> addPlayer());
        view.getEditButton().addActionListener(e -> editPlayer());
        view.getDeleteButton().addActionListener(e -> deletePlayer());
    }

    private void loadPlayers() {
        DefaultListModel<Player> model = view.getListModel();
        model.clear();

        for (Player p : repo.getAll()) {
            model.addElement(p);
        }
    }

    private void addPlayer() {
        String name = JOptionPane.showInputDialog(view, "Spielername:");
        if (name == null || name.isBlank()) return;

        String scoreStr = JOptionPane.showInputDialog(view, "Highscore:");
        int score;
        try {
            score = Integer.parseInt(scoreStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Ungültige Punktzahl!");
            return;
        }

        Player p = new Player(name, score);
        repo.add(p); // Speichert automatisch in beiden CSV-Dateien
        loadPlayers();
    }

    private void editPlayer() {
        int idx = view.getPlayerList().getSelectedIndex();
        if (idx == -1) return;

        Player p = repo.getAll().get(idx);

        String oldName = p.getName();  // merken
        String newName = JOptionPane.showInputDialog(view, "Neuer Spielername:", oldName);
        if (newName == null || newName.isBlank()) return;

        String scoreStr = JOptionPane.showInputDialog(view, "Neuer Highscore:", p.getHighScore());
        int newScore;
        try {
            newScore = Integer.parseInt(scoreStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Ungültige Punktzahl!");
            return;
        }

        // Spieler updaten
        p.setName(newName);
        p.setHighScore(newScore);
        repo.update(p);

        // MainMenu aktualisieren
        if (MainMenu.getCurrentPlayerName().equals(oldName)) {
            MainMenu.setCurrentPlayerName(newName); // Name aktualisieren
            MainMenu.setLastScore(newScore);        // Highscore aktualisieren
            MainMenu.updateHighscoreButton();       // Button aktualisieren
        }

        loadPlayers();
    }


    private void deletePlayer() {
        int idx = view.getPlayerList().getSelectedIndex();
        if (idx == -1) return;

        repo.remove(idx);
        loadPlayers();
    }
}


