package view;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;
import java.util.function.IntConsumer;

public class GameView {

    private final JPanel mainPanel;
    private final List<JButton> answerButtons = new ArrayList<>();
    private IntConsumer answerHandler;

    public GameView() {
        mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);
    }
    private Runnable onBackToThemes;
    public void setOnBackToThemes(Runnable onBackToThemes) {
        this.onBackToThemes = onBackToThemes;
    }



    // Callback setzen
    public void setAnswerHandler(IntConsumer handler) {
        this.answerHandler = handler;
    }

    // Frage anzeigen
    public void showQuestion(String questionText, List<String> answers, IntConsumer handler) {
        mainPanel.removeAll();
        answerButtons.clear();

        // Frage
        JLabel questionLabel = new JLabel("<html><center>" + questionText + "</center></html>");
        questionLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        questionLabel.setForeground(Color.BLACK);
        questionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(questionLabel);
        mainPanel.add(Box.createVerticalStrut(30));

        // Antworten
        Color BUTTON_COLOR = new Color(240, 240, 240);
        for (int i = 0; i < answers.size(); i++) {
            String answer = answers.get(i);
            JButton btn = new JButton(answer);
            btn.setBackground(BUTTON_COLOR);
            btn.setForeground(Color.BLACK);
            btn.setFont(new Font("SansSerif", Font.BOLD, 16));
            btn.setFocusPainted(false);
            btn.setMaximumSize(new Dimension(300, 50));
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
            final int index = i;
            btn.addActionListener(e -> {
                if (answerHandler != null) {
                    answerHandler.accept(index);
                }
            });
            mainPanel.add(btn);
            mainPanel.add(Box.createVerticalStrut(15));
            answerButtons.add(btn);
        }

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    // Richtige Antwort markieren
    public void markCorrect(int index) {
        if (index >= 0 && index < answerButtons.size()) {
            JButton btn = answerButtons.get(index);
            btn.setBackground(Color.GREEN);
        }
    }

    // Falsche Antwort markieren
    public void markWrong(int index) {
        if (index >= 0 && index < answerButtons.size()) {
            JButton btn = answerButtons.get(index);
            btn.setBackground(Color.RED); // rot
        }
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }
}



