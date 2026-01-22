package view;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ThemeView {

    private final JPanel mainPanel;

    public ThemeView(String title, List<String> themen) {
        mainPanel = new JPanel();
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.add(Box.createVerticalStrut(50));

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

        Color BUTTON_COLOR = new Color(240, 240, 240);
        for (String thema : themen) {
            JButton button = new JButton(thema);
            button.setBackground(BUTTON_COLOR);
            button.setForeground(new Color(70, 120, 200));
            button.setFont(new Font("SansSerif", Font.BOLD, 18));
            button.setFocusPainted(false);
            button.setMaximumSize(new Dimension(300, 50));
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
            mainPanel.add(button);
            mainPanel.add(Box.createVerticalStrut(25));
        }
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }
}



