package MatchHistory.interface_adapters.view_history;

import java.util.ArrayList;
import java.util.List;

public class ViewHistoryViewModel {
    private ViewHistoryState state = new ViewHistoryState();
    private final List<ViewHistoryViewModelListener> listeners = new ArrayList<>();

    public ViewHistoryState getState() {
        return state;
    }

    public void setState(ViewHistoryState state) {
        this.state = state;
    }

    public void addListener(ViewHistoryViewModelListener listener) {
        listeners.add(listener);
    }

    public void fireStateChanged() {
        for (ViewHistoryViewModelListener listener : listeners) {
            listener.onViewHistoryStateChanged(state);
        }
    }
}
