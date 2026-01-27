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
        try (BufferedReader br = new BufferedReader(new FileReader(CSV_FILE))) {
            String line;
            boolean firstLine = true;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                if (firstLine) { // Header überspringen
                    firstLine = false;
                    continue;
                }
                String[] parts = line.split(";", -1); // auch leere Felder zulassen
                if (parts.length < 9) {
                    System.err.println("Ungültige Zeile (zu wenige Spalten): " + line);
                    continue;
                }

                try {
                    String topic = parts[1].trim();
                    String questionText = parts[2].trim();
                    String[] answers = new String[]{
                            parts[3].trim(),
                            parts[4].trim(),
                            parts[5].trim(),
                            parts[6].trim()
                    };
                    int correctIndex = Integer.parseInt(parts[7].trim()) - 1;
                    if (correctIndex < 0 || correctIndex > 3) {
                        System.err.println("Ungültiger correctIndex in Zeile: " + line);
                        continue;
                    }

                    Question.Difficulty difficulty = Question.Difficulty.valueOf(parts[8].toUpperCase());

                    allQuestions.add(new Question(questionText, answers, correctIndex, topic, difficulty));

                } catch (Exception e) {
                    System.err.println("Fehler beim Parsen der Zeile: " + line);
                    e.printStackTrace();
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + CSV_FILE);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // --- Fragen nach Thema ---
    public List<Question> getQuestionsByTopic(String topic) {
        return allQuestions.stream()
                .filter(q -> q.getTopic().equalsIgnoreCase(topic.trim()))
                .collect(Collectors.toList());
    }

    // --- Frage hinzufügen ---
    public void addQuestion(Question q) {
        allQuestions.add(q);
        saveToCSV();
    }

    // --- Frage bearbeiten ---
    public void updateQuestion(Question original, Question updated) {
        int idx = allQuestions.indexOf(original);
        if (idx != -1) {
            allQuestions.set(idx, updated);
            saveToCSV();
        }
    }

    // --- Frage löschen ---
    public void removeQuestion(String topic, int idx) {
        List<Question> filtered = getQuestionsByTopic(topic);
        if (idx < 0 || idx >= filtered.size()) return;
        Question toRemove = filtered.get(idx);
        allQuestions.remove(toRemove);
        saveToCSV();
    }

    // --- CSV speichern ---
    private void saveToCSV() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(CSV_FILE))) {
            // Header mit Difficulty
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
                        q.getCorrectIndex() + 1,       // 0–3
                        q.getDifficulty().name()   // Difficulty speichern
                );
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


