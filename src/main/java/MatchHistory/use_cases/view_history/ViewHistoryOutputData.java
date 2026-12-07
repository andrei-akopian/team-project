package MatchHistory.use_cases.view_history;

import java.util.List;

public record ViewHistoryOutputData(List<MatchSummary> matches) {
    public record MatchSummary(String matchNum, String gameMode, String result,
                               String player1, String player2, int moveCount) { }
}
