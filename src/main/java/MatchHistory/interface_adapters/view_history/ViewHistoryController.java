package MatchHistory.interface_adapters.view_history;

import MatchHistory.use_cases.view_history.ViewHistoryInputBoundary;
import MatchHistory.use_cases.view_history.ViewHistoryInputData;

public class ViewHistoryController {
    private final ViewHistoryInputBoundary interactor;

    public ViewHistoryController(ViewHistoryInputBoundary interactor) {
        this.interactor = interactor;
    }

    public void execute(String username) {
        interactor.execute(new ViewHistoryInputData(username));
    }
}
