package MatchHistory.interface_adapters.replay;

import MatchHistory.use_cases.replay.ReplayInputBoundary;
import MatchHistory.use_cases.replay.ReplayInputData;

public class ReplayController {
    private final ReplayInputBoundary interactor;

    public ReplayController(ReplayInputBoundary interactor) {
        this.interactor = interactor;
    }

    public void execute(String username, String matchNum, int step) {
        interactor.execute(new ReplayInputData(username, matchNum, step));
    }
}