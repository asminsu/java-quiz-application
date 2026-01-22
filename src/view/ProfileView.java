package view;

import javax.swing.*;
import java.awt.*;
import model.Player;

public class ProfileView extends JPanel {

    protected JButton backButton;
    protected JButton addButton;
    protected JButton deleteButton;
    protected JButton editButton;

    protected JList<Player> playerList;
    protected DefaultListModel<Player> listModel;

    public ProfileView() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.white);
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        Color BABY_BLUE = new Color(220, 240, 255);
        Color BACKGROUND_BLUE = new Color(70, 120, 200);

        //Zurück
        backButton = new JButton("← Zurück");
        backButton.setBackground(BABY_BLUE);
        backButton.setForeground(BACKGROUND_BLUE);
        backButton.setFocusPainted(false);

        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(backButton);
        add(Box.createVerticalStrut(15));

        //Titel
        JLabel title = new JLabel("Profile verwalten");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(title);
        add(Box.createVerticalStrut(15));

        //Liste
        listModel = new DefaultListModel<>();
        playerList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(playerList);
        scrollPane.setPreferredSize(new Dimension(400, 300));
        add(scrollPane);
        add(Box.createVerticalStrut(10));

        //Buttons hinzufügen/löschen/bearbeiten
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

    // Getter für Controller
    public JButton getBackButton() {
        return backButton;
    }

    public JButton getAddButton() {
        return addButton;
    }

    public JButton getDeleteButton() {
        return deleteButton;
    }
    public JButton getEditButton() {
        return editButton;
    }

    public JList<Player> getPlayerList() {
        return playerList;
    }

    public DefaultListModel<Player> getListModel() {
        return listModel;
    }
}


