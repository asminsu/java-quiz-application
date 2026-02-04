package repository;

import model.Question;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Repository zur Verwaltung von Quizfragen.
 * Lädt Fragen aus einer CSV-Datei und ermöglicht das Hinzufügen, Aktualisieren und Entfernen von Fragen.
 */
public class QuestionRepository {

    /** Pfad zur CSV-Datei mit den Fragen */
    private static final String CSV_FILE = "src/data/questions.csv";

    /** Interne Liste aller Fragen */
    private final List<Question> allQuestions;

    /**
     * Konstruktor
     * Lädt beim Erstellen alle Fragen aus der CSV-Datei.
     */
    public QuestionRepository() {
        allQuestions = new ArrayList<>();
        loadFromCSV();
    }

    /**
     * Lädt alle Fragen aus der CSV-Datei.
     * Überspringt die Header-Zeile und ignoriert fehlerhafte Einträge.
     */
    private void loadFromCSV() {
        allQuestions.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader(CSV_FILE))) {
            reader.readLine(); // Header-Zeile überspringen

            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";", -1);
                if (parts.length < 8) continue;

                String topic = parts[1].trim();
                String questionText = parts[2].trim();
                String[] answers = new String[]{parts[3].trim(), parts[4].trim(), parts[5].trim(), parts[6].trim()};

                try {
                    // CSV verwendet 1-basierte Indizes, intern 0-basiert
                    int correctIndex = Integer.parseInt(parts[7].trim()) - 1;

                    // Standard-Difficulty MEDIUM, falls nicht angegeben
                    Question.Difficulty difficulty = Question.Difficulty.MEDIUM;
                    if (parts.length > 8 && !parts[8].trim().isEmpty()) {
                        try {
                            difficulty = Question.Difficulty.valueOf(parts[8].trim().toUpperCase());
                        } catch (IllegalArgumentException ignored) {}
                    }

                    allQuestions.add(new Question(questionText, answers, correctIndex, topic, difficulty));
                } catch (NumberFormatException e) {
                    System.err.println("Fehler beim Parsen der Zeile: " + line);
                }
            }

        } catch (FileNotFoundException e) {
            System.err.println("CSV-Datei nicht gefunden: " + CSV_FILE);
        } catch (IOException e) {
            System.err.println("Fehler beim Lesen der CSV-Datei: " + e.getMessage());
        }
    }

    /**
     * Gibt alle Fragen für ein bestimmtes Thema zurück.
     *
     * @param topic Themenname
     * @return Liste von Fragen für das Thema
     */
    public List<Question> getQuestionsByTopic(String topic) {
        String normalizedTopic = topic.trim().toLowerCase();

        return allQuestions.stream()
                .filter(q -> q.getTopic().toLowerCase().equals(normalizedTopic))
                .collect(Collectors.toList());
    }

    /**
     * Fügt eine neue Frage hinzu und speichert sie in der CSV-Datei.
     *
     * @param q Frage-Objekt
     */
    public void addQuestion(Question q) {
        allQuestions.add(q);
        saveToCSV();
    }

    /**
     * Aktualisiert eine bestehende Frage.
     *
     * @param original Original-Frage
     * @param updated  Neue Version der Frage
     */
    public void updateQuestion(Question original, Question updated) {
        int index = allQuestions.indexOf(original);
        if (index != -1) {
            allQuestions.set(index, updated);
            saveToCSV();
        }
    }

    /**
     * Entfernt eine Frage anhand des Themas und Indexes.
     *
     * @param topic Thema der Frage
     * @param idx   Index innerhalb des Themas
     */
    public void removeQuestion(String topic, int idx) {
        List<Question> filtered = getQuestionsByTopic(topic);
        if (idx < 0 || idx >= filtered.size()) return;
        Question toRemove = filtered.get(idx);
        allQuestions.remove(toRemove);
        saveToCSV();
    }

    /**
     * Speichert alle Fragen in der CSV-Datei.
     * Header-Zeile wird automatisch erzeugt.
     */
    private void saveToCSV() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(CSV_FILE))) {
            pw.println("id;topic;question;answerA;answerB;answerC;answerD;correctAnswer;difficulty");
            int id = 1;
            for (Question q : allQuestions) {
                pw.printf("%d;%s;%s;%s;%s;%s;%s;%d;%s%n",
                        id++,
                        q.getTopic(),
                        q.getQuestion(),
                        q.getAnswers()[0],
                        q.getAnswers()[1],
                        q.getAnswers()[2],
                        q.getAnswers()[3],
                        q.getCorrectIndex() + 1, // CSV 1-basiert
                        q.getDifficulty().name()
                );
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


