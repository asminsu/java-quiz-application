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

        view.getThemaDropdown().addActionListener(e -> loadQuestions());

        view.getAddButton().addActionListener(e -> showAddQuestionDialog());
        view.getEditButton().addActionListener(e -> showEditQuestionDialog());
        view.getDeleteButton().addActionListener(e -> deleteSelectedQuestion());

        loadQuestions();
    }


    //Fragen laden
    private void loadQuestions() {
        DefaultListModel<String> listModel = view.getListModel();
        listModel.clear();

        String topic = (String) view.getThemaDropdown().getSelectedItem();
        List<Question> questions = repo.getQuestionsByTopic(topic);

        for (int i = 0; i < questions.size(); i++) {
            Question question = questions.get(i);
            listModel.addElement((i + 1) + ". " + question.getQuestion() + " [" + question.getDifficulty() + "]");
        }
    }

    //Neue Frage
    private void showAddQuestionDialog() {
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
            Question q = new Question(
                    questionField.getText(),
                    new String[]{
                            a1.getText(),
                            a2.getText(),
                            a3.getText(),
                            a4.getText()
                    },
                    correctBox.getSelectedIndex(),
                    (String) view.getThemaDropdown().getSelectedItem(),
                    (Question.Difficulty) difficultyBox.getSelectedItem()
            );
            repo.addQuestion(q);
            loadQuestions();
        }
    }

    //Frage bearbeiten
    private void showEditQuestionDialog() {
        int idx = view.getQuestionList().getSelectedIndex();
        if (idx == -1) {
            JOptionPane.showMessageDialog(view.getFrame(),
                    "Bitte erst eine Frage auswählen!");
            return;
        }
        String topic = (String) view.getThemaDropdown().getSelectedItem();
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
            original.setQuestion(questionField.getText());
            if (result == JOptionPane.OK_OPTION) {
                // Direkt die Originalfrage editieren
                original.setQuestion(questionField.getText());
                original.setAnswers(new String[]{a1.getText(), a2.getText(), a3.getText(), a4.getText()});
                original.setCorrectIndex(correctBox.getSelectedIndex());
                original.setDifficulty((Question.Difficulty) difficultyBox.getSelectedItem());

                repo.updateQuestion(original, original);
                loadQuestions();
            }
        }
    }

    //Frage löschen
    private void deleteSelectedQuestion() {
        int idx = view.getQuestionList().getSelectedIndex();
        if (idx == -1) {
            JOptionPane.showMessageDialog(view.getFrame(),
                    "Bitte erst eine Frage auswählen!");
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