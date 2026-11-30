package use_case.login;

/** The username returned after a successful login. */
public class LoginOutputData {
    private final String username;

    /**
     * Stores the username returned by a successful login.
     * @param username account username
     */
    public LoginOutputData(String username) {
        this.username = username;
    }

    /**
     * Returns the account username.
     * @return the account username
     */
    public String getUsername() {
        return username;
    }
}
