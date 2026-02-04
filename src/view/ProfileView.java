package view;

import javax.swing.*;
import java.awt.*;
import model.Player;

/**
 * GUI-Komponente für die Verwaltung von Spielerprofilen.
 * <p>
 * Zeigt eine Liste aller Spieler an und bietet Buttons zum Hinzufügen,
 * Bearbeiten und Löschen von Profilen sowie einen Zurück-Button.
 */
public class ProfileView extends JPanel {

    /** Button zum Zurückgehen ins vorherige Menü */
    protected JButton backButton;

    /** Button zum Hinzufügen eines neuen Spielers */
    protected JButton addButton;

    /** Button zum Löschen eines ausgewählten Spielers */
    protected JButton deleteButton;

    /** Button zum Bearbeiten eines ausgewählten Spielers */
    protected JButton editButton;

    /** Liste der Spieler */
    protected JList<Player> playerList;

    /** Modell für die Spieler-Liste */
    protected DefaultListModel<Player> listModel;

    /**
     * Konstruktor.
     * Initialisiert die GUI-Komponenten: Titel, Liste und Buttons.
     */
    public ProfileView() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.white);
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        Color BABY_BLUE = new Color(220, 240, 255);
        Color BACKGROUND_BLUE = new Color(70, 120, 200);

        // Zurück-Button
        backButton = new JButton("← Zurück");
        backButton.setBackground(BABY_BLUE);
        backButton.setForeground(BACKGROUND_BLUE);
        backButton.setFocusPainted(false);
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(backButton);
        add(Box.createVerticalStrut(15));

        // Titel
        JLabel title = new JLabel("Profile verwalten");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(title);
        add(Box.createVerticalStrut(15));

        // Spieler-Liste
        listModel = new DefaultListModel<>();
        playerList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(playerList);
        scrollPane.setPreferredSize(new Dimension(400, 300));
        add(scrollPane);
        add(Box.createVerticalStrut(10));

        // Buttons: Hinzufügen, Bearbeiten, Löschen
        JPanel bottom = new JPanel();
        bottom.setBackground(Color.white);

        addButton = new JButton("➕ Neu");
        editButton = new JButton("✏️ Bearbeiten");
        deleteButton = new JButton("🗑️ Löschen");

        bottom.add(addButton);
        bottom.add(deleteButton);
        bottom.add(editButton);
        add(bottom);
    }

    // ---------------- Getter für Controller ----------------

    /**
     * Gibt den Zurück-Button zurück.
     *
     * @return JButton zum Zurückgehen ins vorherige Menü
     */
    public JButton getBackButton() {
        return backButton;
    }

    /**
     * Gibt den Hinzufügen-Button zurück.
     *
     * @return JButton zum Hinzufügen eines neuen Spielers
     */
    public JButton getAddButton() {
        return addButton;
    }

    /**
     * Gibt den Löschen-Button zurück.
     *
     * @return JButton zum Löschen eines ausgewählten Spielers
     */
    public JButton getDeleteButton() {
        return deleteButton;
    }

    /**
     * Gibt den Bearbeiten-Button zurück.
     *
     * @return JButton zum Bearbeiten eines ausgewählten Spielers
     */
    public JButton getEditButton() {
        return editButton;
    }

    /**
     * Gibt die Liste aller Spieler zurück.
     *
     * @return JList mit allen Spielern
     */
    public JList<Player> getPlayerList() {
        return playerList;
    }

    /**
     * Gibt das Modell der Spieler-Liste zurück.
     *
     * @return DefaultListModel der Spieler
     */
    public DefaultListModel<Player> getListModel() {
        return listModel;
    }
}




