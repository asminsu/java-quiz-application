package controller;

import main.MainMenu;
import model.Player;
import repository.PlayerRepository;
import view.ProfileView;

import javax.swing.*;

/**
 * Controller für das Spielerprofil-Panel.
 * Verantwortlich für das Laden, Hinzufügen, Bearbeiten und Löschen von Spielern.
 */
public class ProfileController {

    /** View für die Profilverwaltung */
    private final ProfileView view;

    /** Repository zum Laden und Speichern von Spielern */
    private final PlayerRepository repo;

    /**
     * Konstruktor. Initialisiert die View und lädt die Spieler.
     *
     * @param view ProfileView-Panel
     * @param repo PlayerRepository zum Laden/Speichern der Spieler
     */
    public ProfileController(ProfileView view, PlayerRepository repo) {
        this.view = view;
        this.repo = repo;
        loadPlayers();

        // Buttons mit Aktionen verbinden
        view.getAddButton().addActionListener(_ -> addPlayer());
        view.getEditButton().addActionListener(_ -> editPlayer());
        view.getDeleteButton().addActionListener(_ -> deletePlayer());
    }

    /**
     * Lädt alle Spieler aus dem Repository in die ListView.
     */
    private void loadPlayers() {
        DefaultListModel<Player> model = view.getListModel();
        model.clear();

        for (Player p : repo.getAll()) {
            model.addElement(p);
        }
    }

    /**
     * Fügt einen neuen Spieler hinzu.
     * Name und Highscore werden per InputDialog abgefragt.
     */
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
        repo.add(p); // Speichert automatisch in CSV
        loadPlayers();
    }

    /**
     * Bearbeitet den ausgewählten Spieler.
     * Name und Highscore können geändert werden.
     */
    private void editPlayer() {
        int idx = view.getPlayerList().getSelectedIndex();
        if (idx == -1) return;

        Player p = repo.getAll().get(idx);

        String oldName = p.getName();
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

        // Spieler aktualisieren
        p.setName(newName);
        p.setHighScore(newScore);
        repo.update();

        // MainMenu Buttons ggf. aktualisieren
        if (MainMenu.getCurrentPlayerName().equals(oldName)) {
            MainMenu.setCurrentPlayerName(newName);
            MainMenu.setLastScore(newScore);
            MainMenu.updateHighscoreButton();
        }

        loadPlayers();
    }

    /**
     * Löscht den ausgewählten Spieler.
     */
    private void deletePlayer() {
        int idx = view.getPlayerList().getSelectedIndex();
        if (idx == -1) return;

        repo.remove(idx);
        loadPlayers();
    }
}




