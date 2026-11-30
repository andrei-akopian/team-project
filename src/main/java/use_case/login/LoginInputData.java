package use_case.login;

/** Raw username and password supplied for a login request. */
public class LoginInputData {
    private final String username;
    private final String password;

    /**
     * Stores the raw form values for a login request.
     * @param username account username
     * @param password raw password; it is not trimmed
     */
    public LoginInputData(String username, String password) {
        this.username = username;
        this.password = password;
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
}
