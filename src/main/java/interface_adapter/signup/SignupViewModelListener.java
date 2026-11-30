package interface_adapter.signup;

/** Receives updates to the signup display state. */
public interface SignupViewModelListener {
    /**
     * Updates the signup form after a state-change notification.
     * @param state new display state
     */
    void onSignupStateChanged(SignupState state);
}
