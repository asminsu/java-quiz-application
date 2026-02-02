package controller;

import main.MainMenu;
import model.Highscore;
import model.Question;
import repository.HighscoreRepository;
import repository.QuestionRepository;
import view.GameView;

import javax.swing.*;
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
    private final boolean timeLimit;

    private Timer gameTimer;
    private int timeRemaining = 30;

    public GameController(String theme, String playerName, JPanel rootPanel, IntConsumer scoreCallback, boolean timeLimit) {
        this.playerName = playerName;
        this.scoreCallback = scoreCallback;
        this.rootPanel = rootPanel;
        this.timeLimit = timeLimit;

        // Alle Fragen zum gewählten Thema laden
        this.questions = new QuestionRepository().getQuestionsByTopic(theme);

        // GameView initialisieren (öffnet eigenes Fenster)
        this.view = new GameView(timeLimit);

        // Prüfen, ob Fragen existieren
        if (questions.isEmpty()) {
            view.showEndMessage("Für das Thema \"" + theme + "\" sind keine Fragen vorhanden.");
            return;
        }
        loadNextQuestion();
    }

    private void loadNextQuestion() {
        if (index >= questions.size()) {
            endGame();
            return;
        }

        Question q = questions.get(index);
        view.showQuestion(q.getQuestion(), q.getAnswers(), this::handleAnswer);

        // Timer starten wenn aktiviert
        if (timeLimit) {
            startTimer();
        }
    }

    private void startTimer() {
        timeRemaining = 30;
        view.updateTimer(timeRemaining);

        if (gameTimer != null) {
            gameTimer.stop();
        }

        gameTimer = new Timer(1000, e -> {
            timeRemaining--;
            view.updateTimer(timeRemaining);

            if (timeRemaining <= 0) {
                gameTimer.stop();
                // Zeit abgelaufen - als falsch werten
                Question q = questions.get(index);
                view.markWrong(-1); // keine Antwort markieren
                view.markCorrect(q.getCorrectIndex());
                index++;

                Timer t = new Timer(800, ev -> loadNextQuestion());
                t.setRepeats(false);
                t.start();
            }
        });
        gameTimer.start();
    }

    private void handleAnswer(int selectedIndex) {
        if (gameTimer != null) {
            gameTimer.stop();
        }

        Question q = questions.get(index);

        if (selectedIndex == q.getCorrectIndex()) {
            score += 10; // 10 Punkte pro richtige Antwort
            view.markCorrect(selectedIndex);
        } else {
            view.markWrong(selectedIndex);
            view.markCorrect(q.getCorrectIndex());
        }
        index++;

        Timer t = new Timer(800, e -> loadNextQuestion());
        t.setRepeats(false);
        t.start();
    }

    private void endGame() {
        if (gameTimer != null) {
            gameTimer.stop();
        }

        // Alten Highscore holen BEVOR wir aktualisieren
        Highscore existingHighscore = highscoreRepo.findByName(playerName);
        int oldHighscore = existingHighscore != null ? existingHighscore.getScore() : 0;

        // Highscore aktualisieren (nur wenn neuer Score höher ist)
        highscoreRepo.updateOrAddHighscore(playerName, score);

        // Nachricht erstellen
        String message = "Spiel beendet!\nPunkte: " + score;
        if (score > oldHighscore) {
            message += "\n🎉 Neuer Highscore!";
        } else {
            message += "\nDein Highscore: " + oldHighscore;
        }

        view.showEndMessage(message);

        // Den höheren Wert an den Callback übergeben
        int displayScore = Math.max(score, oldHighscore);
        scoreCallback.accept(displayScore);

        // Hauptmenü wieder anzeigen
        rootPanel.removeAll();
        MainMenu.showMainMenu(playerName);
        MainMenu.showAdminButton();
        rootPanel.revalidate();
        rootPanel.repaint();
    }
}
