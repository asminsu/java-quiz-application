package model;

import java.util.ArrayList;
import java.util.List;

public class Question {
    private String question;
    private String[] answers;  //Antwortmöglichkeiten A-D
    private int correctIndex;
    private String topic;
    private Difficulty difficulty;

    public Question(String question, String[] answers, int correctIndex, String topic, Difficulty difficulty) {
        this.question = question;
        this.answers = answers;
        this.correctIndex = correctIndex;
        this.topic = topic;
        this.difficulty = difficulty;
    }

    public List<Integer> getWrongAnswerIndices() {
        List<Integer> wrong= new ArrayList<>();
        for (int i = 0; i < answers.length; i++) {
            if (i != correctIndex) {
                wrong.add(i);
            }
        }
        return wrong;
    }

    //Getter
    public String getQuestion() {
        return question;
    }

    public String[] getAnswers() {
        return answers;
    }

    public int getCorrectIndex() {
        return correctIndex;
    }

    public String getTopic() {
        return topic;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public int getPoints() {
        return switch (difficulty) {
            case EASY -> 10;
            case MEDIUM -> 50;
            case HARD -> 100;
        };
    }

    //BRAUCHE ICH DAS ?
    public void setQuestion(String question) {
        this.question = question;
    }

    public void setAnswers(String[] answers) {
        this.answers = answers;
    }

    public void setCorrectIndex(int correctIndex) {
        this.correctIndex = correctIndex;
    }
    public void setTopic(String topic) {
        this.topic = topic;
    }
    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public enum Difficulty { EASY, MEDIUM, HARD }
}


