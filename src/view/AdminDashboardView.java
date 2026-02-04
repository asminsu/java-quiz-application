package view;

import javax.swing.*;
import java.awt.*;

/**
 * GUI-Komponente für das Admin-Dashboard.
 * <p>
 * Zeigt Buttons zum Verwalten von Profilen und Fragen sowie einen Zurück-Button.
 * Die Buttons sind vertikal angeordnet und farblich an das Design angepasst.
 */
public class AdminDashboardView extends JPanel {

    /** Button zum Zurückgehen ins Hauptmenü */
    private final JButton backButton;

    /** Button für Profilverwaltung */
    private final JButton profileButton;

    /** Button für Fragenverwaltung */
    private final JButton questionsButton;

    /**
     * Konstruktor.
     * Initialisiert die GUI-Komponenten, Layout und Farben.
     */
    public AdminDashboardView() {
        Color BACKGROUND_BLUE = new Color(70,120,200);
        Color BABY_BLUE = new Color(220,240,255);

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(15,15,5,15));

        // Zurück-Button
        backButton = new JButton("← Zurück");
        backButton.setBackground(BABY_BLUE);
        backButton.setForeground(BACKGROUND_BLUE);
        backButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        backButton.setFocusPainted(false);
        backButton.setBorderPainted(false);
        backButton.setContentAreaFilled(true);
        backButton.setOpaque(true);
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backButton.setMaximumSize(new Dimension(160, 40));

        // Titel
        JLabel title = new JLabel("Admin-Bereich");
        title.setFont(new Font("SansSerif", Font.BOLD, 26));
        title.setForeground(BACKGROUND_BLUE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Buttons für Admin-Funktionen
        profileButton = createButton("👤 Profile verwalten", BABY_BLUE);
        questionsButton = createButton("❓ Fragen verwalten", BABY_BLUE);

        // Komponenten zum Panel hinzufügen
        add(backButton);
        add(Box.createVerticalStrut(35));
        add(title);
        add(Box.createVerticalStrut(40));
        add(profileButton);
        add(Box.createVerticalStrut(40));
        add(questionsButton);
    }

    /**
     * Hilfsmethode zum Erstellen von Buttons mit einheitlicher Formatierung.
     *
     * @param text   Button-Text
     * @param color  Hintergrundfarbe
     * @return JButton mit einheitlicher Formatierung
     */
    private JButton createButton(String text, Color color) {
        JButton b = new JButton(text);
        b.setBackground(color);
        b.setForeground(Color.black);
        b.setFont(new Font("SansSerif", Font.BOLD, 20));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setContentAreaFilled(true);
        b.setOpaque(true);
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        b.setMaximumSize(new Dimension(320, 90));
        b.setBorder(BorderFactory.createEmptyBorder(20,30,20,30));
        return b;
    }

    /**
     * Gibt den Zurück-Button zurück.
     *
     * @return JButton zum Zurückgehen ins Hauptmenü
     */
    public JButton getBackButton() { return backButton; }

    /**
     * Gibt den Profil-Button zurück.
     *
     * @return JButton zum Verwalten von Profilen
     */
    public JButton getProfileButton() { return profileButton; }

    /**
     * Gibt den Fragen-Button zurück.
     *
     * @return JButton zum Verwalten von Fragen
     */
    public JButton getQuestionsButton() { return questionsButton; }
}










