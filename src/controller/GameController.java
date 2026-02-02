package controller;

import main.MainMenu;
import model.Highscore;
import model.Question;
import model.Player;
import repository.HighscoreRepository;
import repository.QuestionRepository;
import repository.PlayerRepository;
import view.GameView;

import java.util.List;
import java.util.function.IntConsumer;

public class GameController {
    private final List<Question> questions;
    private int index = 0;
    private int score = 0;

    private final GameView view;
    private final HighscoreRepository highscoreRepo = new  HighscoreRepository();
    private final String playerName;
    private final IntConsumer scoreCallback;
    private final JPanel rootPanel;

    public GameController(String theme, String playerName, IntConsumer scoreCallback) {
        this.playerName = playerName;
        this.scoreCallback = scoreCallback;

        //Alle Fragen zum gewählten Thema laden
        this.questions = new QuestionRepository().getQuestionsByTopic(theme);

        //GameView initialisieren
        this.view = new GameView();
        //Eventhandler
        view.setanswerHandler(this::handleAnswer);

        //Prüfen, ob Fragen existieren
        if (questions.isEmpty()) {
            view.showEndMessage(
                    "Für das Thema \"" + theme + "\" sind keine Fragen vorhanden."
            );
            return;
        }
        loadNextQuestion();
    }

    private void showNoQuestionsMessage(String theme) {
        view.showEndMessage("Fuer das Thema \"" + theme + "\" sind keine Fragen vorhanden.");
    }

    private void showCurrentQuestion() {
        Question question = questions.get(currentQuestionIndex);
        view.showQuestion(question.getQuestion(), question.getAnswers(), this::handleAnswer);
    }

    private void loadNextQuestion() {
        if (index >= questions.size()) {
            highscoreRepo.addHighscore(new Highscore(playerName, score));
            view.showEndMessage("Spiel beendet!\n" + playerName + " hat " + score + " Punkte erreicht.");
            scoreCallback.accept(score);
            return;
        }
        Question q = questions.get(index);
        view.showQuestion(q.getQuestion(), q.getAnswers(), choice -> handleAnswer(choice));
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

        javax.swing.Timer t = new javax.swing.Timer(800, e -> loadNextQuestion());
        t.setRepeats(false);
        t.start();
    }
}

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
