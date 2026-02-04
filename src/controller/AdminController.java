package controller;

import model.Question;
import repository.QuestionRepository;
import view.AdminView;

import javax.swing.*;
import java.util.List;

public class AdminController {
    private final AdminView view;
    private final QuestionRepository repo;

    public AdminController(AdminView view, QuestionRepository repo) {
        this.view = view;
        this.repo = repo;

        // 🔹 Listener sauber auslagern
        view.getThemaDropdown().addActionListener(_ -> loadQuestions());
        view.getAddButton().addActionListener(_ -> handleAdd());
        view.getEditButton().addActionListener(_ -> handleEdit());
        view.getDeleteButton().addActionListener(_ -> handleDelete());

        loadQuestions(); // Initiales Laden der Fragen
    }

    // 🔹 1️⃣ Fragen laden
    private void loadQuestions() {
        DefaultListModel<String> listModel = view.getListModel();
        listModel.clear();

        String topic = (String) view.getThemaDropdown().getSelectedItem();
        if (topic == null) return;

        List<Question> questions = repo.getQuestionsByTopic(topic);

        // Anzeige formatieren: Nummer + Frage + Schwierigkeit
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            listModel.addElement((i + 1) + ". " + q.getQuestion() + " [" + q.getDifficulty() + "]");
        }
    }

    // 🔹 2️⃣ Add neue Frage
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
            // 🔹 Validation: leere Felder verhindern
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

    // 🔹 3️⃣ Edit ausgewählte Frage
    private void handleEdit() {
        int idx = view.getQuestionList().getSelectedIndex();
        if (idx == -1) { // Validation: Frage muss ausgewählt sein
            JOptionPane.showMessageDialog(view.getFrame(), "Bitte erst eine Frage auswählen!");
            return;
        }

        String topic = (String) view.getThemaDropdown().getSelectedItem();
        assert topic != null;
        Question original = repo.getQuestionsByTopic(topic).get(idx);

        // Dialog für Edit (fast identisch wie Add)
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
            // 🔹 Validation: leere Felder verhindern
            if (questionField.getText().isBlank() || a1.getText().isBlank() || a2.getText().isBlank()
                    || a3.getText().isBlank() || a4.getText().isBlank()) {
                JOptionPane.showMessageDialog(view.getFrame(), "Alle Felder müssen ausgefüllt sein!");
                return;
            }

            // 🔹 Original direkt editieren
            original.setQuestion(questionField.getText());
            original.setAnswers(new String[]{a1.getText(), a2.getText(), a3.getText(), a4.getText()});
            original.setCorrectIndex(correctBox.getSelectedIndex());
            original.setDifficulty((Question.Difficulty) difficultyBox.getSelectedItem());

            repo.updateQuestion(original, original); // Update in Repo
            loadQuestions();
        }
    }

    // 🔹 4️⃣ Delete ausgewählte Frage
    private void handleDelete() {
        int idx = view.getQuestionList().getSelectedIndex();
        if (idx == -1) { // Validation: Frage muss ausgewählt sein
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
