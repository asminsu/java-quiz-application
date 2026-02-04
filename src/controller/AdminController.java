package controller;

import model.Question;
import repository.QuestionRepository;
import view.AdminView;

import javax.swing.*;
import java.util.List;

/**
 * Controller-Klasse für die Admin-Ansicht.
 * Verwaltet das Laden, Hinzufügen, Bearbeiten und Löschen von Fragen.
 * <p>
 * Arbeitet eng mit {@link AdminView} und {@link QuestionRepository} zusammen.
 * </p>
 */
public class AdminController {

    /** Referenz auf die AdminView */
    private final AdminView view;

    /** Referenz auf das QuestionRepository für CRUD-Operationen */
    private final QuestionRepository repo;

    /**
     * Konstruktor. Initialisiert den Controller und registriert die Listener.
     *
     * @param view AdminView, die gesteuert werden soll
     * @param repo QuestionRepository, das die Fragen verwaltet
     */
    public AdminController(AdminView view, QuestionRepository repo) {
        this.view = view;
        this.repo = repo;

        // Listener für Dropdown und Buttons registrieren
        view.getThemaDropdown().addActionListener(_ -> loadQuestions());
        view.getAddButton().addActionListener(_ -> handleAdd());
        view.getEditButton().addActionListener(_ -> handleEdit());
        view.getDeleteButton().addActionListener(_ -> handleDelete());

        loadQuestions(); // Initiales Laden der Fragen
    }

    /**
     * Lädt alle Fragen für das aktuell ausgewählte Thema und zeigt sie in der Liste an.
     */
    private void loadQuestions() {
        DefaultListModel<String> listModel = view.getListModel();
        listModel.clear();

        String topic = (String) view.getThemaDropdown().getSelectedItem();
        if (topic == null) return;

        List<Question> questions = repo.getQuestionsByTopic(topic);

        // Formatierte Anzeige: Nummer + Frage + Schwierigkeit
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            listModel.addElement((i + 1) + ". " + q.getQuestion() + " [" + q.getDifficulty() + "]");
        }
    }

    /**
     * Öffnet einen Dialog, um eine neue Frage hinzuzufügen.
     * Führt einfache Validierung durch (alle Felder müssen ausgefüllt sein).
     * Fügt die neue Frage anschließend dem Repository hinzu.
     */
    private void handleAdd() {
        JTextField questionField = new JTextField();
        JTextField a1 = new JTextField();
        JTextField a2 = new JTextField();
        JTextField a3 = new JTextField();
        JTextField a4 = new JTextField();

        JComboBox<String> correctBox = new JComboBox<>(new String[]{"0", "1", "2", "3"});
        JComboBox<Question.Difficulty> difficultyBox = new JComboBox<>(Question.Difficulty.values());

        JPanel panel = new JPanel(new java.awt.GridLayout(0, 1));
        panel.add(new JLabel("Frage:"));
        panel.add(questionField);
        panel.add(new JLabel("Antwort A:"));
        panel.add(a1);
        panel.add(new JLabel("Antwort B:"));
        panel.add(a2);
        panel.add(new JLabel("Antwort C:"));
        panel.add(a3);
        panel.add(new JLabel("Antwort D:"));
        panel.add(a4);
        panel.add(new JLabel("Index richtige Antwort (0–3):"));
        panel.add(correctBox);
        panel.add(new JLabel("Schwierigkeitsgrad:"));
        panel.add(difficultyBox);

        int result = JOptionPane.showConfirmDialog(
                view.getFrame(),
                panel,
                "Neue Frage hinzufügen",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            // Validierung: alle Felder müssen ausgefüllt sein
            if (questionField.getText().isBlank() || a1.getText().isBlank() || a2.getText().isBlank()
                    || a3.getText().isBlank() || a4.getText().isBlank()) {
                JOptionPane.showMessageDialog(view.getFrame(), "Alle Felder müssen ausgefüllt sein!");
                return;
            }

            Question q = new Question(
                    questionField.getText(),
                    new String[]{a1.getText(), a2.getText(), a3.getText(), a4.getText()},
                    correctBox.getSelectedIndex(),
                    (String) view.getThemaDropdown().getSelectedItem(),
                    (Question.Difficulty) difficultyBox.getSelectedItem()
            );

            repo.addQuestion(q);
            loadQuestions();
        }
    }

    /**
     * Öffnet einen Dialog zum Bearbeiten der aktuell ausgewählten Frage.
     * Aktualisiert die Frage direkt im Repository nach Validierung.
     */
    private void handleEdit() {
        int idx = view.getQuestionList().getSelectedIndex();
        if (idx == -1) {
            JOptionPane.showMessageDialog(view.getFrame(), "Bitte erst eine Frage auswählen!");
            return;
        }

        String topic = (String) view.getThemaDropdown().getSelectedItem();
        assert topic != null;
        Question original = repo.getQuestionsByTopic(topic).get(idx);

        JTextField questionField = new JTextField(original.getQuestion());
        JTextField a1 = new JTextField(original.getAnswers()[0]);
        JTextField a2 = new JTextField(original.getAnswers()[1]);
        JTextField a3 = new JTextField(original.getAnswers()[2]);
        JTextField a4 = new JTextField(original.getAnswers()[3]);

        JComboBox<String> correctBox = new JComboBox<>(new String[]{"0", "1", "2", "3"});
        correctBox.setSelectedIndex(original.getCorrectIndex());

        JComboBox<Question.Difficulty> difficultyBox = new JComboBox<>(Question.Difficulty.values());
        difficultyBox.setSelectedItem(original.getDifficulty());

        JPanel panel = new JPanel(new java.awt.GridLayout(0, 1));
        panel.add(new JLabel("Frage:"));
        panel.add(questionField);
        panel.add(new JLabel("Antwort A:"));
        panel.add(a1);
        panel.add(new JLabel("Antwort B:"));
        panel.add(a2);
        panel.add(new JLabel("Antwort C:"));
        panel.add(a3);
        panel.add(new JLabel("Antwort D:"));
        panel.add(a4);
        panel.add(new JLabel("Index richtige Antwort (0–3):"));
        panel.add(correctBox);
        panel.add(new JLabel("Schwierigkeitsgrad:"));
        panel.add(difficultyBox);

        int result = JOptionPane.showConfirmDialog(
                view.getFrame(),
                panel,
                "Frage bearbeiten",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            if (questionField.getText().isBlank() || a1.getText().isBlank() || a2.getText().isBlank()
                    || a3.getText().isBlank() || a4.getText().isBlank()) {
                JOptionPane.showMessageDialog(view.getFrame(), "Alle Felder müssen ausgefüllt sein!");
                return;
            }

            original.setQuestion(questionField.getText());
            original.setAnswers(new String[]{a1.getText(), a2.getText(), a3.getText(), a4.getText()});
            original.setCorrectIndex(correctBox.getSelectedIndex());
            original.setDifficulty((Question.Difficulty) difficultyBox.getSelectedItem());

            repo.updateQuestion(original, original);
            loadQuestions();
        }
    }

    /**
     * Löscht die aktuell ausgewählte Frage nach Bestätigung durch den Benutzer.
     */
    private void handleDelete() {
        int idx = view.getQuestionList().getSelectedIndex();
        if (idx == -1) {
            JOptionPane.showMessageDialog(view.getFrame(), "Bitte erst eine Frage auswählen!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                view.getFrame(),
                "Willst du diese Frage wirklich löschen?",
                "Löschen bestätigen",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            String topic = (String) view.getThemaDropdown().getSelectedItem();
            repo.removeQuestion(topic, idx);
            loadQuestions();
        }
    }
}

