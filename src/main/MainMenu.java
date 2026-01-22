package main;

import controller.*;
import model.Highscore;
import model.Question;
import repository.HighscoreRepository;
import repository.QuestionRepository;
import view.AdminDashboardView;
import view.AdminView;
import view.CreditsView;
import view.ProfileView;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainMenu {
    private static HighscoreRepository highscoreRepository = new HighscoreRepository();
    private static QuestionRepository questionRepo = new QuestionRepository();
    private static HighscoreController highscoreController = new HighscoreController(highscoreRepository);

    // Farben
    private static final Color BACKGROUND_BLUE = new Color(70, 120, 200);
    private static final Color TEXT_WHITE = Color.WHITE;

    private static int lastScore = 0;
    private static JButton highscoreButtonRef;

    public static void main(String[] args) {
        showNameInputWindow();
    }

    // --- Highscore Button Update ---
    static void updateHighscoreButton() {
        if (highscoreButtonRef == null) return;

        highscoreButtonRef.setText("<html><center>" +
                "<span style='color:#4678C8; font-size:28px;'>🏆</span> " +
                "<span style='color:black; font-size:22px;'>Highscore</span><br>" +
                "<span style='color:#4678C8; font-size:22px;'>" + lastScore + " Punkte</span>" +
                "</center></html>");
    }

    static JButton createColoredButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(BACKGROUND_BLUE);
        btn.setForeground(TEXT_WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 18));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        return btn;
    }

    // --- Startfenster für Namenseingabe ---
    public static void showNameInputWindow() {
        JFrame nameFrame = new JFrame("Quiz-App - Willkommen");
        nameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        nameFrame.setSize(450, 700);
        nameFrame.setLocationRelativeTo(null);

        Color BUTTON_BLUE = new Color(60, 110, 185);

        JPanel bg = new JPanel();
        bg.setBackground(BACKGROUND_BLUE);
        bg.setLayout(new BoxLayout(bg, BoxLayout.Y_AXIS));
        nameFrame.add(bg);
        bg.add(Box.createVerticalStrut(120));

        JLabel title = new JLabel("<html><center>Willkommen<br>zur Quiz-App!</center></html>", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 40));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        bg.add(title);
        bg.add(Box.createVerticalStrut(60));

        JTextField nameField = new JTextField();
        nameField.setFont(new Font("SansSerif", Font.PLAIN, 18));
        nameField.setMaximumSize(new Dimension(250, 35));
        nameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 1, true),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        nameField.setAlignmentX(Component.CENTER_ALIGNMENT);
        bg.add(nameField);
        bg.add(Box.createVerticalStrut(50));

        JButton okButton = new JButton("Start");
        okButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        okButton.setMaximumSize(new Dimension(200, 50));
        okButton.setFont(new Font("SansSerif", Font.BOLD, 20));
        okButton.setBackground(BUTTON_BLUE);
        okButton.setForeground(Color.WHITE);
        okButton.setFocusPainted(false);
        okButton.setBorder(BorderFactory.createEmptyBorder(15, 35, 15, 35));
        bg.add(okButton);
        bg.add(Box.createVerticalGlue());

        okButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(nameFrame, "Bitte gib deinen Namen ein!");
            } else {
                nameFrame.dispose();
                showMainMenu(name);
            }
        });

        nameFrame.setVisible(true);
    }

    // --- MainMenu ---
    public static void showMainMenu(String name) {
        JFrame frame = new JFrame("Quiz-App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 600);
        frame.setLocationRelativeTo(null);

        JPanel rootPanel = new JPanel();
        rootPanel.setLayout(new BoxLayout(rootPanel, BoxLayout.Y_AXIS));
        rootPanel.setBackground(Color.WHITE);
        frame.add(rootPanel);

        // Admin Button
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(400, 600));
        rootPanel.setBounds(0, 0, 400, 600);
        layeredPane.add(rootPanel, JLayeredPane.DEFAULT_LAYER);
        JButton adminButton = new JButton("🛡️");
        adminButton.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 22));
        adminButton.setBounds(5, 5, 30, 30);
        adminButton.setBorderPainted(false);
        adminButton.setFocusPainted(false);
        adminButton.setContentAreaFilled(false);
        adminButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        adminButton.addActionListener(e -> {
            JPanel panel = new JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.setBackground(Color.WHITE);
            panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

            JLabel title = new JLabel("Admin-Zugang");
            title.setFont(new Font("SansSerif", Font.BOLD, 20));
            title.setForeground(BACKGROUND_BLUE);
            title.setAlignmentX(Component.CENTER_ALIGNMENT);

            panel.add(title);
            panel.add(Box.createVerticalStrut(15));

            JLabel info = new JLabel("Bitte Passwort eingeben");
            info.setFont(new Font("SansSerif", Font.PLAIN, 14));
            info.setForeground(Color.DARK_GRAY);
            info.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(info);
            panel.add(Box.createVerticalStrut(10));

            JPasswordField passwordField = new JPasswordField();
            passwordField.setMaximumSize(new Dimension(200, 35));
            passwordField.setFont(new Font("SansSerif", Font.PLAIN, 16));
            passwordField.setBorder(BorderFactory.createCompoundBorder
                    (BorderFactory.createLineBorder(BACKGROUND_BLUE, 1, true),
                            BorderFactory.createEmptyBorder(5, 8, 5, 8)
                    ));
            panel.add(passwordField);
            int result = JOptionPane.showConfirmDialog(
                    frame,
                    panel,
                    "Admin",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );
            if (result == JOptionPane.OK_OPTION) {
                String password = new String(passwordField.getPassword());

                if (password.equals("admin123")) {
                    new AdminDashboardController(frame, layeredPane);
                } else {
                    JOptionPane.showMessageDialog(
                        frame,
                        "Zugriff nicht erlaubt",
                        "Fehler",
                        JOptionPane.WARNING_MESSAGE
                );
                }
            }
        });
        layeredPane.add(adminButton, JLayeredPane.PALETTE_LAYER);
        frame.setContentPane(layeredPane);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);


        // Willkommens-Panel
        JPanel welcomePanel = new JPanel();
        welcomePanel.setLayout(new BoxLayout(welcomePanel, BoxLayout.Y_AXIS));
        welcomePanel.setBackground(Color.WHITE);
        welcomePanel.add(Box.createVerticalStrut(20));

        JLabel icon = new JLabel("\uD83D\uDC64", SwingConstants.CENTER);
        icon.setFont(new Font("SansSerif", Font.PLAIN, 48));
        icon.setForeground(BACKGROUND_BLUE);
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel helloLabel = new JLabel("Hallo, " + name + "!", SwingConstants.CENTER);
        helloLabel.setFont(new Font("SansSerif", Font.BOLD, 35));
        helloLabel.setForeground(BACKGROUND_BLUE);
        helloLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel questionLabel = new JLabel("Hast du Lust zu spielen?", SwingConstants.CENTER);
        questionLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        questionLabel.setForeground(Color.GRAY);
        questionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        welcomePanel.add(Box.createVerticalStrut(20));
        welcomePanel.add(icon);
        welcomePanel.add(Box.createVerticalStrut(5));
        welcomePanel.add(helloLabel);
        welcomePanel.add(Box.createVerticalStrut(10));
        welcomePanel.add(questionLabel);

        rootPanel.add(welcomePanel);
        rootPanel.add(Box.createVerticalStrut(30));

        // Start Button
        JPanel middlePanel = new JPanel();
        middlePanel.setBackground(Color.WHITE);
        JButton startButton = createColoredButton("▶️ Spiel starten");
        Color BABY_BLUE = new Color(220, 240, 255);
        startButton.setBackground(BABY_BLUE);
        startButton.setForeground(Color.BLACK);
        startButton.setFocusPainted(false);
        startButton.setFont(new Font("SansSerif", Font.BOLD, 18));
        startButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        startButton.setOpaque(true);
        startButton.setContentAreaFilled(true);
        middlePanel.add(startButton);

        startButton.addActionListener(e -> showThemaAuswahlWindow(name));

        middlePanel.add(Box.createVerticalStrut(50));
        rootPanel.add(middlePanel);

        // Highscore
        Color LIGHT_GRAY = new Color(240, 240, 240);
        highscoreButtonRef = new JButton();
        updateHighscoreButton();
        highscoreButtonRef.setBackground(LIGHT_GRAY);
        highscoreButtonRef.setForeground(Color.BLACK);
        highscoreButtonRef.setFont(new Font("SansSerif", Font.BOLD, 18));
        highscoreButtonRef.setFocusPainted(false);
        highscoreButtonRef.setOpaque(true);
        highscoreButtonRef.setContentAreaFilled(true);
        highscoreButtonRef.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        highscoreButtonRef.setAlignmentX(Component.CENTER_ALIGNMENT);
        highscoreButtonRef.setMaximumSize(new Dimension(280, 80));
        middlePanel.add(highscoreButtonRef);

        rootPanel.add(Box.createVerticalStrut(50));

        highscoreButtonRef.addActionListener(e -> {
            highscoreController.showHighscores(null, lastScore);
        });

        // --- Credits Panel ---
        CreditsView creditsView = new CreditsView();
        CreditsController creditsController = new CreditsController(creditsView, frame);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.add(Box.createVerticalGlue());

        bottomPanel.add(creditsView.getCreditsButton());
        bottomPanel.add(Box.createVerticalStrut(50));
        rootPanel.add(bottomPanel);


        frame.setVisible(true);
    }




    // --- Themenauswahl Fenster ---
    public static void showThemaAuswahlWindow(String playerName){
        JFrame themaFrame = new JFrame("Thema auswählen");
        themaFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        themaFrame.setSize(400,600);
        themaFrame.setLocationRelativeTo(null);
        themaFrame.getContentPane().setBackground(Color.WHITE);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.add(Box.createVerticalStrut(50));

        JLabel titleLabel = new JLabel("Wähle ein Thema", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD,28));
        titleLabel.setForeground(BACKGROUND_BLUE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(titleLabel);

        mainPanel.add(Box.createVerticalStrut(20));

        JLabel subtitleLabel = new JLabel("<html><center>Welches Themengebiet<br>möchtest du spielen?</center></html>", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("SansSerif", Font.BOLD,18));
        subtitleLabel.setForeground(Color.BLACK);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(subtitleLabel);

        mainPanel.add(Box.createVerticalStrut(40));

        String[] themen = {"\uD83D\uDCD6 Geschichte", "\uD83D\uDD2C Naturwissenschaften", "⚽ Sport", "\uD83C\uDFAC Film & TV"};
        Color BUTTON_COLOR = new Color(240,240,240);

        for(String thema : themen){
            JButton button = new JButton(thema);
            button.setBackground(BUTTON_COLOR);
            button.setForeground(BACKGROUND_BLUE);
            button.setFont(new Font("SansSerif", Font.BOLD,18));
            button.setFocusPainted(false);
            button.setMaximumSize(new Dimension(300,50));
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            button.setBorder(BorderFactory.createEmptyBorder(10,20,10,20));

            button.addActionListener(e -> {
                themaFrame.dispose();

                new GameController(
                        thema,
                        playerName,
                        score -> {
                            lastScore = score;
                            updateHighscoreButton();
                        }
                );
            });

            mainPanel.add(button);
            mainPanel.add(Box.createVerticalStrut(25));
        }

        themaFrame.add(mainPanel);
        themaFrame.setVisible(true);
    }
}





