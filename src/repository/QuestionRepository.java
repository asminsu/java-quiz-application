package repository;

import model.Question;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class QuestionRepository {

    private static final String CSV_FILE = "src/data/questions.csv";
    private static final String DELIMITER = ";";
    private static final int EXPECTED_COLUMNS = 8;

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
            String _ = reader.readLine();

            String line;
            boolean firstLine = true;
            while ((line = br.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                String[] parts = line.split(";", -1); //auch leere Felder
                if (parts.length < 8) continue;//damit alle Felder da sind

                String topic = parts[1].trim();
                String questionText = parts[2].trim();
                String[] answers = new String[]{parts[3].trim(), parts[4].trim(), parts[5].trim(),  parts[6].trim()};

                try {
                    int correctIndex = Integer.parseInt(parts[7]);
                    allQuestions.add(new Question(questionText, answers, correctIndex, topic));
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
            //Header
            pw.println("id,topic,question,answerA,answerB,answerC,answerD,correctAnswer");
            int id = 1;
            for (Question q : allQuestions) {
                pw.printf("%d;%s;%s;%s;%s;%s;%s;%d%n",
                id++,
                q.getTopic(),
                q.getQuestion(),
                q.getAnswers()[0],
                q.getAnswers()[1],
                q.getAnswers()[2],
                q.getAnswers()[3],
                q.getCorrectIndex()
            );
        }
    } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

