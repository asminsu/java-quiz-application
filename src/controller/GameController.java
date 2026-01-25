package controller;

import model.Highscore;
import model.Question;
import repository.HighscoreRepository;
import repository.QuestionRepository;
import view.GameView;

import javax.swing.*;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntConsumer;

public class GameController {

    private final List<Question> questions;
    private int index = 0;
    private int score = 0;

    private final GameView view;
    private final HighscoreRepository highscoreRepo = new HighscoreRepository();

    private final String playerName;
    private final IntConsumer scoreCallback;
    private final JPanel rootPanel;

    public GameController(
            String theme,
            String playerName,
            JPanel rootPanel,
            IntConsumer scoreCallback
    ) {
        this.playerName = playerName;
        this.scoreCallback = scoreCallback;
        this.rootPanel = rootPanel;

        // Fragen laden
        this.questions = new QuestionRepository().getQuestionsByTopic(theme);

        // GameView erstellen
        this.view = new GameView();

        // 🔙 Zurück → THEMENAUSWAHL
        view.setOnBackToThemes(() -> {
            rootPanel.removeAll();
            new ThemeController(playerName, rootPanel);
            rootPanel.revalidate();
            rootPanel.repaint();
        });

        // Eventhandler für Antworten
        view.setAnswerHandler(this::handleAnswer);

        // Falls keine Fragen existieren
        if (questions.isEmpty()) {
            JOptionPane.showMessageDialog(
                    rootPanel,
                    "Für das Thema \"" + theme + "\" sind keine Fragen vorhanden."
            );
            rootPanel.removeAll();
            new ThemeController(playerName, rootPanel);
            rootPanel.revalidate();
            rootPanel.repaint();
            return;
        }

        // Game anzeigen
        rootPanel.removeAll();
        rootPanel.add(view.getMainPanel());
        rootPanel.revalidate();
        rootPanel.repaint();

        loadNextQuestion();
    }

    private void loadNextQuestion() {
        if (index >= questions.size()) {
            // Highscore speichern
            highscoreRepo.addHighscore(new Highscore(playerName, score));
            scoreCallback.accept(score);

            JOptionPane.showMessageDialog(
                    rootPanel,
                    "Spiel beendet!\n" + playerName + " hat " + score + " Punkte erreicht."
            );

            // Nach Spielende → Themenauswahl
            rootPanel.removeAll();
            new ThemeController(playerName, rootPanel);
            rootPanel.revalidate();
            rootPanel.repaint();
            return;
        }

        Question q = questions.get(index);

        // String[] → List<String> umwandeln
        List<String> answers = Arrays.asList(q.getAnswers());

        view.showQuestion(q.getQuestion(), answers, this::handleAnswer);
    }

    private void handleAnswer(int selectedIndex) {
        Question q = questions.get(index);

        if (selectedIndex == q.getCorrectIndex()) {
            score += 10;
            view.markCorrect(selectedIndex);
        } else {
            view.markWrong(selectedIndex);
            view.markCorrect(q.getCorrectIndex());
        }

        index++;

        // Nächste Frage nach kurzer Pause automatisch laden
        javax.swing.Timer t = new javax.swing.Timer(800, e -> loadNextQuestion());
        t.setRepeats(false);
        t.start();
    }
}
