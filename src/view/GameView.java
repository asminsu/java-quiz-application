package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.function.IntConsumer;

public class GameView {
    private JFrame frame;
    private JPanel mainPanel;
    private JPanel answerPanel;
    private JLabel questionLabel;
    private JLabel timerLabel;
    private JButton[] answerButtons;
    private JButton fiftyFiftyButton;
    private JButton backButton;
    private IntConsumer answerHandler;
    private Runnable onBackToThemes;

    private final Color BUTTON_COLOR = new Color(220, 240, 255);

    public GameView() {
        this(false); // Standard: kein erweiterter Modus
    }

    public GameView(boolean extendedMode) {
        frame = new JFrame("Quiz");
        frame.setSize(400, 600);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        mainPanel = new JPanel();
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.add(Box.createVerticalStrut(50));

        // Frage-Label
        questionLabel = new JLabel("", SwingConstants.CENTER);
        questionLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        questionLabel.setForeground(new Color(70, 120, 200));
        questionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(questionLabel);
        mainPanel.add(Box.createVerticalStrut(20));

        // Timer-Label (nur im erweiterten Modus sichtbar)
        timerLabel = new JLabel("", SwingConstants.CENTER);
        timerLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        timerLabel.setForeground(new Color(70, 120, 200));
        timerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        timerLabel.setVisible(extendedMode);
        mainPanel.add(timerLabel);
        mainPanel.add(Box.createVerticalStrut(20));

        // 50:50 Button (nur im erweiterten Modus sichtbar)
        fiftyFiftyButton = new JButton("50:50 Joker");
        fiftyFiftyButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        fiftyFiftyButton.setBackground(new Color(230, 230, 230));
        fiftyFiftyButton.setForeground(new Color(70, 120, 200));
        fiftyFiftyButton.setFocusPainted(false);
        fiftyFiftyButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        fiftyFiftyButton.setVisible(extendedMode);
        mainPanel.add(fiftyFiftyButton);
        mainPanel.add(Box.createVerticalStrut(20));

        // Panel für Antwortbuttons
        answerPanel = new JPanel();
        answerPanel.setLayout(new BoxLayout(answerPanel, BoxLayout.Y_AXIS));
        answerPanel.setBackground(Color.WHITE);
        mainPanel.add(answerPanel);

        // Antwort-Buttons erstellen
        answerButtons = new JButton[4];
        for (int i = 0; i < 4; i++) {
            answerButtons[i] = new JButton();
            answerButtons[i].setFont(new Font("SansSerif", Font.PLAIN, 16));
            answerButtons[i].setBackground(BUTTON_COLOR);
            answerButtons[i].setFocusPainted(false);
            answerButtons[i].setAlignmentX(Component.CENTER_ALIGNMENT);
            answerButtons[i].setMaximumSize(new Dimension(300, 50));
            answerPanel.add(answerButtons[i]);
            answerPanel.add(Box.createVerticalStrut(10));
        }

        frame.add(mainPanel);
        frame.setVisible(true);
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

    public void setanswerHandler(IntConsumer handler) {
        this.answerHandler = handler;
    }

    public void showQuestion(String question, String[] answers, IntConsumer handler) {
        questionLabel.setText("<html><center>" + question + "</center></html>");

        for (int i = 0; i < answers.length && i < answerButtons.length; i++) {
            int idx = i;
            answerButtons[i].setText(answers[i]);
            answerButtons[i].setVisible(true);
            answerButtons[i].setEnabled(true);

            for (ActionListener listener : answerButtons[i].getActionListeners()) {
                answerButtons[i].removeActionListener(listener);
            }
            answerButtons[i].addActionListener(e -> handler.accept(idx));
        }
        resetButtonColors();
        answerPanel.revalidate();
        answerPanel.repaint();
    }

    public void resetButtonColors() {
        for (JButton b : answerButtons) {
            b.setBackground(BUTTON_COLOR);
        }
    }

    public void markCorrect(int index) {
        if (index >= 0 && index < answerButtons.length) {
            answerButtons[index].setBackground(Color.GREEN);
        }
        disableAllAnswers();
    }

    public void markWrong(int index) {
        if (index >= 0 && index < answerButtons.length) {
            answerButtons[index].setBackground(Color.RED);
        }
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
        for (JButton b : answerButtons) {
            b.setEnabled(false);
        }
    }

    public void enableAllAnswers() {
        if (answerButtons == null) return;
        for (JButton b : answerButtons) {
            b.setEnabled(true);
        }
    }

    public void updateTimer(int seconds) {
        timerLabel.setText("Zeit: " + seconds + " s");
    }

    public void showEndMessage(String message) {
        JOptionPane.showMessageDialog(frame, message);
        frame.dispose();
    }
}
