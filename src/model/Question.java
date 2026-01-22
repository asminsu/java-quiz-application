package model;

public class Question {
    private String question;
    private String[] answers;  //Antwortmöglichkeiten A-D
    private int correctIndex;
    private String topic;

    public Question(String question, String[] answers, int correctIndex, String topic) {
        this.question = question;
        this.answers = answers;
        this.correctIndex = correctIndex;
        this.topic = topic;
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


    public void setQuestion(String question) {
        this.question = question;
    }

    public void setAnswers(String[] answers) {
        this.answers = answers;
    }

    public void setCorrectIndex(int correctIndex) {
        this.correctIndex = correctIndex;
    }
}


