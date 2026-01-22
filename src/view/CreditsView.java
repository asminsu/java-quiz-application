package view;

import javax.swing.*;
import java.awt.*;

public class CreditsView {
    protected JButton creditsButton;

    public CreditsView() {
        creditsButton = new JButton("Credits");
        creditsButton.setBackground(new Color(240, 240, 240));
        creditsButton.setForeground(Color.BLACK);
        creditsButton.setFont(new Font("SansSerif", Font.BOLD, 18));
        creditsButton.setMaximumSize(new Dimension(280,50));
        creditsButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        creditsButton.setBorder(BorderFactory.createEmptyBorder(10,20,10,20));
        creditsButton.setFocusPainted(false);

    }
    public JButton getCreditsButton() {
        return creditsButton;
    }
}
