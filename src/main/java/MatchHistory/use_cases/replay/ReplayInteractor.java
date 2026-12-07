package MatchHistory.use_cases.replay;

import MatchHistory.entities.Match;
import MatchHistory.use_cases.MatchHistoryDataAccessInterface;

public class ReplayInteractor implements ReplayInputBoundary {
    private final MatchHistoryDataAccessInterface dataAccess;
    private final ReplayOutputBoundary presenter;

    public ReplayInteractor(MatchHistoryDataAccessInterface dataAccess,
                            ReplayOutputBoundary presenter) {
        this.dataAccess = dataAccess;
        this.presenter = presenter;
    }

    @Override
    public void execute(ReplayInputData inputData) {
        Match match = dataAccess.getMatch(inputData.username(), inputData.matchNum());
        if (match == null) {
            presenter.prepareFailView("Match not found.");
            return;
        }
        int total = match.getMoves().size();
        int step = Math.max(0, Math.min(inputData.step(), total));
        presenter.prepareSuccessView(new ReplayOutputData(
                match.getMatchNum(), match.getMoves().subList(0, step), step, total));
    }
}