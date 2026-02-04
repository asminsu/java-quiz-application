package controller;

import main.MainMenu;
import view.ThemeView;

import javax.swing.*;
import java.util.List;

/**
 * Controller für die Themen-Auswahl im Quiz.
 * Stellt die Themen-Buttons dar und startet das Spiel mit dem ausgewählten Thema.
 */
public class ThemeController {

    /**
     * Konstruktor. Initialisiert die View, zeigt die Themen an und verbindet die Buttons.
     *
     * @param playerName Name des aktuellen Spielers
     * @param rootPanel  Das Panel, auf dem die ThemeView angezeigt wird
     */
    public ThemeController(String playerName, JPanel rootPanel) {
        // Themenliste
        List<String> themen = List.of(
                "\uD83D\uDCD6 Geschichte",
                "🔬 Naturwissenschaften",
                "⚽ Sport",
                "\uD83C\uDFAC Film & TV"
        );

        // View erstellen
        ThemeView view = new ThemeView("Thema auswählen", themen);
        rootPanel.add(view.getMainPanel());

        // Admin-Button ausblenden
        MainMenu.hideAdminButton();

        // Zurück-Button Aktion
        view.getBackButton().addActionListener(_ -> {
            rootPanel.removeAll();
            MainMenu.showMainMenu(playerName);
            MainMenu.showAdminButton();
            rootPanel.revalidate();
            rootPanel.repaint();
        });

        // Themen-Buttons mit ActionListener verbinden
        int buttonIndex = 0;
        for (var comp : view.getMainPanel().getComponents()) {
            if (comp instanceof JButton button) {
                final String thema = themen.get(buttonIndex);
                button.addActionListener(_ -> {
                    rootPanel.removeAll();
                    boolean timeLimit = view.isTimeLimitEnabled();
                    // Spiel starten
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




