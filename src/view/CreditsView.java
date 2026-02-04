package view;

import javax.swing.*;
import java.awt.*;

/**
 * GUI-Komponente für den "Credits"-Button.
 * <p>
 * Stellt einen Button bereit, der im Hauptmenü oder Admin-Bereich
 * verwendet werden kann, um die Credits anzuzeigen.
 */
public class CreditsView {

    /** Button, der die Credits öffnet */
    protected JButton creditsButton;

    /**
     * Konstruktor
     * Initialisiert den Credits-Button mit Standard-Stil.
     */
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

    /**
     * Gibt den Credits-Button zurück.
     * @return JButton zum Anzeigen der Credits
     */
    public JButton getCreditsButton() {
        return creditsButton;
    }
}
