package repository;

import model.Question;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class QuestionRepository {

    private static final String CSV_FILE = "src/data/questions.csv";

    private final List<Question> allQuestions;

    public QuestionRepository() {
        allQuestions = new ArrayList<>();
        loadFromCSV();
    }

    // --- CSV laden ---
    private void loadFromCSV() {
        allQuestions.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader(CSV_FILE))) {
            // Header-Zeile überspringen
            reader.readLine();

            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";", -1);
                if (parts.length < 8) continue;

                String topic = parts[1].trim();
                String questionText = parts[2].trim();
                String[] answers = new String[]{parts[3].trim(), parts[4].trim(), parts[5].trim(), parts[6].trim()};

                try {
                    // CSV verwendet 1-basierte Indizes (1-4), intern 0-basiert (0-3)
                    int correctIndex = Integer.parseInt(parts[7].trim()) - 1;
                    // Standard-Difficulty ist MEDIUM, wenn nicht in CSV vorhanden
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
    //gibt alle Fragen für ein bestimmtes Thema zurück
    public List<Question> getQuestionsByTopic(String topic) {
        String normalizedTopic = topic.trim().toLowerCase();

        return allQuestions.stream()
                .filter(q -> q.getTopic().toLowerCase().equals(normalizedTopic))
                .collect(Collectors.toList());
    }

    //Neue Frage hinzufügen
    public void addQuestion(Question q) {
        allQuestions.add(q);
        saveToCSV();
    }

    //Frage bearbeiten
    public void updateQuestion(Question original, Question updated) {
        int index = allQuestions.indexOf(original);
        if (index != -1) {
            allQuestions.set(index, updated);
            saveToCSV();
        }
    }

    //Frage löschen anhand Thema + Index
    public void removeQuestion(String topic, int idx) {
        List<Question> filtered = getQuestionsByTopic(topic);
        if (idx < 0 || idx >= filtered.size()) return;
        Question toRemove = filtered.get(idx);
        allQuestions.remove(toRemove);
        saveToCSV();
    }

    //Änderung in Csv speichern
    private void saveToCSV() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(CSV_FILE))) {
            // Header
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
                        q.getDifficulty().name() // 🔹 Difficulty speichern
                );
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

