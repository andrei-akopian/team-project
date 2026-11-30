package interface_adapter.login;

import java.util.ArrayList;
import java.util.List;

/** Stores login display state and notifies registered listeners. */
public class LoginViewModel {
    private LoginState state = new LoginState();
    private final List<LoginViewModelListener> listeners = new ArrayList<>();

    /**
     * Returns the current display state.
     * @return the current mutable display state
     */
    public LoginState getState() {
        return state;
    }

    /**
     * Replaces the display state; call fireStateChanged to notify listeners.
     * @param state new display state
     */
    public void setState(LoginState state) {
        this.state = state;
    }

    /**
     * Registers a listener for subsequent state-change notifications.
     * @param listener non-null listener to register
     */
    public void addListener(LoginViewModelListener listener) {
        listeners.add(listener);
    }

    /**
     * Notifies each registered listener using the current display state.
     */
    public void fireStateChanged() {
        for (LoginViewModelListener listener : listeners) {
            listener.onLoginStateChanged(state);
        }
    }
}
