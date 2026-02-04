package controller;

import main.MainMenu;
import model.Question;
import repository.QuestionRepository;
import repository.PlayerRepository;
import view.GameView;

import javax.swing.*;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.IntConsumer;

/**
 * Controller für das Spiel-Panel.
 * Lädt Fragen eines Themas, verwaltet die Spiel-Logik, Punkte, Timer und Joker (50/50).
 */
public class GameController {

    private final List<Question> questions;
    private int index = 0;
    private int score = 0;

    private boolean fiftyFiftyUsed = false;
    private final boolean timeLimitEnabled;
    private Timer questionTimer;
    private int remainingSeconds;

    private final GameView view;
    private final PlayerRepository playerRepo = new PlayerRepository();

    private final String playerName;
    private final IntConsumer scoreCallback;
    private final JPanel rootPanel;

    /**
     * Konstruktor. Initialisiert das Spiel, lädt Fragen und zeigt das erste Frage-Panel.
     *
     * @param theme Das Thema für die Fragen
     * @param playerName Name des Spielers
     * @param rootPanel Panel, in dem das Spiel angezeigt wird
     * @param scoreCallback Callback, um die Punktzahl zu übergeben
     * @param timeLimitEnabled Ob ein Zeitlimit aktiviert werden soll
     */
    public GameController(String theme, String playerName, JPanel rootPanel, IntConsumer scoreCallback, boolean timeLimitEnabled) {
        this.playerName = playerName;
        this.scoreCallback = scoreCallback;
        this.rootPanel = rootPanel;
        this.timeLimitEnabled = timeLimitEnabled;

        // Fragen laden & nach Schwierigkeit sortieren
        this.questions = new QuestionRepository().getQuestionsByTopic(theme);
        questions.sort(Comparator.comparing(Question::getDifficulty));

        this.view = new GameView();
        view.setTimeLimitEnabled(timeLimitEnabled);

        view.getFiftyFiftyButton().addActionListener(_ -> useFiftyFifty());

        // Zurück zum Themen-Panel
        view.setOnBackToThemes(() -> {
            rootPanel.removeAll();
            new ThemeController(playerName, rootPanel);
            rootPanel.revalidate();
            rootPanel.repaint();
        });

        if (questions.isEmpty()) {
            JOptionPane.showMessageDialog(
                    rootPanel,
                    "Für das Thema \"" + theme + "\" sind keine Fragen vorhanden."
            );
            new ThemeController(playerName, rootPanel);
            return;
        }

        rootPanel.removeAll();
        rootPanel.add(view.getMainPanel());
        rootPanel.revalidate();
        rootPanel.repaint();

        loadNextQuestion();
    }

    /**
     * Lädt die nächste Frage oder beendet das Spiel, wenn keine Fragen mehr vorhanden sind.
     */
    private void loadNextQuestion() {
        if (index >= questions.size()) {
            endGame();
            return;
        }

        Question q = questions.get(index);
        List<String> answers = Arrays.asList(q.getAnswers());

        view.showQuestion(q.getQuestion(), answers, this::handleAnswer);
        if (timeLimitEnabled) {
            startTimer();
        }
    }

    /**
     * Startet den 30-Sekunden-Timer für die aktuelle Frage.
     */
    private void startTimer() {
        remainingSeconds = 30;
        view.updateTimer(remainingSeconds);

        questionTimer = new Timer(1000, _ -> {
            remainingSeconds--;
            view.updateTimer(remainingSeconds);

            if (remainingSeconds <= 0) {
                questionTimer.stop();
                timeRanOut();
            }
        });
        questionTimer.start();
    }

    /**
     * Wird aufgerufen, wenn die Zeit abläuft.
     * Deaktiviert Antworten und beendet das Spiel.
     */
    private void timeRanOut() {
        view.disableAllAnswers();

        JOptionPane.showMessageDialog(
                rootPanel,
                "⏰ Zeit abgelaufen!\nSpiel beendet."
        );
        endGame();
    }

    /**
     * Prüft die Antwort des Spielers und aktualisiert Punkte, Anzeige und Timer.
     *
     * @param selectedIndex Index der vom Spieler ausgewählten Antwort
     */
    private void handleAnswer(int selectedIndex) {
        if (questionTimer != null) {
            questionTimer.stop();
        }
        Question q = questions.get(index);

        if (selectedIndex == q.getCorrectIndex()) {
            score += q.getPoints();
            view.markCorrect(selectedIndex);

            javax.swing.Timer t = new javax.swing.Timer(800, _ -> {
                index++;
                loadNextQuestion();
            });
            t.setRepeats(false);
            t.start();

        } else {
            view.markWrong(selectedIndex);
            view.markCorrect(q.getCorrectIndex());

            javax.swing.Timer t = new javax.swing.Timer(800, _ -> endGame());
            t.setRepeats(false);
            t.start();
        }
    }

    /**
     * Beendet das Spiel, aktualisiert Highscore und ruft MainMenu wieder auf.
     */
    private void endGame() {
        playerRepo.updateHighScore(playerName, score);
        scoreCallback.accept(score);

        JOptionPane.showMessageDialog(
                rootPanel,
                "Spiel beendet!\n" + playerName + " hat " + score + " Punkte erreicht."
        );

        rootPanel.removeAll();
        MainMenu.showMainMenu(playerName);
        rootPanel.revalidate();
        rootPanel.repaint();
    }

    /**
     * Aktiviert den 50/50-Joker und blendet zwei falsche Antworten aus.
     */
    private void useFiftyFifty() {
        if (fiftyFiftyUsed) return;

        Question q = questions.get(index);
        int correct = q.getCorrectIndex();

        List<Integer> wrongIndices = new java.util.ArrayList<>();
        for (int i = 0; i < q.getAnswers().length; i++) {
            if (i != correct) {
                wrongIndices.add(i);
            }
        }
        java.util.Collections.shuffle(wrongIndices);

        view.hideAnswer(wrongIndices.get(0));
        view.hideAnswer(wrongIndices.get(1));

        fiftyFiftyUsed = true;
        view.getFiftyFiftyButton().setEnabled(false);
    }
}





