package controller;

import main.MainMenu;
import view.ThemeView;

import javax.swing.*;
import java.util.List;

public class ThemeController {

    public ThemeController(JPanel rootPanel, String playerName) {
        List<String> themen = List.of("\uD83D\uDCD6 Geschichte", "🔬 Naturwissenschaften", "⚽ Sport", "\uD83C\uDFAC Film & TV");

        ThemeView view = new ThemeView("Thema auswählen", themen);

        // Alte Inhalte im rootPanel entfernen
        rootPanel.removeAll();
        rootPanel.add(view.getMainPanel());
        rootPanel.revalidate();
        rootPanel.repaint();

        // Buttons mit ActionListener versehen
        int buttonIndex = 0;
        for (var comp : view.getMainPanel().getComponents()) {
            if (comp instanceof JButton button) {
                final String thema = themen.get(buttonIndex);
                button.addActionListener(e -> {
                    // Spiel starten
                    new GameController(
                            thema,
                            playerName,
                            MainMenu::setLastScore
                    );
                });
                buttonIndex++;
            }
        }
    }
}


