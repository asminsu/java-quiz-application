package view;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.function.IntConsumer;

public class GameView {

    private final JPanel mainPanel;
    private final JPanel answerPanel;  // Panel für Antwortbuttons
    private JLabel questionLabel;
    private JButton[] answerButtons;
    private JLabel timerLabel;
    private JButton fiftyFiftyButton;
    private JButton backButton;
    private Runnable onBackToThemes;

    public GameView() {
        mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);

        // Header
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
        mainPanel.add(headerPanel);
        mainPanel.add(Box.createVerticalStrut(20));

        backButton.addActionListener(e -> {
            if (onBackToThemes != null) onBackToThemes.run();
        });

        // Frage-Label
        questionLabel = new JLabel("", SwingConstants.CENTER);
        questionLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        questionLabel.setForeground(new Color(70, 120, 200));
        questionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(questionLabel);
        mainPanel.add(Box.createVerticalStrut(20));

        // Timer-Label
        timerLabel = new JLabel("⏱ 30 s", SwingConstants.CENTER);
        timerLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        timerLabel.setForeground(new Color(70, 120, 200));
        timerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(timerLabel);
        mainPanel.add(Box.createVerticalStrut(20));

        // 50:50 Button
        fiftyFiftyButton = new JButton("50:50 Joker");
        fiftyFiftyButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        fiftyFiftyButton.setBackground(new Color(230, 230, 230));
        fiftyFiftyButton.setForeground(new Color(70, 120, 200));
        fiftyFiftyButton.setFocusPainted(false);
        fiftyFiftyButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(fiftyFiftyButton);
        mainPanel.add(Box.createVerticalStrut(20));

        // Panel für Antwortbuttons
        answerPanel = new JPanel();
        answerPanel.setLayout(new BoxLayout(answerPanel, BoxLayout.Y_AXIS));
        answerPanel.setBackground(Color.WHITE);
        mainPanel.add(answerPanel);
    }

    // ---------------- PUBLIC API ----------------
    public JPanel getMainPanel() {
        return mainPanel;
    }

    public void setOnBackToThemes(Runnable r) {
        this.onBackToThemes = r;
    }

    public JButton getFiftyFiftyButton() {
        return fiftyFiftyButton;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public void showQuestion(String question, List<String> answers, IntConsumer answerHandler) {
        questionLabel.setText("<html><center>" + question + "</center></html>");

        // alte Antwortbuttons entfernen
        answerPanel.removeAll();

        answerButtons = new JButton[answers.size()];
        Color BUTTON_COLOR = new Color(240, 240, 240);

        for (int i = 0; i < answers.size(); i++) {
            JButton btn = new JButton(answers.get(i));
            btn.setFont(new Font("SansSerif", Font.BOLD, 18));
            btn.setForeground(new Color(70, 120, 200));
            btn.setBackground(BUTTON_COLOR);
            btn.setMaximumSize(new Dimension(300, 50));
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setFocusPainted(false);
            final int index = i;
            btn.addActionListener(e -> answerHandler.accept(index));
            answerButtons[i] = btn;

            answerPanel.add(btn);
            answerPanel.add(Box.createVerticalStrut(15));
        }

        answerPanel.revalidate();
        answerPanel.repaint();
    }

    public void markCorrect(int index) {
        answerButtons[index].setBackground(Color.GREEN);
        disableAllAnswers();
    }

    public void markWrong(int index) {
        answerButtons[index].setBackground(Color.RED);
        disableAllAnswers();
    }

    public void hideAnswer(int index) {
        if (answerButtons == null) return;
        if (index < 0 || index >= answerButtons.length) return;
        answerButtons[index].setVisible(false);
        answerButtons[index].setEnabled(false);
    }

    public void disableAllAnswers() {
        if (answerButtons == null) return;
        for (JButton b : answerButtons) b.setEnabled(false);
    }

    public void enableAllAnswers() {
        if (answerButtons == null) return;
        for (JButton b : answerButtons) b.setEnabled(true);
    }

    public void updateTimer(int seconds) {
        timerLabel.setText("⏱ Zeit: " + seconds + " s");
    }

    public void setTimeLimitEnabled(boolean enabled) {
        timerLabel.setVisible(enabled);
        fiftyFiftyButton.setVisible(enabled);
    }
}

