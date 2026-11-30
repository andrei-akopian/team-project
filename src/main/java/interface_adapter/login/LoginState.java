package interface_adapter.login;

/** Username, login status, and error message displayed by the account panel. */
public class LoginState {
    private String username = "";
    private String error = "";
    private boolean loggedIn;

    /**
     * Returns whether the account panel displays a signed-in user.
     * @return true after successful login until logout
     */
    public boolean isLoggedIn() {
        return loggedIn;
    }

    /**
     * Sets the login status displayed by the account panel.
     * @param loggedIn whether a user is logged in
     */
    public void setLoggedIn(boolean loggedIn) {
        this.loggedIn = loggedIn;
    }

    /**
     * Returns the account username.
     * @return the account username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Sets the username displayed by this form.
     * @param username account username
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Returns the message currently displayed for an error.
     * @return the current error message, or an empty string
     */
    public String getError() {
        return error;
    }

    /**
     * Sets the user-facing error message; an empty string clears it.
     * @param error message to display to the user
     */
    public void setError(String error) {
        this.error = error;
    }
}
