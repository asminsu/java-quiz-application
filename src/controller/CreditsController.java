package controller;

import view.CreditsView;

import javax.swing.*;

/**
 * Controller für das Credits-Panel.
 * Zeigt beim Klicken auf den Credits-Button ein Dialogfenster mit den Entwicklerinformationen.
 */
public class CreditsController {

    /** Das übergeordnete JFrame, in dem das Dialogfenster angezeigt wird */
    private final JFrame parentFrame;

    /**
     * Konstruktor. Registriert den ActionListener für den Credits-Button.
     *
     * @param view Das Credits-Panel mit dem Button
     * @param parentFrame Das übergeordnete JFrame, in dem der Dialog angezeigt wird
     */
    public CreditsController(CreditsView view, JFrame parentFrame) {
        this.parentFrame = parentFrame;

        // 🔹 ActionListener für den Credits-Button registrieren
        view.getCreditsButton().addActionListener(_ -> showCreditsDialog());
    }

    /**
     * Zeigt ein Dialogfenster mit den Entwicklerinnen des Projekts an.
     */
    private void showCreditsDialog() {
        JOptionPane.showMessageDialog(
                parentFrame,
                "Entwicklerinnen:\nAsmin Su Deniz & Nathalie von Heinemann",
                "Credits",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}

