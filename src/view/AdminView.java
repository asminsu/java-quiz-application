package view;

import javax.swing.*;
import java.awt.*;

/**
 * GUI-Komponente für die Verwaltung von Fragen im Admin-Bereich.
 * <p>
 * Bietet:
 * - Dropdown für Themenauswahl
 * - Liste der Fragen
 * - Buttons zum Hinzufügen, Bearbeiten und Löschen von Fragen
 * - Zurück-Button
 */
public class AdminView extends JPanel {

    /** Dropdown-Menü zur Auswahl des aktuellen Themas */
    protected JComboBox<String> themaDropdown;

    /** Liste der Fragen für das gewählte Thema */
    protected JList<String> questionList;

    /** Modell der Fragenliste */
    protected DefaultListModel<String> listModel;

    /** Button zum Zurückgehen ins vorherige Menü */
    protected JButton backButton;

    /** Button zum Hinzufügen einer neuen Frage */
    protected JButton addButton;

    /** Button zum Bearbeiten einer ausgewählten Frage */
    protected JButton editButton;

    /** Button zum Löschen einer ausgewählten Frage */
    protected JButton deleteButton;

    /** Optionaler Referenzrahmen */
    private JFrame frame;

    /**
     * Konstruktor
     * Initialisiert alle GUI-Komponenten, Layout und Farben.
     */
    public AdminView() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);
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
        JLabel title = new JLabel("Fragen verwalten");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(title);
        add(Box.createVerticalStrut(15));

        // Dropdown für Themen
        String[] themen = {"\uD83D\uDCD6 Geschichte", "🔬 Naturwissenschaften", "⚽ Sport", "🎬 Film & TV"};
        themaDropdown = new JComboBox<>(themen);
        themaDropdown.setMaximumSize(new Dimension(300, 30));
        themaDropdown.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(themaDropdown);
        add(Box.createVerticalStrut(10));

        // Fragenliste
        listModel = new DefaultListModel<>();
        questionList = new JList<>(listModel);
        JScrollPane scroll = new JScrollPane(questionList);
        scroll.setPreferredSize(new Dimension(400, 300));
        add(scroll);
        add(Box.createVerticalStrut(10));

        // Buttons unten
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);

        addButton = new JButton("➕ Neu");
        editButton = new JButton("✏️ Bearbeiten");
        deleteButton = new JButton("🗑️ Löschen");

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        add(buttonPanel);
    }

    // --- Getter für Controller ---

    /** Gibt den Zurück-Button zurück */
    public JButton getBackButton() { return backButton; }

    /** Gibt den Hinzufügen-Button zurück */
    public JButton getAddButton() { return addButton; }

    /** Gibt den Bearbeiten-Button zurück */
    public JButton getEditButton() { return editButton; }

    /** Gibt den Löschen-Button zurück */
    public JButton getDeleteButton() { return deleteButton; }

    /** Gibt das Themen-Dropdown zurück */
    public JComboBox<String> getThemaDropdown() { return themaDropdown; }

    /** Gibt die Fragenliste zurück */
    public JList<String> getQuestionList() { return questionList; }

    /** Gibt das Modell der Fragenliste zurück */
    public DefaultListModel<String> getListModel() { return listModel; }

    /** Gibt den optionalen JFrame zurück */
    public JFrame getFrame() {
        return frame;
    }

}





