package account;

import data_access.LocalJsonStorage;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests local replay storage without writing to a real account directory. */
public class AccountLocalJsonStorageTest {
    @TempDir
    Path directory;

    /** The supplied JSON keeps its original formatting and Unicode text. */
    @Test
    void testSavePreservesOriginalJson() throws IOException {
        LocalJsonStorage storage = new LocalJsonStorage(directory.resolve("replays"));
        String json = "{\n  \"opponent\": \"玩家二\",\n  \"moves\": []\n}\n";
        Path file = storage.save("Jean", json);
        assertTrue(file.getFileName().toString().endsWith(".json"));
        assertArrayEquals(json.getBytes(StandardCharsets.UTF_8), Files.readAllBytes(file));
    }

    /** Account folder names separate case variants and keep path characters inside the root. */
    @Test
    void testSaveSeparatesAccountDirectories() throws IOException {
        Path root = directory.resolve("replays");
        LocalJsonStorage storage = new LocalJsonStorage(root);
        Path first = storage.save("Jean", "{}");
        Path second = storage.save("jean", "{}");
        Path unusual = storage.save("../玩家", "{}");
        assertNotEquals(first.getParent(), second.getParent());
        assertNotEquals(first.getParent(), unusual.getParent());
        assertEquals(root, unusual.getParent().getParent());
        assertEquals(first.getParent(), new LocalJsonStorage(root).getAccountDirectory("Jean"));
    }

    /** Saving another replay for the same account creates a separate file. */
    @Test
    void testSaveKeepsPreviousReplay() throws IOException {
        LocalJsonStorage storage = new LocalJsonStorage(directory);
        Path first = storage.save("Jean", "{\"moves\":[]}");
        Path second = storage.save("Jean", "{\"moves\":[[1,2]]}");
        assertEquals(first.getParent(), second.getParent());
        assertNotEquals(first, second);
        assertArrayEquals("{\"moves\":[]}".getBytes(StandardCharsets.UTF_8), Files.readAllBytes(first));
    }

    /** A missing account or blank JSON must not create any replay folders. */
    @Test
    void testSaveRejectsMissingInputBeforeWriting() {
        Path root = directory.resolve("replays");
        LocalJsonStorage storage = new LocalJsonStorage(root);
        assertThrows(IllegalArgumentException.class, () -> {
            storage.save(null, "{}");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            storage.save("Jean", "  ");
        });
        assertFalse(Files.exists(root));
    }
}
