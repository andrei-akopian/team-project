package MatchHistory.interface_adapters.view_history;

import MatchHistory.use_cases.view_history.ViewHistoryOutputBoundary;
import MatchHistory.use_cases.view_history.ViewHistoryOutputData;

public class ViewHistoryPresenter implements ViewHistoryOutputBoundary {
    private final ViewHistoryViewModel viewModel;

    public ViewHistoryPresenter(ViewHistoryViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(ViewHistoryOutputData data) {
        ViewHistoryState state = viewModel.getState();
        state.setMatches(data.matches());
        state.setError("");
        viewModel.fireStateChanged();
    }
}
