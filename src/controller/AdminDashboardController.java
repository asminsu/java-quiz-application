package controller;

import repository.PlayerRepository;
import repository.QuestionRepository;
import view.AdminDashboardView;
import view.ProfileView;
import view.AdminView;

import javax.swing.*;

/**
 * Controller für das Admin-Dashboard.
 * Steuert die Navigation zwischen Hauptmenü, Profilverwaltung und Fragenverwaltung.
 */
public class AdminDashboardController {

    /** Das Hauptframe der Anwendung */
    private final JFrame frame;

    /** Das Panel des Hauptmenüs, zu dem zurück navigiert wird */
    private final JComponent mainMenuPanel;

    /** Das Dashboard-Panel mit Admin-Funktionen */
    private final AdminDashboardView dashboard;

    /**
     * Konstruktor. Initialisiert das Dashboard und registriert die ActionListener.
     *
     * @param frame Das Haupt-JFrame der Anwendung
     * @param mainMenuPanel Das Panel des Hauptmenüs
     */
    public AdminDashboardController(JFrame frame, JComponent mainMenuPanel) {
        this.frame = frame;
        this.mainMenuPanel = mainMenuPanel;
        this.dashboard = new AdminDashboardView();

        init(); // Listener registrieren und Dashboard anzeigen
    }

    /**
     * Initialisiert die ActionListener für Buttons:
     * <ul>
     *     <li>Zurück zum Hauptmenü</li>
     *     <li>Profile verwalten</li>
     *     <li>Fragen verwalten</li>
     * </ul>
     */
    private void init() {
        // 🔹 Zurück zum Hauptmenü
        dashboard.getBackButton().addActionListener(_ -> {
            frame.setContentPane(mainMenuPanel);
            frame.revalidate();
            frame.repaint();
        });

        // 🔹 Profile verwalten
        dashboard.getProfileButton().addActionListener(_ -> {
            ProfileView profilePanel = new ProfileView();
            new ProfileController(profilePanel, new PlayerRepository());

            profilePanel.getBackButton().addActionListener(_ -> {
                frame.setContentPane(dashboard); // Zurück zum Dashboard
                frame.revalidate();
                frame.repaint();
            });

            frame.setContentPane(profilePanel);
            frame.revalidate();
            frame.repaint();
        });

        // 🔹 Fragen verwalten
        dashboard.getQuestionsButton().addActionListener(_ -> {
            AdminView adminView = new AdminView();
            new AdminController(adminView, new QuestionRepository());

            adminView.getBackButton().addActionListener(_ -> {
                frame.setContentPane(dashboard);
                frame.revalidate();
                frame.repaint();
            });

            frame.setContentPane(adminView);
            frame.revalidate();
            frame.repaint();
        });

        // Initiales Anzeigen des Dashboards
        frame.setContentPane(dashboard);
        frame.revalidate();
        frame.repaint();
    }
}





