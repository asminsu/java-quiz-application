package view;

import javax.swing.*;
import java.awt.*;

public class AdminDashboardView extends JPanel {

    private final JButton backButton;
    private final JButton profileButton;
    private final JButton questionsButton;

    public AdminDashboardView() {
        Color BACKGROUND_BLUE = new Color(70,120,200);
        Color BABY_BLUE = new Color(220,240,255);

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(15,15,5,15));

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

        JLabel title = new JLabel("Admin-Bereich");
        title.setFont(new Font("SansSerif", Font.BOLD, 26));
        title.setForeground(BACKGROUND_BLUE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        profileButton = createButton("👤 Profile verwalten", BABY_BLUE);
        questionsButton = createButton("❓ Fragen verwalten", BABY_BLUE);

        add(backButton);
        add(Box.createVerticalStrut(35));
        add(title);
        add(Box.createVerticalStrut(40));
        add(profileButton);
        add(Box.createVerticalStrut(40));
        add(questionsButton);
    }

    private JButton createButton(String text, Color colora) {
        JButton b = new JButton(text);
        b.setBackground(colora);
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

    public JButton getBackButton() { return backButton; }
    public JButton getProfileButton() { return profileButton; }
    public JButton getQuestionsButton() { return questionsButton; }
}








