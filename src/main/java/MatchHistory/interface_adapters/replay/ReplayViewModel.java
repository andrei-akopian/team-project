package MatchHistory.interface_adapters.replay;

import java.util.ArrayList;
import java.util.List;

public class ReplayViewModel {
    private ReplayState state = new ReplayState();
    private final List<ReplayViewModelListener> listeners = new ArrayList<>();

    public ReplayState getState() {
        return state;
    }

    public void setState(ReplayState state) {
        this.state = state;
    }

    public void addListener(ReplayViewModelListener listener) {
        listeners.add(listener);
    }

    public void fireStateChanged() {
        for (ReplayViewModelListener listener : listeners) {
            listener.onReplayStateChanged(state);
        }
    }
}