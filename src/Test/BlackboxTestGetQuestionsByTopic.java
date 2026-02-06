package Test;

import model.Question;
import org.junit.jupiter.api.*;
import repository.QuestionRepository;

import java.io.*;
import java.nio.file.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Blackbox-Tests für die Methode getQuestionsByTopic(String topic)
 * der Klasse QuestionRepository.
 *
 * Testmethode: Äquivalenzklassenbildung (Partitionsmethode)
 *
 * Getestete Dimensionen:
 *   Dimension 1 – Eingabeparameter topic          (E1–E7)
 *   Dimension 2 – Zustand des Repositories         (Z1–Z4)
 *   Dimension 3 – Beschaffenheit gespeicherter Topics (T1–T3)
 */
@DisplayName("Blackbox-Tests: QuestionRepository.getQuestionsByTopic()")
class BlackboxTestGetQuestionsByTopic {

    /** Pfad zur Questions-CSV-Datei */
    private static final String CSV_FILE = "src/data/questions.csv";

    /** Sicherungskopie der originalen CSV-Datei */
    private static Path backupPath;

    /** Standard-Header der CSV-Datei */
    private static final String CSV_HEADER =
            "id;topic;question;answerA;answerB;answerC;answerD;correctAnswer;difficulty";

    /**
     * Erstellt vor allen Tests eine Sicherungskopie der originalen questions.csv.
     */
    @BeforeAll
    static void backupCSV() throws IOException {
        backupPath = Paths.get(CSV_FILE + ".backup");
        Files.copy(Paths.get(CSV_FILE), backupPath, StandardCopyOption.REPLACE_EXISTING);
    }

    /**
     * Stellt nach jedem Test die originale questions.csv wieder her.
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

    /**
     * Hilfsmethode: Schreibt den übergebenen CSV-Inhalt in die questions.csv
     * und erzeugt ein neues QuestionRepository.
     *
     * @param csvContent Inhalt der questions.csv (inkl. Header)
     * @return neues QuestionRepository
     */
    private QuestionRepository createRepoWithCSV(String csvContent) throws IOException {
        Files.writeString(Paths.get(CSV_FILE), csvContent);
        return new QuestionRepository();
    }

    /**
     * Hilfsmethode: Erzeugt eine gültige CSV-Zeile für eine Frage.
     *
     * @param id         ID der Frage
     * @param topic      Thema der Frage
     * @param difficulty Schwierigkeitsgrad
     * @return formatierte CSV-Zeile
     */
    private String csvLine(int id, String topic, String difficulty) {
        return id + ";" + topic + ";Frage " + id + "?;A;B;C;D;1;" + difficulty;
    }

    // ========================================================================
    // Dimension 1: Eingabeparameter topic (E1–E7)
    // ========================================================================

    /**
     * E1: topic ist null.
     * Erwartung: NullPointerException, da topic.trim() auf null aufgerufen wird.
     */
    @Test
    @DisplayName("E1: topic ist null → NullPointerException")
    void testE1_TopicIsNull() throws IOException {
        String csv = CSV_HEADER + "\n" + csvLine(1, "Sport", "EASY") + "\n";
        QuestionRepository repo = createRepoWithCSV(csv);

        assertThrows(NullPointerException.class, () -> repo.getQuestionsByTopic(null),
                "Bei topic=null wird NullPointerException erwartet, da trim() auf null aufgerufen wird");
    }

    /**
     * E2: topic ist ein leerer String "".
     * Nach trim() bleibt "", kein Thema hat einen leeren Namen → leere Liste.
     */
    @Test
    @DisplayName("E2: topic ist ein leerer String → leere Liste")
    void testE2_TopicIsEmptyString() throws IOException {
        String csv = CSV_HEADER + "\n" + csvLine(1, "Sport", "EASY") + "\n";
        QuestionRepository repo = createRepoWithCSV(csv);

        List<Question> result = repo.getQuestionsByTopic("");

        assertTrue(result.isEmpty(),
                "Ein leerer Topic-String sollte keine Fragen finden");
    }

    /**
     * E3: topic besteht nur aus Leerzeichen.
     * Nach trim() bleibt "" → leere Liste.
     */
    @Test
    @DisplayName("E3: topic besteht nur aus Leerzeichen → leere Liste")
    void testE3_TopicIsOnlyWhitespace() throws IOException {
        String csv = CSV_HEADER + "\n" + csvLine(1, "Sport", "EASY") + "\n";
        QuestionRepository repo = createRepoWithCSV(csv);

        List<Question> result = repo.getQuestionsByTopic("   ");

        assertTrue(result.isEmpty(),
                "Ein Topic aus nur Leerzeichen sollte nach trim() keine Fragen finden");
    }

    /**
     * E4: topic ist ein existierendes Thema in exakter Schreibweise.
     * Alle Fragen zu diesem Thema sollen zurückgegeben werden.
     */
    @Test
    @DisplayName("E4: Existierendes Thema (exakte Schreibweise) → passende Fragen")
    void testE4_ExactTopicMatch() throws IOException {
        String csv = CSV_HEADER + "\n"
                + csvLine(1, "Sport", "EASY") + "\n"
                + csvLine(2, "Sport", "MEDIUM") + "\n"
                + csvLine(3, "Geschichte", "HARD") + "\n";
        QuestionRepository repo = createRepoWithCSV(csv);

        List<Question> result = repo.getQuestionsByTopic("Sport");

        assertEquals(2, result.size(),
                "Es sollten genau 2 Sport-Fragen gefunden werden");
    }

    /**
     * E5: topic ist ein existierendes Thema in anderer Groß-/Kleinschreibung.
     * Durch toLowerCase-Normalisierung soll der Abgleich trotzdem funktionieren.
     */
    @Test
    @DisplayName("E5: Existierendes Thema (andere Groß-/Kleinschreibung) → passende Fragen")
    void testE5_CaseInsensitiveMatch() throws IOException {
        String csv = CSV_HEADER + "\n"
                + csvLine(1, "Sport", "EASY") + "\n"
                + csvLine(2, "Sport", "MEDIUM") + "\n";
        QuestionRepository repo = createRepoWithCSV(csv);

        List<Question> result = repo.getQuestionsByTopic("sPoRt");

        assertEquals(2, result.size(),
                "Case-insensitive Suche soll alle passenden Fragen finden");
    }

    /**
     * E6: topic hat führende und nachfolgende Leerzeichen.
     * Durch trim()-Normalisierung sollen die Leerzeichen entfernt werden.
     */
    @Test
    @DisplayName("E6: Topic mit Leerzeichen drumherum → passende Fragen (durch trim)")
    void testE6_TopicWithLeadingTrailingSpaces() throws IOException {
        String csv = CSV_HEADER + "\n"
                + csvLine(1, "Sport", "EASY") + "\n";
        QuestionRepository repo = createRepoWithCSV(csv);

        List<Question> result = repo.getQuestionsByTopic("  Sport  ");

        assertEquals(1, result.size(),
                "Führende/nachfolgende Leerzeichen sollen durch trim() entfernt werden");
    }

    /**
     * E7: topic ist ein nicht-existierendes Thema.
     * Kein Thema stimmt überein → leere Liste.
     */
    @Test
    @DisplayName("E7: Nicht-existierendes Thema → leere Liste")
    void testE7_NonExistentTopic() throws IOException {
        String csv = CSV_HEADER + "\n"
                + csvLine(1, "Sport", "EASY") + "\n";
        QuestionRepository repo = createRepoWithCSV(csv);

        List<Question> result = repo.getQuestionsByTopic("Astronomie");

        assertTrue(result.isEmpty(),
                "Ein nicht-existierendes Thema sollte eine leere Liste zurückgeben");
    }

    // ========================================================================
    // Dimension 2: Zustand des Repositories (Z1–Z4)
    // ========================================================================

    /**
     * Z1: Repository ist leer (nur Header, keine Fragen).
     * Für jedes Thema soll eine leere Liste zurückgegeben werden.
     */
    @Test
    @DisplayName("Z1: Leeres Repository → leere Liste")
    void testZ1_EmptyRepository() throws IOException {
        String csv = CSV_HEADER + "\n";
        QuestionRepository repo = createRepoWithCSV(csv);

        List<Question> result = repo.getQuestionsByTopic("Sport");

        assertTrue(result.isEmpty(),
                "Bei leerem Repository soll immer eine leere Liste zurückgegeben werden");
    }

    /**
     * Z2: Repository hat genau eine Frage zum gesuchten Thema.
     * Minimaler Datenzustand – Liste mit genau einem Element.
     */
    @Test
    @DisplayName("Z2: Eine Frage zum Thema → Liste mit einem Element")
    void testZ2_SingleMatchingQuestion() throws IOException {
        String csv = CSV_HEADER + "\n"
                + csvLine(1, "Sport", "EASY") + "\n";
        QuestionRepository repo = createRepoWithCSV(csv);

        List<Question> result = repo.getQuestionsByTopic("Sport");

        assertEquals(1, result.size(),
                "Es sollte genau eine Frage gefunden werden");
        assertEquals("Frage 1?", result.get(0).getQuestion(),
                "Die gefundene Frage soll den korrekten Text haben");
    }

    /**
     * Z3: Repository hat mehrere Fragen zum gesuchten Thema.
     * Alle passenden Fragen sollen in der Liste enthalten sein.
     */
    @Test
    @DisplayName("Z3: Mehrere Fragen zum Thema → alle in der Liste")
    void testZ3_MultipleMatchingQuestions() throws IOException {
        String csv = CSV_HEADER + "\n"
                + csvLine(1, "Sport", "EASY") + "\n"
                + csvLine(2, "Sport", "MEDIUM") + "\n"
                + csvLine(3, "Sport", "HARD") + "\n"
                + csvLine(4, "Geschichte", "EASY") + "\n";
        QuestionRepository repo = createRepoWithCSV(csv);

        List<Question> result = repo.getQuestionsByTopic("Sport");

        assertEquals(3, result.size(),
                "Es sollten genau 3 Sport-Fragen gefunden werden");
    }

    /**
     * Z4: Repository hat Fragen, aber keine zum gesuchten Thema.
     * Leere Liste, obwohl andere Fragen existieren.
     */
    @Test
    @DisplayName("Z4: Fragen vorhanden, aber keine zum gesuchten Thema → leere Liste")
    void testZ4_NoMatchingQuestions() throws IOException {
        String csv = CSV_HEADER + "\n"
                + csvLine(1, "Geschichte", "EASY") + "\n"
                + csvLine(2, "Film", "MEDIUM") + "\n";
        QuestionRepository repo = createRepoWithCSV(csv);

        List<Question> result = repo.getQuestionsByTopic("Sport");

        assertTrue(result.isEmpty(),
                "Wenn keine Frage zum gesuchten Thema passt, soll die Liste leer sein");
    }

    // ========================================================================
    // Dimension 3: Beschaffenheit gespeicherter Topics (T1–T3)
    // ========================================================================

    /**
     * T1: Gespeicherte Themen haben einheitliche Schreibweise.
     * Normaler Abgleich nach toLowerCase-Normalisierung.
     */
    @Test
    @DisplayName("T1: Einheitliche Schreibweise der gespeicherten Topics → korrekte Filterung")
    void testT1_UniformStoredTopics() throws IOException {
        String csv = CSV_HEADER + "\n"
                + csvLine(1, "Sport", "EASY") + "\n"
                + csvLine(2, "Sport", "HARD") + "\n";
        QuestionRepository repo = createRepoWithCSV(csv);

        List<Question> result = repo.getQuestionsByTopic("sport");

        assertEquals(2, result.size(),
                "Einheitlich gespeicherte Topics sollen korrekt per toLowerCase gefunden werden");
    }

    /**
     * T2: Gespeicherte Themen haben gemischte Groß-/Kleinschreibung.
     * Durch toLowerCase auf beiden Seiten sollen alle Varianten gefunden werden.
     */
    @Test
    @DisplayName("T2: Gemischte Schreibweisen in gespeicherten Topics → alle gefunden")
    void testT2_MixedCaseStoredTopics() throws IOException {
        String csv = CSV_HEADER + "\n"
                + csvLine(1, "sport", "EASY") + "\n"
                + csvLine(2, "SPORT", "MEDIUM") + "\n"
                + csvLine(3, "Sport", "HARD") + "\n";
        QuestionRepository repo = createRepoWithCSV(csv);

        List<Question> result = repo.getQuestionsByTopic("Sport");

        assertEquals(3, result.size(),
                "Alle Schreibweisen (sport, SPORT, Sport) sollen durch toLowerCase gefunden werden");
    }

    /**
     * T3: Gespeichertes Thema enthält Leerzeichen im Namen (z.B. "Pop Musik").
     * trim() wird nur auf den Eingabeparameter angewandt, nicht auf die gespeicherten Topics.
     */
    @Test
    @DisplayName("T3: Topic mit Leerzeichen im Namen → korrekte Filterung")
    void testT3_TopicWithSpacesInName() throws IOException {
        String csv = CSV_HEADER + "\n"
                + csvLine(1, "Pop Musik", "EASY") + "\n"
                + csvLine(2, "Rock Musik", "MEDIUM") + "\n";
        QuestionRepository repo = createRepoWithCSV(csv);

        List<Question> result = repo.getQuestionsByTopic("Pop Musik");

        assertEquals(1, result.size(),
                "Topics mit Leerzeichen im Namen sollen korrekt gefiltert werden");
        assertEquals("Frage 1?", result.get(0).getQuestion());
    }
}
