package controller;

import repository.PlayerRepository;
import repository.QuestionRepository;
import view.AdminDashboardView;
import view.ProfileView;
import view.AdminView;

import javax.swing.*;
import javax.swing.JFrame;

public class AdminDashboardController {

    private final JFrame frame;
    private final JComponent mainMenuPanel; // Das Original-MainMenu Panel
    private final AdminDashboardView dashboard;

    public AdminDashboardController(JFrame frame, JComponent mainMenuPanel) {
        this.frame = frame;
        this.mainMenuPanel = mainMenuPanel;
        this.dashboard = new AdminDashboardView();

        init();
    }

    private void init() {
        // --- Zurück zum Hauptmenü ---
        dashboard.getBackButton().addActionListener(e -> {
            frame.setContentPane(mainMenuPanel);
            frame.revalidate();
            frame.repaint();
        });

        // --- Profile verwalten ---
        dashboard.getProfileButton().addActionListener(e -> {
            ProfileView profilePanel = new ProfileView();
            new ProfileController(profilePanel, new PlayerRepository());

            profilePanel.getBackButton().addActionListener(ev -> {
                frame.setContentPane(dashboard); // Zurück zum Dashboard
                frame.revalidate();
                frame.repaint();
            });
            frame.setContentPane(profilePanel);
            frame.revalidate();
            frame.repaint();
        });

        // --- Fragen verwalten ---
        dashboard.getQuestionsButton().addActionListener(e -> {
            AdminView adminView = new AdminView(); // Dein Fragen-Panel
            new AdminController(adminView, new QuestionRepository());

            adminView.getBackButton().addActionListener(ev -> {
                frame.setContentPane(dashboard);
                frame.revalidate();
                frame.repaint();
            });
            frame.setContentPane(adminView);
            frame.revalidate();
            frame.repaint();
        });

        frame.setContentPane(dashboard);
        frame.revalidate();
        frame.repaint();
    }
}




