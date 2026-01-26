package controller;

import main.MainMenu;
import model.Highscore;
import model.Question;
import repository.HighscoreRepository;
import repository.QuestionRepository;
import view.GameView;

import javax.swing.*;
import java.util.Arrays;
import java.util.Comparator;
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

    public GameController(String theme, String playerName, JPanel rootPanel, IntConsumer scoreCallback) {
        this.playerName = playerName;
        this.scoreCallback = scoreCallback;
        this.rootPanel = rootPanel;

        // Fragen laden und nach Schwierigkeit sortieren
        this.questions = new QuestionRepository().getQuestionsByTopic(theme);
        questions.sort(Comparator.comparing(Question::getDifficulty));

        // GameView erstellen
        this.view = new GameView();

        // 🔙 Zurück → THEMENAUSWAHL
        view.setOnBackToThemes(() -> {
            rootPanel.removeAll();
            new ThemeController(playerName, rootPanel);
            rootPanel.revalidate();
            rootPanel.repaint();
        });

        // Falls keine Fragen existieren
        if (questions.isEmpty()) {
            JOptionPane.showMessageDialog(rootPanel,
                    "Für das Thema \"" + theme + "\" sind keine Fragen vorhanden.");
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
            endGame();
            return;
        }

        Question q = questions.get(index);

        // String[] → List<String> für GameView
        List<String> answers = Arrays.asList(q.getAnswers());

        view.showQuestion(q.getQuestion(), answers, selectedIndex -> handleAnswer(selectedIndex, q));
    }

    private void handleAnswer(int selectedIndex, Question q) {
        // Antwort prüfen
        if (selectedIndex == q.getCorrectIndex()) {
            score += q.getPoints();
            view.markCorrect(selectedIndex);
        } else {
            view.markWrong(selectedIndex);
            view.markCorrect(q.getCorrectIndex());
            // Falsche Antwort → sofort Spiel beenden nach kurzer Pause
            javax.swing.Timer t = new javax.swing.Timer(800, e -> endGame());
            t.setRepeats(false);
            t.start();
            return;
        }

        // Index erhöhen und nächste Frage nach kurzer Pause laden
        index++;
        javax.swing.Timer t = new javax.swing.Timer(800, e -> loadNextQuestion());
        t.setRepeats(false);
        t.start();
    }

    private void endGame() {
        // Highscore speichern
        highscoreRepo.addHighscore(new Highscore(playerName, score));
        scoreCallback.accept(score);

        JOptionPane.showMessageDialog(rootPanel,
                "Spiel beendet!\n" + playerName + " hat " + score + " Punkte erreicht.");

        // → zurück zum Hauptmenü
        rootPanel.removeAll();
        MainMenu.showMainMenu(playerName);
        rootPanel.revalidate();
        rootPanel.repaint();
    }
}

