package Test;

import model.Player;
import org.junit.jupiter.api.*;
import repository.HighscoreRepository;
import repository.PlayerRepository;

import java.io.*;
import java.nio.file.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Blackbox-Tests für die Methode getUserHighscore(String name)
 * der Klasse HighscoreRepository.
 *
 * Testmethode: Äquivalenzklassenbildung (Partitionsmethode)
 *
 * Getestete Äquivalenzklassen:
 *   E1: name ist null                                  → "0"
 *   E2: name ist ein leerer String                     → "0"
 *   E3: name ist ein existierender Spieler (exakt)     → Highscore als String
 *   E4: name ist ein existierender Spieler (case-insensitive) → Highscore als String
 *   E5: name ist ein nicht-existierender Spieler       → "0"
 *   Z1: Repository ist leer                            → "0"
 *   Z2: Repository hat genau einen Spieler             → Highscore als String
 *   Z3: Repository hat mehrere Spieler                 → korrekter Highscore
 *   H1: Highscore ist 0                               → "0"
 *   H2: Highscore ist positiv                          → z.B. "9999"
 *   H3: Highscore ist negativ                          → z.B. "-10"
 *   H4: Highscore ist Integer.MAX_VALUE                → "2147483647"
 */
@DisplayName("Blackbox-Tests: HighscoreRepository.getUserHighscore()")
class BlackboxTestGetUserHighscore {

    /** Pfad zur Player-CSV-Datei */
    private static final String PLAYER_CSV = "src/data/player.csv";

    /** Sicherungskopie der originalen CSV-Datei */
    private static Path backupPath;

    /**
     * Erstellt vor allen Tests eine Sicherungskopie der originalen player.csv,
     * damit diese nach den Tests wiederhergestellt werden kann.
     */
    @BeforeAll
    static void setUp() throws IOException {
        backupPath = Paths.get(PLAYER_CSV + ".backup");
        Files.copy(Paths.get(PLAYER_CSV), backupPath, StandardCopyOption.REPLACE_EXISTING);
    }

    /**
     * Stellt nach jedem einzelnen Test die originale player.csv wieder her,
     * sodass jeder Test mit dem gleichen Ausgangszustand startet.
     */
    @AfterEach
    void restoreCSV() throws IOException {
        Files.copy(backupPath, Paths.get(PLAYER_CSV), StandardCopyOption.REPLACE_EXISTING);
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
     * Schreibt den übergebenen Inhalt in die player.csv
     * und erzeugt ein neues HighscoreRepository.
     *
     * @param csvContent Inhalt der player.csv (inkl. Header)
     * @return neues HighscoreRepository
     */
    private HighscoreRepository createRepoWithCSV(String csvContent) throws IOException {
        Files.writeString(Paths.get(PLAYER_CSV), csvContent);
        PlayerRepository playerRepo = new PlayerRepository();
        return new HighscoreRepository(playerRepo);
    }

    // E1: name ist null → "0"
    //     Deckt ab: Ungültiger Eingabeparameter (null)

    @Test
    @DisplayName("E1: name ist null → \"0\"")
    void testNameIsNull() throws IOException {
        // Arrange
        String csv = "Name,HighScore\nAlice,100\n";
        HighscoreRepository repo = createRepoWithCSV(csv);

        // Act
        String result = repo.getUserHighscore(null);

        // Assert
        assertEquals("0", result,
                "Bei name=null wird kein Spieler gefunden (equalsIgnoreCase(null) gibt false zurück), " +
                        "daher soll \"0\" zurückgegeben werden");
    }

    // E2: name ist ein leerer String → "0"
    //     Deckt ab: Ungültiger Eingabeparameter (leer)

    @Test
    @DisplayName("E2: name ist ein leerer String → \"0\"")
    void testNameIsEmptyString() throws IOException {
        // Arrange
        String csv = "Name,HighScore\nAlice,100\n";
        HighscoreRepository repo = createRepoWithCSV(csv);

        // Act
        String result = repo.getUserHighscore("");

        // Assert
        assertEquals("0", result,
                "Ein leerer Name sollte keinen Spieler finden und \"0\" zurückgeben");
    }

    // E3: name stimmt exakt mit einem vorhandenen Spieler überein → Highscore
    //     Deckt ab: Gültiger Eingabeparameter (exakte Schreibweise)

    @Test
    @DisplayName("E3: Existierender Spieler (exakte Schreibweise) → Highscore")
    void testExactNameMatch() throws IOException {
        // Arrange
        String csv = "Name,HighScore\nAlice,150\n";
        HighscoreRepository repo = createRepoWithCSV(csv);

        // Act
        String result = repo.getUserHighscore("Alice");

        // Assert
        assertEquals("150", result,
                "Bei exakter Namensübereinstimmung soll der Highscore zurückgegeben werden");
    }

    // E4: name in anderer Groß-/Kleinschreibung → Highscore
    //     Deckt ab: Gültiger Eingabeparameter (case-insensitive)

    @Test
    @DisplayName("E4: Existierender Spieler (andere Groß-/Kleinschreibung) → Highscore")
    void testCaseInsensitiveMatch() throws IOException {
        // Arrange
        String csv = "Name,HighScore\nAlice,150\n";
        HighscoreRepository repo = createRepoWithCSV(csv);

        // Act
        String result = repo.getUserHighscore("aLiCe");

        // Assert
        assertEquals("150", result,
                "Bei abweichender Groß-/Kleinschreibung soll der Spieler trotzdem gefunden werden");
    }

    // E5: name ist ein nicht-existierender Spieler → "0"
    //     Deckt ab: Ungültiger Eingabeparameter (nicht vorhanden)

    @Test
    @DisplayName("E5: Nicht-existierender Spieler → \"0\"")
    void testNonExistentPlayer() throws IOException {
        // Arrange
        String csv = "Name,HighScore\nAlice,150\n";
        HighscoreRepository repo = createRepoWithCSV(csv);

        // Act
        String result = repo.getUserHighscore("NichtVorhanden");

        // Assert
        assertEquals("0", result,
                "Ein nicht-existierender Spieler soll \"0\" zurückgeben");
    }

    // Z1: Repository ist leer → "0"
    //     Deckt ab: Grenzfall (keine Spieler vorhanden)

    @Test
    @DisplayName("Z1: Leeres Repository → \"0\"")
    void testEmptyRepository() throws IOException {
        // Arrange
        String csv = "Name,HighScore\n";
        HighscoreRepository repo = createRepoWithCSV(csv);

        // Act
        String result = repo.getUserHighscore("Alice");

        // Assert
        assertEquals("0", result,
                "Bei leerem Repository soll immer \"0\" zurückgegeben werden");
    }

    // Z2: Repository enthält genau einen Spieler → Highscore
    //     Deckt ab: Minimaler Datenzustand

    @Test
    @DisplayName("Z2: Repository mit genau einem Spieler → Highscore")
    void testSinglePlayer() throws IOException {
        // Arrange
        String csv = "Name,HighScore\nBob,200\n";
        HighscoreRepository repo = createRepoWithCSV(csv);

        // Act
        String result = repo.getUserHighscore("Bob");

        // Assert
        assertEquals("200", result,
                "Bei einem einzelnen Spieler soll dessen Highscore zurückgegeben werden");
    }

    // Z3: Repository enthält mehrere Spieler → korrekter Highscore
    //     Deckt ab: Mehrere Spieler, korrekter muss gefunden werden

    @Test
    @DisplayName("Z3: Repository mit mehreren Spielern → korrekter Highscore")
    void testMultiplePlayers() throws IOException {
        // Arrange
        String csv = "Name,HighScore\nAlice,100\nBob,250\nCharlie,50\n";
        HighscoreRepository repo = createRepoWithCSV(csv);

        // Act
        String result = repo.getUserHighscore("Bob");

        // Assert
        assertEquals("250", result,
                "Bei mehreren Spielern soll der Highscore des gesuchten Spielers zurückgegeben werden");
    }

    // H1: Spieler hat Highscore 0 → "0"
    //     Deckt ab: Grenzfall (Rückgabewert identisch mit "nicht gefunden")

    @Test
    @DisplayName("H1: Spieler mit Highscore 0 → \"0\" (nicht unterscheidbar von 'nicht gefunden')")
    void testHighscoreIsZero() throws IOException {
        // Arrange
        String csv = "Name,HighScore\nAlice,0\n";
        HighscoreRepository repo = createRepoWithCSV(csv);

        // Act
        String result = repo.getUserHighscore("Alice");

        // Assert
        assertEquals("0", result,
                "Ein Spieler mit Highscore 0 soll \"0\" zurückgeben");
    }

    // H2: Spieler hat positiven Highscore → korrekter String
    //     Deckt ab: Standardfall (positiver Wert)

    @Test
    @DisplayName("H2: Spieler mit positivem Highscore → korrekter String")
    void testPositiveHighscore() throws IOException {
        // Arrange
        String csv = "Name,HighScore\nAlice,9999\n";
        HighscoreRepository repo = createRepoWithCSV(csv);

        // Act
        String result = repo.getUserHighscore("Alice");

        // Assert
        assertEquals("9999", result,
                "Ein positiver Highscore soll korrekt als String zurückgegeben werden");
    }

    // H3: Spieler hat negativen Highscore → negativer String
    //     Deckt ab: Grenzfall (negativer Wert, technisch möglich)

    @Test
    @DisplayName("H3: Spieler mit negativem Highscore → negativer String")
    void testNegativeHighscore() throws IOException {
        // Arrange
        String csv = "Name,HighScore\nAlice,-10\n";
        HighscoreRepository repo = createRepoWithCSV(csv);

        // Act
        String result = repo.getUserHighscore("Alice");

        // Assert
        assertEquals("-10", result,
                "Ein negativer Highscore soll korrekt als String (z.B. \"-10\") zurückgegeben werden");
    }

    // H4: Spieler hat Integer.MAX_VALUE als Highscore → "2147483647"
    //     Deckt ab: Grenzfall (maximaler int-Wert)

    @Test
    @DisplayName("H4: Spieler mit Integer.MAX_VALUE → \"2147483647\"")
    void testMaxIntHighscore() throws IOException {
        // Arrange
        String csv = "Name,HighScore\nAlice,2147483647\n";
        HighscoreRepository repo = createRepoWithCSV(csv);

        // Act
        String result = repo.getUserHighscore("Alice");

        // Assert
        assertEquals("2147483647", result,
                "Der maximale int-Wert soll korrekt als String dargestellt werden");
    }
}
