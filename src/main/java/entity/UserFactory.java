package entity;

/** Creates accounts with salted password hashes. */
public class UserFactory {
    /**
     * Creates an account with a salted hash of the supplied password.
     * @param username account username
     * @param password raw password; it is not trimmed
     * @return a new user containing a salted password hash
     */
    public User create(String username, String password) {
        return new User(username, PasswordHasher.hash(password));
    }
}
