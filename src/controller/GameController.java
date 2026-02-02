package controller;

import model.Highscore;
import model.Question;
import repository.HighscoreRepository;
import repository.QuestionRepository;
import view.GameView;

import javax.swing.Timer;
import java.util.List;
import java.util.function.IntConsumer;

public class GameController {

    private static final int POINTS_PER_CORRECT_ANSWER = 10;
    private static final int DELAY_BEFORE_NEXT_QUESTION_MS = 800;

    private final List<Question> questions;
    private final GameView view;
    private final HighscoreRepository highscoreRepo;
    private final String playerName;
    private final IntConsumer scoreCallback;

    private int currentQuestionIndex = 0;
    private int score = 0;

    public GameController(String theme, String playerName, IntConsumer scoreCallback) {
        this.playerName = playerName;
        this.scoreCallback = scoreCallback;
        this.highscoreRepo = new HighscoreRepository();
        this.view = new GameView();

        QuestionRepository questionRepo = new QuestionRepository();
        this.questions = questionRepo.getQuestionsByTopic(theme);

        if (questions.isEmpty()) {
            showNoQuestionsMessage(theme);
        } else {
            showCurrentQuestion();
        }
    }

    private void showNoQuestionsMessage(String theme) {
        view.showEndMessage("Fuer das Thema \"" + theme + "\" sind keine Fragen vorhanden.");
    }

    private void showCurrentQuestion() {
        Question question = questions.get(currentQuestionIndex);
        view.showQuestion(question.getQuestion(), question.getAnswers(), this::handleAnswer);
    }

    private void handleAnswer(int selectedAnswerIndex) {
        Question currentQuestion = questions.get(currentQuestionIndex);
        boolean isCorrect = (selectedAnswerIndex == currentQuestion.getCorrectIndex());

        if (isCorrect) {
            score += POINTS_PER_CORRECT_ANSWER;
            view.markCorrect(selectedAnswerIndex);
        } else {
            view.markWrong(selectedAnswerIndex);
            view.markCorrect(currentQuestion.getCorrectIndex());
        }

        currentQuestionIndex++;

        Timer delayTimer = new Timer(DELAY_BEFORE_NEXT_QUESTION_MS, e -> proceedToNextQuestionOrEnd());
        delayTimer.setRepeats(false);
        delayTimer.start();
    }

    private void proceedToNextQuestionOrEnd() {
        if (currentQuestionIndex < questions.size()) {
            showCurrentQuestion();
        } else {
            endGame();
        }
    }

    private void endGame() {
        highscoreRepo.addHighscore(new Highscore(playerName, score));
        view.showEndMessage("Spiel beendet!\n" + playerName + " hat " + score + " Punkte erreicht.");
        scoreCallback.accept(score);
    }
}
