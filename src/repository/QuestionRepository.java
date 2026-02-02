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

    //Lädt alle Fragen aus der CSV-Datei in allQuestions
    private void loadFromCSV() {
        allQuestions.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader(CSV_FILE))) {
            // Header-Zeile überspringen
            String _ = reader.readLine();

            String line;
            int lineNumber = 1;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                Question question = parseLineToQuestion(line, lineNumber);
                if (question != null) {
                    allQuestions.add(question);
                }
            }

        } catch (FileNotFoundException e) {
            System.err.println("CSV-Datei nicht gefunden: " + CSV_FILE);
        } catch (IOException e) {
            System.err.println("Fehler beim Lesen der CSV-Datei: " + e.getMessage());
        }
    }

    private Question parseLineToQuestion(String line, int lineNumber) {
        String[] columns = line.split(DELIMITER, -1);

        if (columns.length < EXPECTED_COLUMNS) {
            System.err.println("Zeile " + lineNumber + ": Zu wenige Spalten (" + columns.length + " statt " + EXPECTED_COLUMNS + ")");
            return null;
        }

        String topic = columns[1].trim();
        String questionText = columns[2].trim();
        String[] answers = {
            columns[3].trim(),
            columns[4].trim(),
            columns[5].trim(),
            columns[6].trim()
        };

        try {
            // CSV verwendet 1-basierte Indizes (1-4), intern verwenden wir 0-basiert (0-3)
            int correctIndexOneBased = Integer.parseInt(columns[7].trim());
            int correctIndex = correctIndexOneBased - 1;

            if (correctIndex < 0 || correctIndex > 3) {
                System.err.println("Zeile " + lineNumber + ": Ungueltiger correctIndex: " + correctIndexOneBased);
                return null;
            }

            return new Question(questionText, answers, correctIndex, topic);

        } catch (NumberFormatException e) {
            System.err.println("Zeile " + lineNumber + ": correctAnswer ist keine Zahl: " + columns[7]);
            return null;
        }
    }

    public List<Question> getQuestionsByTopic(String topic) {
        String normalizedTopic = topic.trim().toLowerCase();

        return allQuestions.stream()
                .filter(q -> q.getTopic().toLowerCase().equals(normalizedTopic))
                .collect(Collectors.toList());
    }

    public void addQuestion(Question question) {
        allQuestions.add(question);
        saveToCSV();
    }

    public void updateQuestion(Question original, Question updated) {
        int index = allQuestions.indexOf(original);
        if (index != -1) {
            allQuestions.set(index, updated);
            saveToCSV();
        }
    }

    public void removeQuestion(String topic, int indexInTopic) {
        List<Question> topicQuestions = getQuestionsByTopic(topic);

        if (indexInTopic < 0 || indexInTopic >= topicQuestions.size()) {
            return;
        }

        Question toRemove = topicQuestions.get(indexInTopic);
        allQuestions.remove(toRemove);
        saveToCSV();
    }

    private void saveToCSV() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(CSV_FILE))) {
            // Header schreiben (mit Semikolon wie die Daten)
            writer.println("id;topic;question;answerA;answerB;answerC;answerD;correctAnswer");

            int id = 1;
            for (Question q : allQuestions) {
                // Intern 0-basiert, in CSV 1-basiert speichern
                int correctIndexOneBased = q.getCorrectIndex() + 1;

                writer.printf("%d;%s;%s;%s;%s;%s;%s;%d%n",
                    id++,
                    q.getTopic(),
                    q.getQuestion(),
                    q.getAnswers()[0],
                    q.getAnswers()[1],
                    q.getAnswers()[2],
                    q.getAnswers()[3],
                    correctIndexOneBased
                );
            }
        } catch (IOException e) {
            System.err.println("Fehler beim Speichern der CSV-Datei: " + e.getMessage());
        }
    }
}
