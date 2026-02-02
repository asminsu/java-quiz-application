package view;


import javax.swing.*;
import java.awt.*;
import java.util.function.IntConsumer;


public class GameView {

    private static final Color BUTTON_COLOR = new Color(220, 240, 255);

    private final JFrame frame;
    private final JPanel panel;
    private final JLabel questionLabel;
    private final JButton[] answerButtons;

    public GameView() {
        frame = new JFrame("Quiz");
        frame.setSize(400, 600);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(Box.createVerticalStrut(50));

        questionLabel = new JLabel("", SwingConstants.CENTER);
        questionLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        questionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(questionLabel);
        panel.add(Box.createVerticalStrut(30));

        answerButtons = new JButton[4];

        for (int i = 0; i < 4; i++) {
            answerButtons[i] = new JButton();
            answerButtons[i].setBackground(BUTTON_COLOR);
            answerButtons[i].setForeground(Color.BLACK);
            answerButtons[i].setFont(new Font("SansSerif", Font.BOLD, 18));
            answerButtons[i].setFocusPainted(false);
            answerButtons[i].setMaximumSize(new Dimension(300, 50));
            answerButtons[i].setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(answerButtons[i]);
            panel.add(Box.createVerticalStrut(15));
        }
        frame.add(panel);
        frame.setVisible(true);
    }

    public void showQuestion(String question, String[] answers, IntConsumer answerHandler) {
        questionLabel.setText("<html><center>" + question + "</center></html>");

        for (int i = 0; i < answers.length; i++) {
            JButton button = answerButtons[i];
            int answerIndex = i;

            button.setText(answers[i]);

            // Alte Listener entfernen, um doppelte Aufrufe zu vermeiden
            for (var listener : button.getActionListeners()) {
                button.removeActionListener(listener);
            }

            button.addActionListener(e -> answerHandler.accept(answerIndex));
        }
        resetButtonColors();
    }
    private void resetButtonColors() {
        for (JButton button : answerButtons) {
            button.setBackground(BUTTON_COLOR);
        }
    }

    public void showEndMessage(String text) {
        JOptionPane.showMessageDialog(frame, text);
        frame.dispose();
    }

    public void markCorrect(int index) {
        answerButtons[index].setBackground(Color.GREEN);
    }

    public void markWrong(int index) {
        answerButtons[index].setBackground(Color.RED);
    }
}

