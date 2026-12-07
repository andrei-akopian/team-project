package MatchHistory.use_cases.replay;

public interface ReplayOutputBoundary {
    void prepareSuccessView(ReplayOutputData outputData);
    void prepareFailView(String error);
}