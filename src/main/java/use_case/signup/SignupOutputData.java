package use_case.signup;

/** The username returned after a successful signup. */
public class SignupOutputData {
    private final String username;

    /**
     * Stores the username returned by a successful signup.
     * @param username account username
     */
    public SignupOutputData(String username) {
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
