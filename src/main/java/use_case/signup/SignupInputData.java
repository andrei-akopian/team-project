package use_case.signup;

/** Raw username, password, and confirmation supplied for signup. */
public class SignupInputData {
    private final String username;
    private final String password;
    private final String repeatPassword;

    /**
     * Stores the raw form values for a signup request.
     * @param username account username
     * @param password raw password; it is not trimmed
     * @param repeatPassword confirmation of the raw password
     */
    public SignupInputData(String username, String password, String repeatPassword) {
        this.username = username;
        this.password = password;
        this.repeatPassword = repeatPassword;
    }

    /**
     * Returns the account username.
     * @return the account username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Returns the password supplied in the request.
     * @return the raw password from the request
     */
    public String getPassword() {
        return password;
    }

    /**
     * Returns the password confirmation supplied in the request.
     * @return the raw confirmation from the request
     */
    public String getRepeatPassword() {
        return repeatPassword;
    }
}
