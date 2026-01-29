package view;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ThemeView {

    private final JPanel mainPanel;
    private final JButton backButton;

    JToggleButton timeToggle = new JToggleButton("⏱ Zeitlimit: AUS");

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


        timeToggle.addActionListener(e -> {
            if (timeToggle.isSelected()) {
                timeToggle.setText("⏱ Zeitlimit EIN");
                timeToggle.setBackground(new Color(70, 120, 200));
                timeToggle.setForeground(Color.WHITE);
            } else {
                timeToggle.setText("⏱ Zeitlimit AUS");
                timeToggle.setBackground(new Color(230, 235, 245));
                timeToggle.setForeground(new Color(70, 120, 200));
            }
        });

    }

    public JPanel getMainPanel() {
        return mainPanel;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public boolean isTimeLimitEnabled() {
        return timeToggle.isSelected();
    }
}



