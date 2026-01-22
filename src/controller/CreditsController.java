package controller;

import view.CreditsView;

import javax.swing.*;

public class CreditsController {
    private final  CreditsView view;
    private final JFrame parentFrame;

    public CreditsController(CreditsView view, JFrame parentFrame) {
        this.view = view;
        this.parentFrame = parentFrame;

        view.getCreditsButton().addActionListener(e -> showCreditsDialog());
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
