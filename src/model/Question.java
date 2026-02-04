package model;

/**
 * Die Question-Klasse repräsentiert eine Quiz-Frage.
 * Sie enthält die Frage selbst, mögliche Antworten, den Index der richtigen Antwort,
 * das zugehörige Thema und die Schwierigkeit.
 */
public class Question {
    /** Der Text der Frage */
    private String question;

    /** Antwortmöglichkeiten A-D */
    private String[] answers;

    /** Index der korrekten Antwort im Array answers */
    private int correctIndex;

    /** Thema der Frage */
    private final String topic;

    /** Schwierigkeit der Frage */
    private Difficulty difficulty;

    /**
     * Konstruktor zum Erstellen einer Frage
     *
     * @param question     Der Text der Frage
     * @param answers      Array der Antwortmöglichkeiten (A-D)
     * @param correctIndex Index der richtigen Antwort (0-3)
     * @param topic        Thema der Frage
     * @param difficulty   Schwierigkeit der Frage
     */
    public Question(String question, String[] answers, int correctIndex, String topic, Difficulty difficulty) {
        this.question = question;
        this.answers = answers;
        this.correctIndex = correctIndex;
        this.topic = topic;
        this.difficulty = difficulty;
    }

    // ----------------------------
    // Getter
    // ----------------------------

    /**
     * Gibt die Frage zurück
     *
     * @return Frage-Text
     */
    public String getQuestion() {
        return question;
    }

    /**
     * Gibt die Antwortmöglichkeiten zurück
     *
     * @return Array der Antworten
     */
    public String[] getAnswers() {
        return answers;
    }

    /**
     * Gibt den Index der korrekten Antwort zurück
     *
     * @return Index der richtigen Antwort
     */
    public int getCorrectIndex() {
        return correctIndex;
    }

    /**
     * Gibt das Thema der Frage zurück
     *
     * @return Thema der Frage
     */
    public String getTopic() {
        return topic;
    }

    /**
     * Gibt die Schwierigkeit der Frage zurück
     *
     * @return Schwierigkeit (EASY, MEDIUM, HARD)
     */
    public Difficulty getDifficulty() {
        return difficulty;
    }

    /**
     * Berechnet die Punktzahl für die Frage basierend auf der Schwierigkeit
     *
     * @return Punkte für die Frage
     */
    public int getPoints() {
        return switch (difficulty) {
            case EASY -> 10;
            case MEDIUM -> 50;
            case HARD -> 100;
        };
    }

    // ----------------------------
    // Setter
    // ----------------------------

    /**
     * Setzt den Text der Frage
     *
     * @param question Neuer Frage-Text
     */
    public void setQuestion(String question) {
        this.question = question;
    }

    /**
     * Setzt die Antwortmöglichkeiten
     *
     * @param answers Array der neuen Antworten
     */
    public void setAnswers(String[] answers) {
        this.answers = answers;
    }

    /**
     * Setzt den Index der korrekten Antwort
     *
     * @param correctIndex Neuer Index der richtigen Antwort
     */
    public void setCorrectIndex(int correctIndex) {
        this.correctIndex = correctIndex;
    }

    /**
     * Setzt die Schwierigkeit der Frage
     *
     * @param difficulty Neue Schwierigkeit
     */
    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    /**
     * Die Difficulty-Enumeration beschreibt die möglichen Schwierigkeitsgrade einer Frage
     */
    public enum Difficulty { EASY, MEDIUM, HARD }
}



