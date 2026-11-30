package interface_adapter.signup;

import java.util.ArrayList;
import java.util.List;

/** Stores signup display state and notifies registered listeners. */
public class SignupViewModel {
    private SignupState state = new SignupState();
    private final List<SignupViewModelListener> listeners = new ArrayList<>();

    /**
     * Returns the current display state.
     * @return the current mutable display state
     */
    public SignupState getState() {
        return state;
    }

    /**
     * Replaces the display state; call fireStateChanged to notify listeners.
     * @param state new display state
     */
    public void setState(SignupState state) {
        this.state = state;
    }

    /**
     * Registers a listener for subsequent state-change notifications.
     * @param listener non-null listener to register
     */
    public void addListener(SignupViewModelListener listener) {
        listeners.add(listener);
    }

    /**
     * Notifies each registered listener using the current display state.
     */
    public void fireStateChanged() {
        for (SignupViewModelListener listener : listeners) {
            listener.onSignupStateChanged(state);
        }
    }
}
