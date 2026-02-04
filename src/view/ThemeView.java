package view;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Die ThemeView-Klasse erstellt die Benutzeroberfläche zur Auswahl des Spielthemas.
 * Sie enthält:
 * - Einen Header mit Zurück-Button
 * - Titel und Untertitel
 * - Buttons für die verschiedenen Themen
 * - Einen Toggle-Button für den Hard Mode (Zeitlimit und 50:50 Joker)
 */
public class ThemeView {

    /** Hauptpanel, das alle Komponenten enthält */
    private final JPanel mainPanel;

    /** Zurück-Button für Navigation zurück zum Hauptmenü */
    private final JButton backButton;

    /** Toggle-Button für Hard Mode / Zeitlimit */
    JToggleButton timeToggle = new JToggleButton("Hard Mode: OFF");

    /**
     * Konstruktor für die ThemeView
     *
     * @param title  Titel des Fensters / Panels
     * @param themen Liste der Themen, für die Buttons erstellt werden
     */
    public ThemeView(String title, List<String> themen) {

        // 🔹 WICHTIG: BoxLayout setzen
        mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);

        // --- Header mit Zurück-Button ---
        backButton = new JButton("← Menü");
        backButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        backButton.setFocusPainted(false);
        backButton.setBackground(Color.WHITE);
        backButton.setForeground(new Color(70, 120, 200));
        backButton.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Color.WHITE);
        headerPanel.add(backButton, BorderLayout.EAST);

        // 🔹 Header volle Breite geben
        headerPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        mainPanel.add(headerPanel);
        mainPanel.add(Box.createVerticalStrut(30));

        // --- Titel ---
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        titleLabel.setForeground(new Color(70, 120, 200));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(20));

        // Untertitel
        JLabel subtitleLabel = new JLabel(
                "<html><center>Welches Themengebiet<br>möchtest du spielen?</center></html>",
                SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        subtitleLabel.setForeground(Color.BLACK);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(subtitleLabel);
        mainPanel.add(Box.createVerticalStrut(40));

        // --- Themen-Buttons ---
        Color BUTTON_COLOR = new Color(240, 240, 240);

        for (String thema : themen) {
            JButton button = new JButton(thema);
            button.setBackground(BUTTON_COLOR);
            button.setForeground(new Color(70, 120, 200));
            button.setFont(new Font("SansSerif", Font.BOLD, 18));
            button.setFocusPainted(false);
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            button.setMaximumSize(new Dimension(300, 50));
            button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

            mainPanel.add(button);
            mainPanel.add(Box.createVerticalStrut(25));
        }

        // --- Hard Mode Toggle ---
        timeToggle.setAlignmentX(Component.CENTER_ALIGNMENT);
        timeToggle.setFont(new Font("SansSerif", Font.BOLD, 16));
        timeToggle.setFocusPainted(false);
        timeToggle.setBorderPainted(false);
        timeToggle.setOpaque(true);
        timeToggle.setBackground(new Color(230, 235, 245));
        timeToggle.setForeground(new Color(70, 120, 200));
        timeToggle.setMaximumSize(new Dimension(260, 45));

        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(timeToggle);

        // Toggle-Button Logik
        timeToggle.addActionListener(_ -> {
            if (timeToggle.isSelected()) {
                timeToggle.setText("Hard Mode: ON");
                timeToggle.setBackground(new Color(70, 120, 200));
                timeToggle.setForeground(Color.WHITE);
            } else {
                timeToggle.setText("Hard Mode: OFF");
                timeToggle.setBackground(new Color(230, 235, 245));
                timeToggle.setForeground(new Color(70, 120, 200));
            }
        });
    }

    /**
     * Gibt das Hauptpanel zurück, das alle GUI-Komponenten enthält
     *
     * @return mainPanel das JPanel der ThemeView
     */
    public JPanel getMainPanel() {
        return mainPanel;
    }

    /**
     * Gibt den Zurück-Button zurück
     *
     * @return backButton JButton zum Zurückgehen
     */
    public JButton getBackButton() {
        return backButton;
    }

    /**
     * Prüft, ob der Hard Mode aktiviert ist
     *
     * @return true, wenn der Toggle-Button aktiviert ist
     */
    public boolean isTimeLimitEnabled() {
        return timeToggle.isSelected();
    }
}





