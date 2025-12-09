import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainMenu2 {
    private static final Color BACKGROUND_BLUE = new Color(70, 120, 200);
    private static final Color ACCENT_GOLD = new Color(230, 200, 80);
    private static final Color TEXT_WHITE = Color.WHITE;

    static JButton createColoredButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(BACKGROUND_BLUE);
        btn.setForeground(TEXT_WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 18));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        return btn;
    }


    // --- 1. Startfenster für Namenseingabe ---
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

        // Textfeld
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

        // OK-Button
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

        // ActionListener für Button
        okButton.addActionListener( e -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(nameFrame, "Bitte gib deinen Namen ein!");
            } else  {
                nameFrame.dispose();
                showMainMenu2(name);
            }
        });

        nameFrame.setVisible(true);
    }

    // --- 2. MainMenu-Fenster ---
    public static void showMainMenu2(String name) {
        JFrame frame = new JFrame("Quiz-App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 600);
        frame.setLocationRelativeTo(null);

        // Root-Panel
        JPanel rootPanel = new JPanel(new GridLayout(3, 1, 0, 0));
        rootPanel.setBackground(Color.WHITE);

        // Willkommens-Panel
        JPanel welcomePanel = new JPanel();
        welcomePanel.setLayout(new BoxLayout(welcomePanel, BoxLayout.Y_AXIS));
        welcomePanel.setBackground(Color.WHITE);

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

        // Start-Button
        JPanel middlePanel = new JPanel();
        middlePanel.setBackground(Color.WHITE);
        JButton startButton = createColoredButton("▶\uFE0F Spiel starten");
        Color BABY_BLUE = new Color(220, 240, 255);
        startButton.setBackground(BABY_BLUE);
        startButton.setForeground(Color.BLACK);
        startButton.setFocusPainted(false);
        startButton.setFont(new Font("SansSerif", Font.BOLD, 18));
        startButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        startButton.setOpaque(true);
        startButton.setContentAreaFilled(true);
        middlePanel.add(startButton);

        // Highscore + Credits
        JButton highscoreButton = new JButton("<html><center>\uD83C\uDFC6 Highscore<br><span style='color: #4678C8;'>850 Punkte</span></center></html>");

        Color LIGHT_GRAY = new Color(240, 240, 240);
        highscoreButton.setBackground(LIGHT_GRAY);
        highscoreButton.setForeground(Color.BLACK);
        highscoreButton.setFont(new Font("SansSerif", Font.BOLD, 18));
        highscoreButton.setFocusPainted(false);
        highscoreButton.setOpaque(true);
        highscoreButton.setContentAreaFilled(true);
        highscoreButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        highscoreButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Bottom-Panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.add(Box.createVerticalGlue());
        bottomPanel.add(highscoreButton); // <-- jetzt korrekt, Button existiert bereits
        bottomPanel.add(Box.createVerticalStrut(20));
        bottomPanel.add(createColoredButton("Credits"));



        bottomPanel.add(createColoredButton("Credits"));

        // Panels zum RootPanel hinzufügen
        rootPanel.add(welcomePanel);
        rootPanel.add(middlePanel);
        rootPanel.add(bottomPanel);
        frame.add(rootPanel);
        frame.setVisible(true);
    }

    // --- 3. main ---
    public static void main(String[] args) {
        showNameInputWindow(); // Startfenster anzeigen
    }
}


