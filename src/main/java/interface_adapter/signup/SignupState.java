package interface_adapter.signup;

/** Username, error message, and success flag displayed by the signup form. */
public class SignupState {
    private String username = "";
    private String error = "";
    private boolean signupSuccessful;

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

    /**
     * Returns whether the latest signup succeeded.
     * @return true when the latest signup succeeded
     */
    public boolean isSignupSuccessful() {
        return signupSuccessful;
    }

    /**
     * Sets the result flag used to switch back to the login form.
     * @param signupSuccessful whether the latest signup succeeded
     */
    public void setSignupSuccessful(boolean signupSuccessful) {
        this.signupSuccessful = signupSuccessful;
    }
}
