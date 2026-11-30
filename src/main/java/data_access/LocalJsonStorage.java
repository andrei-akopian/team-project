package data_access;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

/** Saves JSON supplied by the caller in a local directory for the account. */
public class LocalJsonStorage {
    private final Path replayDirectory;

    /** Uses the replay directory in the operating system user's home directory. */
    public LocalJsonStorage() {
        this(Paths.get(System.getProperty("user.home"), ".five-in-a-row", "replays"));
    }

    /**
     * Uses a caller-supplied root directory for the account folders.
     * @param replayDirectory location of the local replay folders
     */
    public LocalJsonStorage(Path replayDirectory) {
        this.replayDirectory = replayDirectory.toAbsolutePath().normalize();
    }

    /**
     * Returns the stable folder for the account. Account names are case-sensitive.
     * @param ownerUsername exact username of the account that owns the replay
     * @return the local account folder, which may not exist yet
     * @throws IllegalArgumentException if no username is given
     */
    public Path getAccountDirectory(String ownerUsername) {
        if (ownerUsername == null || ownerUsername.trim().isEmpty()) {
            throw new IllegalArgumentException("A replay needs an account username.");
        }
        // A fixed-length lowercase name keeps username characters out of file paths.
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] key = digest.digest(ownerUsername.getBytes(StandardCharsets.UTF_8));
            StringBuilder folderName = new StringBuilder();
            for (byte value : key) {
                folderName.append(String.format("%02x", value & 0xff));
            }
            return replayDirectory.resolve(folderName.toString());
        }
        catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is unavailable.", e);
        }
    }

    /**
     * Writes an already generated JSON string to a new file without changing its contents.
     * @param ownerUsername exact username of the account that owns the replay
     * @param json JSON text supplied by the caller
     * @return absolute path of the saved replay file
     * @throws IllegalArgumentException if the username or JSON text is missing
     * @throws IOException if the replay cannot be saved
     */
    public Path save(String ownerUsername, String json) throws IOException {
        if (json == null || json.trim().isEmpty()) {
            throw new IllegalArgumentException("Replay JSON is required.");
        }
        Path accountDirectory = getAccountDirectory(ownerUsername);
        Files.createDirectories(accountDirectory);
        Path replayFile = accountDirectory.resolve(UUID.randomUUID() + ".json");
        Path temporaryFile = Files.createTempFile(accountDirectory, "replay-", ".tmp");
        try {
            Files.write(temporaryFile, json.getBytes(StandardCharsets.UTF_8));
            return Files.move(temporaryFile, replayFile);
        }
        finally {
            Files.deleteIfExists(temporaryFile);
        }
    }
}
