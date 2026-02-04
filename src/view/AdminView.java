package view;

import javax.swing.*;
import java.awt.*;

public class AdminView extends JPanel {

    protected JComboBox<String> themaDropdown;
    protected JList<String> questionList;
    protected DefaultListModel<String> listModel;

    protected JButton backButton;
    protected JButton addButton;
    protected JButton editButton;
    protected JButton deleteButton;
    private JFrame frame;

    public AdminView() {
        // Root Panel
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Farben
        Color BABY_BLUE = new Color(220, 240, 255);
        Color BACKGROUND_BLUE = new Color(70, 120, 200);

        // Zurück Button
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
    public JButton getBackButton() { return backButton; }
    public JButton getAddButton() { return addButton; }
    public JButton getEditButton() { return editButton; }
    public JButton getDeleteButton() { return deleteButton; }
    public JComboBox<String> getThemaDropdown() { return themaDropdown; }
    public JList<String> getQuestionList() { return questionList; }
    public DefaultListModel<String> getListModel() { return listModel; }

    public JFrame getFrame() {
        return frame;
    }

}




