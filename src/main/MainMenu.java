package main;

import controller.*;
import model.Player;
import repository.PlayerRepository;
import view.CreditsView;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * MainMenu-Klasse der Quiz-App
 * - Startet das Spiel
 * - Zeigt den Highscore-Button mit aktuellem Score
 * - Admin-Button für Admin-Dashboard
 * - Credits-Button
 */
public class MainMenu {
    // Repository für Spieler
    private static final PlayerRepository playerRepo = new PlayerRepository();

    // Farben
    private static final Color BACKGROUND_BLUE = new Color(70, 120, 200);
    private static final Color TEXT_WHITE = Color.WHITE;

    // Aktueller Score und Spieler
    private static int lastScore = 0;
    private static String currentPlayerName;

    // Buttons
    private static JButton highscoreButtonRef;
    private static JButton adminButtonRef;

    public static void main(String[] args) {
        showNameInputWindow();
    }

    // ----------------------------
    // Highscore Button
    // ----------------------------
    /** Aktualisiert den Highscore-Button mit aktuellem Score */
    public static void updateHighscoreButton() {
        if (highscoreButtonRef == null) return;

        int displayScore = lastScore;

        // Spieler aus Repository holen
        Player p = playerRepo.findByName(currentPlayerName);
        if (p != null && p.getHighScore() > displayScore) {
            displayScore = p.getHighScore();
        }

        // Button-Text setzen
        highscoreButtonRef.setText(
                "<html><center>" +
                        "<span style='color:#4678C8; font-size:28px;'>🏆</span> " +
                        "<span style='color:black; font-size:22px;'>Highscore</span><br>" +
                        "<span style='color:#4678C8; font-size:22px;'>" + displayScore + " Punkte</span>" +
                        "</center></html>");
    }

    /**
     * Setzt den letzten erreichten Score
     * - Aktualisiert automatisch den Highscore des Spielers, falls er höher ist
     */
    public static void setLastScore(int score) {
        Player p = playerRepo.findByName(currentPlayerName);
        if (p != null && score > p.getHighScore()) {
            p.setHighScore(score);
            playerRepo.update(p);
        }
        updateHighscoreButton();
    }

    /** Erstellt einen Button mit Farbanpassung */
    static JButton createColoredButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(BACKGROUND_BLUE);
        btn.setForeground(TEXT_WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 18));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        return btn;
    }

    // ----------------------------
    // Startfenster für Namenseingabe
    // ----------------------------
    public static void showNameInputWindow() {
        JFrame nameFrame = new JFrame("Quiz-App - Willkommen");
        nameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        nameFrame.setSize(450, 700);
        nameFrame.setLocationRelativeTo(null);

        // Hintergrundpanel
        JPanel bg = new JPanel();
        bg.setBackground(BACKGROUND_BLUE);
        bg.setLayout(new BoxLayout(bg, BoxLayout.Y_AXIS));
        nameFrame.add(bg);

        bg.add(Box.createVerticalStrut(120));

        // Titel
        JLabel title = new JLabel("<html><center>Willkommen<br>zur Quiz-App!</center></html>", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 40));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        bg.add(title);

        bg.add(Box.createVerticalStrut(60));

        // Namenseingabe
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

        // Start-Button
        JButton okButton = new JButton("Start");
        okButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        okButton.setMaximumSize(new Dimension(200, 50));
        okButton.setFont(new Font("SansSerif", Font.BOLD, 20));
        okButton.setBackground(new Color(60, 110, 185));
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
                currentPlayerName = name;

                // Spieler ggf. automatisch anlegen
                if (playerRepo.findByName(name) == null) {
                    playerRepo.add(new Player(name, 0));
                }

                nameFrame.dispose();
                showMainMenu(name);
            }
        });

        nameFrame.setVisible(true);
    }

    // ----------------------------
    // Hauptmenü
    // ----------------------------
    public static void showMainMenu(String name) {
        JFrame frame = new JFrame("Quiz-App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 600);
        frame.setLocationRelativeTo(null);

        JPanel rootPanel = new JPanel();
        rootPanel.setLayout(new BoxLayout(rootPanel, BoxLayout.Y_AXIS));
        rootPanel.setBackground(Color.WHITE);
        frame.add(rootPanel);

        // ----------------------------
        // Admin Button
        // ----------------------------
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(400, 600));
        rootPanel.setBounds(0, 0, 400, 600);
        layeredPane.add(rootPanel, JLayeredPane.DEFAULT_LAYER);

        adminButtonRef = new JButton("🛡️");
        adminButtonRef.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 22));
        adminButtonRef.setBounds(5, 5, 30, 30);
        adminButtonRef.setBorderPainted(false);
        adminButtonRef.setFocusPainted(false);
        adminButtonRef.setContentAreaFilled(false);
        adminButtonRef.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Admin Login
        adminButtonRef.addActionListener(e -> {
            JPanel panel = new JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.setBackground(Color.WHITE);
            panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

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
            passwordField.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BACKGROUND_BLUE, 1, true),
                    BorderFactory.createEmptyBorder(5, 8, 5, 8)
            ));
            panel.add(passwordField);

            int result = JOptionPane.showConfirmDialog(frame, panel, "Admin", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (result == JOptionPane.OK_OPTION) {
                String password = new String(passwordField.getPassword());
                if (password.equals("admin123")) {
                    new AdminDashboardController(frame, layeredPane);
                } else {
                    JOptionPane.showMessageDialog(frame, "Zugriff nicht erlaubt", "Fehler", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        layeredPane.add(adminButtonRef, JLayeredPane.PALETTE_LAYER);
        frame.setContentPane(layeredPane);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // ----------------------------
        // Willkommen Panel
        // ----------------------------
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

        // ----------------------------
        // Spiel Start Button
        // ----------------------------
        JPanel middlePanel = new JPanel();
        middlePanel.setBackground(Color.WHITE);
        JButton startButton = createColoredButton("▶️ Spiel starten");
        startButton.setBackground(new Color(220, 240, 255));
        startButton.setForeground(Color.BLACK);
        startButton.setFocusPainted(false);
        startButton.setFont(new Font("SansSerif", Font.BOLD, 18));
        startButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        startButton.setOpaque(true);
        startButton.setContentAreaFilled(true);
        middlePanel.add(startButton);

        startButton.addActionListener(e -> {
            rootPanel.removeAll();
            new ThemeController(name, rootPanel);
            rootPanel.revalidate();
            rootPanel.repaint();
        });

        middlePanel.add(Box.createVerticalStrut(50));
        rootPanel.add(middlePanel);

        // ----------------------------
        // Highscore Button
        // ----------------------------
        highscoreButtonRef = new JButton();
        updateHighscoreButton();
        highscoreButtonRef.setBackground(new Color(240, 240, 240));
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

        // Highscore Button Aktion
        highscoreButtonRef.addActionListener(e -> {
            List<Player> allPlayers = playerRepo.getAll();
            StringBuilder sb = new StringBuilder();

            // Alle Highscores sortiert anzeigen
            allPlayers.stream()
                    .sorted((p1, p2) -> Integer.compare(p2.getHighScore(), p1.getHighScore()))
                    .forEach(p -> sb.append(p.getName())
                            .append(" - ")
                            .append(p.getHighScore())
                            .append("\n"));

            // Aktueller Spieler
            Player current = playerRepo.findByName(currentPlayerName);
            if (current != null) {
                sb.append("\nDein aktueller Score: ").append(current.getHighScore());
            } else {
                sb.append("\nDein aktueller Score: Noch nicht gesetzt!");
            }

            JOptionPane.showMessageDialog(frame, sb.toString(), "Highscores", JOptionPane.INFORMATION_MESSAGE);
        });

        // ----------------------------
        // Credits Panel
        // ----------------------------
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

    // ----------------------------
    // Admin Button Sichtbarkeit
    // ----------------------------
    public static void hideAdminButton() {
        if (adminButtonRef != null) adminButtonRef.setVisible(false);
    }

    public static void showAdminButton() {
        if (adminButtonRef != null) adminButtonRef.setVisible(true);
    }
}






