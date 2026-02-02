package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.function.IntConsumer;

public class GameView {
    protected JFrame frame;
    protected JPanel panel;
    protected JLabel questionLabel;
    protected JButton[] answerButtons;
    protected IntConsumer answerHandler;

    private final Color BUTTON_COLOR = new  Color(220, 240, 255);



    public GameView() {
        frame = new JFrame("Quiz");
        frame.setSize(400, 600);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);



        panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(Box.createVerticalStrut(50));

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

        for (int i = 0; i < answers.length; i++) {
            int idx = i;
            answerButtons[i].setText(answers[i]);

            for (ActionListener listener : answerButtons[i].getActionListeners()) {
                answerButtons[i].removeActionListener(listener);
            }
            answerButtons[i].addActionListener(_ -> answerHandler.accept(idx));
        }
        resetButtonColors();
    }
    public void resetButtonColors() {
        for (JButton b : answerButtons) b.setBackground(BUTTON_COLOR);
    }

    public void setanswerHandler(IntConsumer handler) {
        this.answerHandler = handler;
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
}



