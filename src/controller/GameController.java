package controller;

import model.Highscore;
import model.Question;
import repository.HighscoreRepository;
import repository.QuestionRepository;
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
