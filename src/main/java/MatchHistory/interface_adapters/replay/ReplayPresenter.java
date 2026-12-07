package MatchHistory.interface_adapters.replay;

import MatchHistory.use_cases.replay.ReplayOutputBoundary;
import MatchHistory.use_cases.replay.ReplayOutputData;

public class ReplayPresenter implements ReplayOutputBoundary {
    private final ReplayViewModel viewModel;

    public ReplayPresenter(ReplayViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(ReplayOutputData outputData) {
        ReplayState state = viewModel.getState();
        state.setMatchNum(outputData.matchNum());
        state.setMoves(outputData.movesShown());
        state.setStep(outputData.step());
        state.setTotalMoves(outputData.totalSteps());
        state.setError("");
        viewModel.fireStateChanged();
    }

    @Override
    public void prepareFailView(String error) {
        ReplayState state = viewModel.getState();
        state.setError(error);
        viewModel.fireStateChanged();
    }
}
