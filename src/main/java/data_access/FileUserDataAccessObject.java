package data_access;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import entity.User;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Map;
import use_case.login.LoginUserDataAccessInterface;
import use_case.signup.SignupUserDataAccessInterface;

/** Stores username-to-password-hash records in JSON; login state stays in memory. */
public class FileUserDataAccessObject
    implements LoginUserDataAccessInterface, SignupUserDataAccessInterface {
    private final Path filePath;
    private final ObjectMapper mapper = new ObjectMapper();
    private final Map<String, User> users = new HashMap<>();
    private String currentUsername;

    /**
     * Creates an account repository from an existing or missing JSON file.
     * @param filePath path of the JSON account file
     * @throws IllegalStateException if account storage cannot be read or written
     */
    public FileUserDataAccessObject(Path filePath) {
        this.filePath = filePath.toAbsolutePath();
        if (!Files.exists(this.filePath)) {
            return;
        }
        try {
            JsonNode root = mapper.readTree(this.filePath.toFile());
            if (root == null || !root.isObject()) {
                throw new IOException("Invalid account file.");
            }
            for (Map.Entry<String, JsonNode> entry : root.properties()) {
                if (entry.getKey().trim().isEmpty() || !entry.getValue().isTextual()) {
                    throw new IOException("Invalid account record.");
                }
                users.put(entry.getKey(), new User(entry.getKey(), entry.getValue().asText()));
            }
        }
        catch (IOException e) {
            throw new IllegalStateException("Unable to load accounts.", e);
        }
    }

    /** {@inheritDoc} */
    @Override
    public boolean existsByName(String username) {
        return users.containsKey(username);
    }

    /** {@inheritDoc} */
    @Override
    public User get(String username) {
        return users.get(username);
    }

    /** {@inheritDoc} */
    @Override
    public void save(User user) {
        ObjectNode root = mapper.createObjectNode();
        for (User existingUser : users.values()) {
            root.put(existingUser.getUsername(), existingUser.getPasswordHash());
        }
        root.put(user.getUsername(), user.getPasswordHash());

        Path temporaryFile = null;
        try {
            Files.createDirectories(filePath.getParent());
            temporaryFile = Files.createTempFile(filePath.getParent(), "accounts-", ".tmp");
            mapper.writerWithDefaultPrettyPrinter().writeValue(temporaryFile.toFile(), root);
            Files.move(temporaryFile, filePath, StandardCopyOption.REPLACE_EXISTING);
            users.put(user.getUsername(), user);
        }
        catch (IOException e) {
            throw new IllegalStateException("Unable to save accounts.", e);
        }
        finally {
            if (temporaryFile != null) {
                try {
                    Files.deleteIfExists(temporaryFile);
                }
                catch (IOException e) {
                    // A leftover temporary file does not change the saved account data.
                }
            }
        }
    }

    /** {@inheritDoc} */
    @Override
    public void setCurrentUsername(String name) {
        currentUsername = name;
    }

    /**
     * Returns the temporary login state.
     * @return the current username, or null when nobody is logged in
     */
    public String getCurrentUsername() {
        return currentUsername;
    }
}
