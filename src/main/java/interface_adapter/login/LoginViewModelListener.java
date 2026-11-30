package interface_adapter.login;

/** Receives updates to the login display state. */
public interface LoginViewModelListener {
    /**
     * Updates the login form after a state-change notification.
     * @param state new display state
     */
    void onLoginStateChanged(LoginState state);
}
