package account;

import data_access.FileUserDataAccessObject;
import entity.PasswordHasher;
import entity.User;
import entity.UserFactory;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests real JSON storage using a separate temporary directory for each test. */
public class AccountFileUserDataAccessObjectTest {
    @TempDir
    Path directory;
    private static User user;

    @BeforeAll
    static void createUser() {
        user = new UserFactory().create("Jean", "secret");
    }

    /** Opening an unused location must not create an empty account file. */
    @Test
    void testConstructorDoesNotWriteMissingFile() {
        Path file = directory.resolve("users.json");
        FileUserDataAccessObject users = new FileUserDataAccessObject(file);
        assertFalse(Files.exists(file));
        assertFalse(users.existsByName("Jean"));
    }

    /** Saved accounts, including Unicode names, survive a new DAO instance. */
    @Test
    void testSaveReloadsMultipleUsers() throws IOException {
        Path file = directory.resolve("account-data/users.json");
        FileUserDataAccessObject users = new FileUserDataAccessObject(file);
        users.save(user);
        users.save(new User("另一个用户", user.getPasswordHash()));
        FileUserDataAccessObject reloaded = new FileUserDataAccessObject(file);
        assertTrue(reloaded.existsByName("Jean"));
        assertTrue(reloaded.existsByName("另一个用户"));
        assertTrue(PasswordHasher.verify("secret", reloaded.get("Jean").getPasswordHash()));
        String saved = new String(Files.readAllBytes(file), StandardCharsets.UTF_8);
        assertFalse(saved.contains("secret"));
    }

    /** Login state is temporary and is not restored from the account file. */
    @Test
    void testCurrentUsernameIsNotPersisted() {
        Path file = directory.resolve("users.json");
        FileUserDataAccessObject users = new FileUserDataAccessObject(file);
        users.save(user);
        users.setCurrentUsername("Jean");
        assertEquals("Jean", users.getCurrentUsername());
        assertNull(new FileUserDataAccessObject(file).getCurrentUsername());
    }

    /** Invalid JSON is reported without replacing the original file. */
    @Test
    void testConstructorPreservesCorruptFile() throws IOException {
        Path file = directory.resolve("users.json");
        byte[] original = "broken json".getBytes(StandardCharsets.UTF_8);
        Files.write(file, original);
        assertThrows(IllegalStateException.class, () -> {
            new FileUserDataAccessObject(file);
        });
        assertArrayEquals(original, Files.readAllBytes(file));
    }

    /** An array cannot be loaded as a map of account records. */
    @Test
    void testConstructorRejectsWrongJsonStructure() throws IOException {
        Path file = directory.resolve("users.json");
        Files.write(file, "[]".getBytes(StandardCharsets.UTF_8));
        assertThrows(IllegalStateException.class, () -> {
            new FileUserDataAccessObject(file);
        });
    }

    /** A normal file cannot serve as the parent account directory. */
    @Test
    void testSaveDoesNotUpdateMemoryAfterWriteFailure() throws IOException {
        Path parent = directory.resolve("Data");
        FileUserDataAccessObject users = new FileUserDataAccessObject(parent.resolve("users.json"));
        Files.write(parent, new byte[0]);
        assertThrows(IllegalStateException.class, () -> {
            users.save(user);
        });
        assertFalse(users.existsByName("Jean"));
        assertTrue(Files.isRegularFile(parent));
    }
}
