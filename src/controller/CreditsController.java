package controller;

import view.CreditsView;

import javax.swing.*;

public class CreditsController {
    private final JFrame parentFrame;

    public CreditsController(CreditsView view, JFrame parentFrame) {
        this.parentFrame = parentFrame;

        view.getCreditsButton().addActionListener(_ -> showCreditsDialog());
    }
    private void showCreditsDialog() {
        JOptionPane.showMessageDialog(
                parentFrame,
                "Entwicklerinnen:\nAsmin Su Deniz & Nathalie von Heinemann",
                "Credits",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
