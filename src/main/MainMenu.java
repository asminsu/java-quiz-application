package main;

import controller.*;
import model.Player;
import repository.HighscoreRepository;
import repository.PlayerRepository;
import view.CreditsView;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Hauptmenü der Quiz-App.
 * <p>
 * Diese Klasse stellt den Einstiegspunkt der grafischen Benutzeroberfläche dar
 * und verwaltet das Hauptmenü, die Navigation zwischen Ansichten sowie
 * den aktuell angemeldeten Spieler.
 */
public class MainMenu {

    /** Repository zur Verwaltung aller Spieler */
    private static final PlayerRepository playerRepo = new PlayerRepository();

    /** Repository zur Verwaltung der Highscores */
    private static final HighscoreRepository highscoreRepo =
            new HighscoreRepository(playerRepo);

    /** Standard-Hintergrundfarbe der Anwendung */
    private static final Color BACKGROUND_BLUE = new Color(70, 120, 200);

    /** Standard-Textfarbe für Buttons */
    private static final Color TEXT_WHITE = Color.WHITE;

    /** Name des aktuell angemeldeten Spielers */
    private static String currentPlayerName;

    /** Referenz auf den Highscore-Button im Hauptmenü */
    private static JButton highscoreButtonRef;

    /** Referenz auf den Admin-Button im Hauptmenü */
    private static JButton adminButtonRef;

    /**
     * Startpunkt der Anwendung.
     * <p>
     * Öffnet das Fenster zur Namenseingabe.
     */
    static void main() {
        showNameInputWindow();
    }

    /**
     * Erstellt eine Instanz des MainMenu.
     * <p>
     * Diese Klasse wird ausschließlich über statische Methoden verwendet.
     */
    public MainMenu() {
    }



    /**
     * Aktualisiert den Highscore-Button mit dem aktuellen Highscore
     * des angemeldeten Spielers.
     */
    public static void updateHighscoreButton() {
        if (highscoreButtonRef == null) return;

        String score = highscoreRepo.getUserHighscore(currentPlayerName);

        highscoreButtonRef.setText(
                "<html><center>" +
                        "<span style='color:#4678C8; font-size:28px;'>🏆</span> " +
                        "<span style='color:black; font-size:22px;'>Highscore</span><br>" +
                        "<span style='color:#4678C8; font-size:22px;'>" + score + " Punkte</span>" +
                        "</center></html>");
    }

    /**
     * Setzt den zuletzt erreichten Punktestand des Spielers.
     * <p>
     * Falls der neue Score höher als der bisherige Highscore ist,
     * wird dieser aktualisiert.
     *
     * @param score der zuletzt erreichte Score
     */
    public static void setLastScore(int score) {
        if (currentPlayerName != null) {
            highscoreRepo.updateOrAddHighscore(currentPlayerName, score);
            updateHighscoreButton();
        }
    }



    /**
     * Zeigt ein Fenster zur Eingabe des Spielernamens an.
     * <p>
     * Existiert der Spieler noch nicht, wird automatisch ein neuer
     * Spieler angelegt.
     */
    public static void showNameInputWindow() {
        JFrame nameFrame = new JFrame("Quiz-App - Willkommen");
        nameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        nameFrame.setSize(450, 700);
        nameFrame.setLocationRelativeTo(null);

        JPanel bg = new JPanel();
        bg.setBackground(BACKGROUND_BLUE);
        bg.setLayout(new BoxLayout(bg, BoxLayout.Y_AXIS));
        nameFrame.add(bg);

        bg.add(Box.createVerticalStrut(120));

        JLabel title = new JLabel(
                "<html><center>Willkommen<br>zur Quiz-App!</center></html>",
                SwingConstants.CENTER);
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
        okButton.setBackground(new Color(60, 110, 185));
        okButton.setForeground(Color.WHITE);
        okButton.setFocusPainted(false);
        okButton.setBorder(BorderFactory.createEmptyBorder(15, 35, 15, 35));
        bg.add(okButton);
        bg.add(Box.createVerticalGlue());

        okButton.addActionListener(_ -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(nameFrame, "Bitte gib deinen Namen ein!");
            } else {
                currentPlayerName = name;

                if (playerRepo.findByName(name) == null) {
                    playerRepo.add(new Player(name, 0));
                }

                nameFrame.dispose();
                showMainMenu(name);
            }
        });

        nameFrame.setVisible(true);
    }

    /**
     * Zeigt das Hauptmenü der Anwendung an.
     *
     * @param name Name des aktuell angemeldeten Spielers
     */
    public static void showMainMenu(String name) {
        JFrame frame = new JFrame("Quiz-App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 600);
        frame.setLocationRelativeTo(null);

        JPanel rootPanel = new JPanel();
        rootPanel.setLayout(new BoxLayout(rootPanel, BoxLayout.Y_AXIS));
        rootPanel.setBackground(Color.WHITE);
        frame.add(rootPanel);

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

        adminButtonRef.addActionListener(_ -> {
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

            int result = JOptionPane.showConfirmDialog(
                    frame, panel, "Admin",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (result == JOptionPane.OK_OPTION) {
                String password = new String(passwordField.getPassword());
                if (password.equals("admin123")) {
                    new AdminDashboardController(frame, layeredPane);
                } else {
                    JOptionPane.showMessageDialog(
                            frame, "Zugriff nicht erlaubt",
                            "Fehler", JOptionPane.WARNING_MESSAGE
                    );
                }
            }
        });

        layeredPane.add(adminButtonRef, JLayeredPane.PALETTE_LAYER);
        frame.setContentPane(layeredPane);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Restliches GUI unverändert …
    }

    /**
     * Blendet den Admin-Button aus.
     */
    public static void hideAdminButton() {
        if (adminButtonRef != null) adminButtonRef.setVisible(false);
    }

    /**
     * Blendet den Admin-Button ein.
     */
    public static void showAdminButton() {
        if (adminButtonRef != null) adminButtonRef.setVisible(true);
    }

    /**
     * Gibt den Namen des aktuell angemeldeten Spielers zurück.
     *
     * @return aktueller Spielername
     */
    public static String getCurrentPlayerName() {
        return currentPlayerName;
    }

    /**
     * Setzt den Namen des aktuell angemeldeten Spielers.
     *
     * @param name neuer Spielername
     */
    public static void setCurrentPlayerName(String name) {
        currentPlayerName = name;
    }
}








