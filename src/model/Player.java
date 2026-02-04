package model;

/**
 * Die Player-Klasse repräsentiert einen Spieler im Quiz-Spiel.
 * Sie enthält den Spielernamen und den Highscore des Spielers.
 */
public class Player {
    /** Name des Spielers */
    private String name;

    /** Highscore des Spielers */
    private int highScore;

    /**
     * Konstruktor zum Erstellen eines Spielers
     *
     * @param name      Name des Spielers
     * @param highScore Highscore des Spielers
     */
    public Player(String name, int highScore) {
        this.name = name;
        this.highScore = highScore;
    }

    /**
     * Gibt den Namen des Spielers zurück
     *
     * @return Name des Spielers
     */
    public String getName() {
        return name;
    }

    /**
     * Setzt den Namen des Spielers
     *
     * @param name Neuer Name des Spielers
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gibt den Highscore des Spielers zurück
     *
     * @return Highscore des Spielers
     */
    public int getHighScore() {
        return highScore;
    }

    /**
     * Setzt den Highscore des Spielers
     *
     * @param highScore Neuer Highscore des Spielers
     */
    public void setHighScore(int highScore) {
        this.highScore = highScore;
    }

    /**
     * Gibt eine String-Darstellung des Spielers zurück
     *
     * @return String in der Form "Name - Highscore"
     */
    @Override
    public String toString() {
        return name + " - " + highScore;
    }
}



