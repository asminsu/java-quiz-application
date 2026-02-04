package view;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.function.IntConsumer;

/**
 * GUI-Komponente für das Spiel-Interface.
 * <p>
 * Stellt die aktuelle Frage, Antwortbuttons, Timer und 50:50-Joker bereit.
 */
public class GameView {

    /** Hauptpanel, das alle Komponenten enthält */
    private final JPanel mainPanel;

    /** Panel für die Antwortbuttons */
    private final JPanel answerPanel;

    /** Label für die aktuelle Frage */
    private final JLabel questionLabel;

    /** Array der Antwortbuttons */
    private JButton[] answerButtons;

    /** Label für den Timer */
    private final JLabel timerLabel;

    /** Button für den 50:50-Joker */
    private final JButton fiftyFiftyButton;

    /** Callback, wenn zurück zu den Themen gewechselt wird */
    private Runnable onBackToThemes;

    /**
     * Konstruktor
     * Initialisiert die GUI-Elemente: Frage, Timer, 50:50-Joker und Antwortbuttons.
     */
    public GameView() {
        mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);

        // Header
        JButton backButton = new JButton("← Themen");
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

        backButton.addActionListener(_ -> {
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

    /**
     * Gibt das Hauptpanel zurück.
     * @return JPanel mit allen Spiel-Komponenten
     */
    public JPanel getMainPanel() {
        return mainPanel;
    }

    /**
     * Setzt den Callback, der ausgeführt wird, wenn der Spieler zurück zu den Themen wechselt.
     * @param r Runnable, das beim Zurück-Button ausgeführt wird
     */
    public void setOnBackToThemes(Runnable r) {
        this.onBackToThemes = r;
    }

    /**
     * Gibt den 50:50-Joker-Button zurück.
     * @return JButton für den 50:50-Joker
     */
    public JButton getFiftyFiftyButton() {
        return fiftyFiftyButton;
    }

    /**
     * Zeigt eine Frage mit den gegebenen Antworten an.
     * @param question Text der Frage
     * @param answers Liste der Antwortmöglichkeiten
     * @param answerHandler Callback, das den Index der gewählten Antwort erhält
     */
    public void showQuestion(String question, List<String> answers, IntConsumer answerHandler) {
        questionLabel.setText("<html><center>" + question + "</center></html>");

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
            btn.addActionListener(_ -> answerHandler.accept(index));
            answerButtons[i] = btn;

            answerPanel.add(btn);
            answerPanel.add(Box.createVerticalStrut(15));
        }

        answerPanel.revalidate();
        answerPanel.repaint();
    }

    /**
     * Markiert eine Antwort als korrekt.
     * @param index Index der richtigen Antwort
     */
    public void markCorrect(int index) {
        answerButtons[index].setBackground(Color.GREEN);
        disableAllAnswers();
    }

    /**
     * Markiert eine Antwort als falsch.
     * @param index Index der falschen Antwort
     */
    public void markWrong(int index) {
        answerButtons[index].setBackground(Color.RED);
        disableAllAnswers();
    }

    /**
     * Versteckt eine Antwort und deaktiviert den Button.
     * @param index Index des Antwortbuttons
     */
    public void hideAnswer(int index) {
        if (answerButtons == null) return;
        if (index < 0 || index >= answerButtons.length) return;
        answerButtons[index].setVisible(false);
        answerButtons[index].setEnabled(false);
    }

    /** Deaktiviert alle Antwortbuttons */
    public void disableAllAnswers() {
        if (answerButtons == null) return;
        for (JButton b : answerButtons) b.setEnabled(false);
    }

    /**
     * Aktualisiert den Timer.
     * @param seconds verbleibende Sekunden
     */
    public void updateTimer(int seconds) {
        timerLabel.setText("⏱ Zeit: " + seconds + " s");
    }

    /**
     * Aktiviert oder deaktiviert die Anzeige von Timer und 50:50-Joker.
     * @param enabled true = sichtbar, false = versteckt
     */
    public void setTimeLimitEnabled(boolean enabled) {
        timerLabel.setVisible(enabled);
        fiftyFiftyButton.setVisible(enabled);
    }
}


