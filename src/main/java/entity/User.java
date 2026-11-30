package entity;

/** An account username and stored password hash. */
public class User {
    private final String username;
    private final String passwordHash;

    /**
     * Creates an account record from a username and an already hashed password.
     * @param username account username
     * @param passwordHash previously generated password hash, not a plaintext password
     */
    public User(String username, String passwordHash) {
        this.username = username;
        this.passwordHash = passwordHash;
    }
    /**
     * Returns the account username.
     * @return the account username
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * Returns the stored password hash for persistence and verification.
     * @return the stored password hash
     */
    public String getPasswordHash() {
        return passwordHash;
    }
}
