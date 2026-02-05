package Test.repository;

import model.Question;
import org.junit.jupiter.api.*;
import repository.QuestionRepository;

import java.io.*;
import java.nio.file.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Whitebox-Tests für die Methode loadFromCSV() der Klasse QuestionRepository.
 *
 * Abdeckungskriterium: Zweigüberdeckung (Branch Coverage)
 * Alle 6 Verzweigungen (V1-V6) werden jeweils in beiden Zweigen (yes/no) getestet.
 *
 * Getestete Verzweigungen:
 *   V1 (Z.68): catch FileNotFoundException
 *   V2 (Z.42): while-Schleife (line == null?)
 *   V3 (Z.44): if (parts.length < 8)
 *   V4 (Z.63): catch NumberFormatException
 *   V5 (Z.56): if (parts.length > 8 && !parts[8].isEmpty())
 *   V6 (Z.59): catch IllegalArgumentException
 */
@DisplayName("Whitebox-Tests: QuestionRepository.loadFromCSV()")
class QuestionRepositoryWhiteboxTest {

    /** Pfad zur Original-CSV-Datei */
    private static final String CSV_FILE = "src/data/questions.csv";

    /** Sicherungskopie der originalen CSV-Datei */
    private static Path backupPath;

    /**
     * Erstellt vor allen Tests eine Sicherungskopie der originalen CSV-Datei,
     * damit diese nach den Tests wiederhergestellt werden kann.
     */
    @BeforeAll
    static void setUp() throws IOException {
        backupPath = Paths.get(CSV_FILE + ".backup");
        Files.copy(Paths.get(CSV_FILE), backupPath, StandardCopyOption.REPLACE_EXISTING);
    }

    /**
     * Stellt nach jedem einzelnen Test die originale CSV-Datei wieder her,
     * sodass jeder Test mit dem gleichen Ausgangszustand startet.
     */
    @AfterEach
    void restoreCSV() throws IOException {
        Files.copy(backupPath, Paths.get(CSV_FILE), StandardCopyOption.REPLACE_EXISTING);
    }

    /**
     * Löscht nach allen Tests die Sicherungskopie.
     */
    @AfterAll
    static void tearDown() throws IOException {
        Files.deleteIfExists(backupPath);
    }

    // Hilfsmethode
    /**
     * Schreibt den übergebenen Inhalt in die CSV-Datei und erzeugt
     * ein neues QuestionRepository, das die Datei automatisch lädt.
     *
     * @param csvContent Inhalt der CSV-Datei (inkl. Header)
     * @return neues QuestionRepository mit geladenen Fragen
     */
    private QuestionRepository createRepoWithCSV(String csvContent) throws IOException {
        Files.writeString(Paths.get(CSV_FILE), csvContent);
        return new QuestionRepository();
    }

    // T1: Vollständige Zeile mit gültiger Difficulty
    //     Deckt ab: V1-no, V2-no, V3-no, V4-no, V5-yes, V6-no

    @Test
    @DisplayName("T1: Vollständige Zeile mit gültiger Difficulty HARD")
    void testVollstaendigeZeileMitDifficulty() throws IOException {
        // Arrange
        String csv = """
                id;topic;question;answerA;answerB;answerC;answerD;correctAnswer;difficulty
                1;Geschichte;Wann begann der 2. Weltkrieg?;1935;1939;1941;1945;2;HARD
                """;

        // Act
        QuestionRepository repo = createRepoWithCSV(csv);
        List<Question> fragen = repo.getQuestionsByTopic("Geschichte");

        // Assert
        assertEquals(1, fragen.size(), "Genau eine Frage sollte geladen werden");

        Question q = fragen.get(0);
        assertEquals("Wann begann der 2. Weltkrieg?", q.getQuestion());
        assertEquals(4, q.getAnswers().length, "4 Antwortoptionen erwartet");
        assertEquals("1935", q.getAnswers()[0]);
        assertEquals("1939", q.getAnswers()[1]);
        assertEquals("1941", q.getAnswers()[2]);
        assertEquals("1945", q.getAnswers()[3]);
        assertEquals(1, q.getCorrectIndex(), "CSV-Wert 2 wird zu Index 1 (0-basiert)");
        assertEquals(Question.Difficulty.HARD, q.getDifficulty(), "Difficulty HARD erwartet");
        assertEquals(100, q.getPoints(), "HARD = 100 Punkte");
    }

    // T2: Zeile ohne Difficulty-Spalte -> Default MEDIUM
    //     Deckt ab: V2-no, V3-no, V4-no, V5-no
    @Test
    @DisplayName("T2: Zeile ohne Difficulty -> Default MEDIUM")
    void testZeileOhneDifficulty() throws IOException {
        // Arrange
        String csv = """
                id;topic;question;answerA;answerB;answerC;answerD;correctAnswer
                1;Geschichte;Wann fiel die Mauer?;1987;1989;1990;1991;2
                """;

        // Act
        QuestionRepository repo = createRepoWithCSV(csv);
        List<Question> fragen = repo.getQuestionsByTopic("Geschichte");

        // Assert
        assertEquals(1, fragen.size(), "Genau eine Frage sollte geladen werden");

        Question q = fragen.get(0);
        assertEquals(Question.Difficulty.MEDIUM, q.getDifficulty(),
                "Ohne Difficulty-Spalte soll MEDIUM als Default gesetzt werden (Z.55)");
        assertEquals(50, q.getPoints(), "MEDIUM = 50 Punkte");
        assertEquals(1, q.getCorrectIndex(), "CSV-Wert 2 wird zu Index 1");
    }

    // T3: Zu wenige Spalten -> Zeile wird übersprungen (continue)
    //     Deckt ab: V2-no, V3-yes

    @Test
    @DisplayName("T3: Zu wenige Spalten -> Zeile wird übersprungen")
    void testZuWenigeSpalten() throws IOException {
        // Arrange
        String csv = """
                id;topic;question;answerA;answerB;answerC;answerD;correctAnswer;difficulty
                1;Geschichte;Nur drei Spalten
                2;Geschichte;Gültige Frage?;A;B;C;D;1;EASY
                """;

        // Act
        QuestionRepository repo = createRepoWithCSV(csv);
        List<Question> fragen = repo.getQuestionsByTopic("Geschichte");

        // Assert
        assertEquals(1, fragen.size(),
                "Nur die gültige Zeile soll geladen werden, fehlerhafte wird übersprungen (Z.44)");
        assertEquals("Gültige Frage?", fragen.get(0).getQuestion());
    }

    // T4: Ungültiger correctIndex -> NumberFormatException
    //     Deckt ab: V2-no, V3-no, V4-yes

    @Test
    @DisplayName("T4: Ungültiger correctIndex -> NumberFormatException")
    void testUngueltigerCorrectIndex() throws IOException {
        // Arrange
        String csv = """
                id;topic;question;answerA;answerB;answerC;answerD;correctAnswer;difficulty
                1;Geschichte;Fehlerhafte Frage?;A;B;C;D;abc;EASY
                2;Geschichte;Gültige Frage?;A;B;C;D;3;EASY
                """;

        // Act
        QuestionRepository repo = createRepoWithCSV(csv);
        List<Question> fragen = repo.getQuestionsByTopic("Geschichte");

        // Assert
        assertEquals(1, fragen.size(),
                "Zeile mit ungültigem Index wird übersprungen (NumberFormatException, Z.63)");
        assertEquals("Gültige Frage?", fragen.get(0).getQuestion());
    }

    // T5: Ungültiger Difficulty-Wert -> IllegalArgumentException (Fallback MEDIUM)
    //     Deckt ab: V2-no, V3-no, V4-no, V5-yes, V6-yes

    @Test
    @DisplayName("T5: Ungültiger Difficulty-Wert -> Fallback auf MEDIUM")
    void testUngueltigerDifficultyWert() throws IOException {
        // Arrange
        String csv = """
                id;topic;question;answerA;answerB;answerC;answerD;correctAnswer;difficulty
                1;Geschichte;Frage mit falschem Diff?;A;B;C;D;2;SUPERHARD
                """;

        // Act
        QuestionRepository repo = createRepoWithCSV(csv);
        List<Question> fragen = repo.getQuestionsByTopic("Geschichte");

        // Assert
        assertEquals(1, fragen.size(), "Frage soll trotzdem geladen werden");
        assertEquals(Question.Difficulty.MEDIUM, fragen.get(0).getDifficulty(),
                "Bei ungültigem Difficulty-Wert soll MEDIUM als Fallback bleiben (Z.55/59)");
    }

    // T6: CSV-Datei fehlt -> FileNotFoundException
    //     Deckt ab: V1-yes

    @Test
    @DisplayName("T6: CSV-Datei nicht vorhanden -> leere Liste")
    void testDateiNichtVorhanden() throws IOException {
        // Arrange: CSV-Datei temporär löschen
        Path csvPath = Paths.get(CSV_FILE);
        Files.delete(csvPath);

        // Act
        QuestionRepository repo = new QuestionRepository();
        List<Question> fragen = repo.getQuestionsByTopic("Geschichte");

        // Assert
        assertTrue(fragen.isEmpty(),
                "Bei fehlender CSV-Datei soll die Liste leer sein (FileNotFoundException, Z.68)");
    }

    // T7: Leere CSV (nur Header) -> Schleife wird nicht betreten
    //     Deckt ab: V1-no, V2-yes

    @Test
    @DisplayName("T7: Leere CSV mit nur Header -> leere Liste")
    void testLeereCSVNurHeader() throws IOException {
        // Arrange
        String csv = "id;topic;question;answerA;answerB;answerC;answerD;correctAnswer;difficulty\n";

        // Act
        QuestionRepository repo = createRepoWithCSV(csv);
        List<Question> fragen = repo.getQuestionsByTopic("Geschichte");

        // Assert
        assertTrue(fragen.isEmpty(),
                "Bei CSV mit nur Header soll die Liste leer sein (line == null, Z.42)");
    }
}
