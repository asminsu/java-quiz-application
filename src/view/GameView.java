package view;

import javax.swing.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.function.IntConsumer;

public class GameView {

    private final JPanel mainPanel;
    private final JButton backButton;
    private JLabel questionLabel;
    private JButton[] answerButtons;
    private Runnable onBackToThemes;
    private JButton fiftyFiftyButton;
    private JLabel timerLabel;

    public GameView() {
        timerLabel = new JLabel("");
        timerLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        timerLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // 🔹 Grundlayout wie ThemeView
        mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);

        // --- Header mit Zurück-Button ---
        backButton = new JButton("← Themen");
        backButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        backButton.setFocusPainted(false);
        backButton.setBackground(Color.WHITE);
        backButton.setForeground(new Color(70, 120, 200));
        backButton.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Color.WHITE);
        headerPanel.add(backButton, BorderLayout.EAST);
        headerPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        backButton.addActionListener(e -> {
            if (onBackToThemes != null) {
                onBackToThemes.run();
            }
        });

        mainPanel.add(headerPanel);
        mainPanel.add(Box.createVerticalStrut(30));

        // --- Frage ---
        questionLabel = new JLabel("", SwingConstants.CENTER);
        questionLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        questionLabel.setForeground(new Color(70, 120, 200));
        questionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        mainPanel.add(questionLabel);
        mainPanel.add(Box.createVerticalStrut(40));

        fiftyFiftyButton = new JButton("50:50 Joker");
        fiftyFiftyButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        fiftyFiftyButton.setBackground(new Color(230, 230, 230));
        fiftyFiftyButton.setForeground(new Color(70, 120, 200));
        fiftyFiftyButton.setFocusPainted(false);
        fiftyFiftyButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        mainPanel.add(fiftyFiftyButton);
        mainPanel.add(Box.createVerticalStrut(20));
    }

    // ---------------- PUBLIC API ----------------

    public JPanel getMainPanel() {
        return mainPanel;
    }

    public void setOnBackToThemes(Runnable r) {
        this.onBackToThemes = r;
    }

    public void showQuestion(String question, List<String> answers, IntConsumer answerHandler) {
        if (answerButtons != null) {
            for (JButton button : answerButtons) {
                button.setVisible(true);
                button.setEnabled(true);
            }
        }

        questionLabel.setText(
                "<html><center>" + question + "</center></html>"
        );

        // alte Antwortbuttons entfernen
        mainPanel.removeAll();

        // Header + Abstand wieder hinzufügen
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Color.WHITE);
        headerPanel.add(backButton, BorderLayout.EAST);
        headerPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        mainPanel.add(headerPanel);
        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(questionLabel);
        mainPanel.add(Box.createVerticalStrut(40));
        mainPanel.add(fiftyFiftyButton);
        mainPanel.add(Box.createVerticalStrut(20));

        mainPanel.add(timerLabel);
        mainPanel.add(Box.createVerticalStrut(15));

        // --- Antwortbuttons ---
        answerButtons = new JButton[answers.size()];
        Color BUTTON_COLOR = new Color(240, 240, 240);

        for (int i = 0; i < answers.size(); i++) {
            JButton button = new JButton(answers.get(i));
            button.setBackground(BUTTON_COLOR);
            button.setForeground(new Color(70, 120, 200));
            button.setFont(new Font("SansSerif", Font.BOLD, 18));
            button.setFocusPainted(false);
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            button.setMaximumSize(new Dimension(300, 50));
            button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

            final int index = i;
            button.addActionListener(e -> answerHandler.accept(index));

            answerButtons[i] = button;

            mainPanel.add(button);
            mainPanel.add(Box.createVerticalStrut(25));
        }

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    public void markCorrect(int index) {
        answerButtons[index].setBackground(Color.GREEN);
        disableButtons();
    }

    public void markWrong(int index) {
        answerButtons[index].setBackground(Color.RED);
        disableButtons();
    }

    private void disableButtons() {
        for (JButton b : answerButtons) {
            b.setEnabled(false);
        }
    }

    public void hideAnswer(int index) {
        if (answerButtons == null) return;
        if (index < 0 || index >= answerButtons.length) return;

        answerButtons[index].setEnabled(false);
        answerButtons[index].setVisible(false);
    }


    public void disableAnswerButton(int index) {
        answerButtons[index].setEnabled(false);
    }

    public void enableAllAnswerButton() {
        for (JButton b : answerButtons) {
            b.setEnabled(true);
        }
    }

    public JButton getFiftyFiftyButton() {
        return fiftyFiftyButton;
    }

    public void disableFiftyFiftyButton() {
        fiftyFiftyButton.setEnabled(false);
    }

    public void enableFiftyFiftyButton() {
        fiftyFiftyButton.setEnabled(true);
    }

    public void updateTimer(int seconds) {
        timerLabel.setText("⏱ Zeit: " + seconds + " s");
    }

    public void disableAllAnswers() {
        for (JButton b : answerButtons) {
            b.setEnabled(false);
        }
    }
}




