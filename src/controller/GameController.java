package controller;

import main.MainMenu;
import model.Highscore;
import model.Question;
import model.Player;
import repository.HighscoreRepository;
import repository.QuestionRepository;
import repository.PlayerRepository;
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

    private boolean fiftyFiftyUsed = false;

    private final boolean timeLimitEnabled;
    private Timer questionTimer;
    private int remainingSeconds;

    private final GameView view;
    private final HighscoreRepository highscoreRepo = new HighscoreRepository();
    private final PlayerRepository playerRepo = new PlayerRepository();

    private final String playerName;
    private final IntConsumer scoreCallback;
    private final JPanel rootPanel;

    public GameController(String theme, String playerName, JPanel rootPanel, IntConsumer scoreCallback, boolean timeLimitEnabled) {
        this.playerName = playerName;
        this.scoreCallback = scoreCallback;
        this.rootPanel = rootPanel;
        this.timeLimitEnabled = timeLimitEnabled;

        // Fragen laden & nach Schwierigkeit sortieren
        this.questions = new QuestionRepository().getQuestionsByTopic(theme);
        questions.sort(Comparator.comparing(Question::getDifficulty));

        this.view = new GameView();

        view.getFiftyFiftyButton().addActionListener(e -> useFiftyFifty());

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

    private void loadNextQuestion() {
        if (questionTimer != null) {
            questionTimer.stop();
        }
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

    private void startTimer() {
        remainingSeconds = 30;
        view.updateTimer(remainingSeconds);

        questionTimer = new Timer(1000, e -> {
            remainingSeconds--;
            view.updateTimer(remainingSeconds);

            if (remainingSeconds <= 0) {
                questionTimer.stop();
                timeRanOut();
            }
        });
        questionTimer.start();
    }

    private void timeRanOut() {
        view.disableAllAnswers();

        JOptionPane.showMessageDialog(
                rootPanel,
                "⏰ Zeit abgelaufen!\\nSpiel beendet."
        );
        endGame();
    }

    private void handleAnswer(int selectedIndex) {
        if (questionTimer  != null) {
            questionTimer.stop();
        }
        Question q = questions.get(index);

        if (selectedIndex == q.getCorrectIndex()) {
            score += q.getPoints();
            view.markCorrect(selectedIndex);

            javax.swing.Timer t = new javax.swing.Timer(800, e -> {
                index++;
                loadNextQuestion();
            });
            t.setRepeats(false);
            t.start();

        } else {
            view.markWrong(selectedIndex);
            view.markCorrect(q.getCorrectIndex());

            javax.swing.Timer t = new javax.swing.Timer(800, e -> endGame());
            t.setRepeats(false);
            t.start();
        }
    }

    private void endGame() {
        highscoreRepo.addHighscore(new Highscore(playerName, score));

        Player player = playerRepo.findByName(playerName);
        if (player == null) {
            player = new Player(playerName, score);
            playerRepo.add(player);
        }else {
            player.addScore(score);
            playerRepo.add(player);
        }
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

        view.hideAnswer(wrongIndices.get(0).intValue());
        view.hideAnswer(wrongIndices.get(1).intValue());

        fiftyFiftyUsed = true;
        view.getFiftyFiftyButton().setEnabled(false);
    }
}
