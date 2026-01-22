package view;

import model.Highscore;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class HighscoreView extends JPanel {

    private DefaultListModel<String> listModel;
    private JList<String> highscoreList;

    public HighscoreView(List<Highscore> highscores) {
        setLayout(new BorderLayout());
        listModel = new DefaultListModel<>();
        highscoreList = new JList<>(listModel);
        add(new JScrollPane(highscoreList), BorderLayout.CENTER);

        for (Highscore h : highscores) {
            listModel.addElement(h.getName() + " - " + h.getScore());
        }
    }

    public void addCurrentScore(int score) {
        listModel.addElement("Dein aktueller Score: " + score);
    }

    public DefaultListModel<String> getListModel() {
        return listModel;
    }
}


