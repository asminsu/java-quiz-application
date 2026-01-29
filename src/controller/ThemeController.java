package controller;

import main.MainMenu;
import view.ThemeView;

import javax.swing.*;
import java.util.List;

public class ThemeController {

    public ThemeController(String playerName, JPanel rootPanel) {
        List<String> themen = List.of("\uD83D\uDCD6 Geschichte", "🔬 Naturwissenschaften", "⚽ Sport", "\uD83C\uDFAC Film & TV");

        ThemeView view = new ThemeView("Thema auswählen", themen);
        rootPanel.add(view.getMainPanel());

        MainMenu.hideAdminButton();

        view.getBackButton().addActionListener(e -> {
            rootPanel.removeAll();
            MainMenu.showMainMenu(playerName);
            MainMenu.showAdminButton();
            rootPanel.revalidate();
            rootPanel.repaint();
        });


        // Buttons mit ActionListener versehen
        int buttonIndex = 0;
        for (var comp : view.getMainPanel().getComponents()) {
            if (comp instanceof JButton button) {
                final String thema = themen.get(buttonIndex);
                button.addActionListener(e -> {
                    rootPanel.removeAll();
                    // Spiel starten
                    boolean timeLimit = view.isTimeLimitEnabled();
                    new GameController(
                            thema,
                            playerName,
                            rootPanel,
                            MainMenu::setLastScore,
                            timeLimit
                    );
                    rootPanel.revalidate();
                    rootPanel.repaint();
                });
                buttonIndex++;
            }
        }
        rootPanel.revalidate();
        rootPanel.repaint();
    }
}


