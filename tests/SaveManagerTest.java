import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;

import saves.Character;
import saves.SaveManager;

@DisplayName("Lab 14 Tests")
public class SaveManagerTest {
    @TempDir Path tmp;
    private Character hero;

    @BeforeEach
    void setUp() { hero = new Character("Aragorn", 100, 50, 250); }

    @Test
    void roundTripMatches() throws IOException {
        Path p = tmp.resolve("hero.csv");
        SaveManager.save(hero, p.toString());
        Character loaded = SaveManager.load(p.toString());
        assertNotNull(loaded);
        assertEquals("Aragorn", loaded.getName());
    }
}
