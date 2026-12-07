package MatchHistory.interface_adapters.view_history;

import MatchHistory.use_cases.view_history.ViewHistoryOutputData.MatchSummary;
import java.util.ArrayList;
import java.util.List;

public class ViewHistoryState {
    private List<MatchSummary> matches = new ArrayList<>();
    private String error = "";

    public List<MatchSummary> getMatches() {
        return matches;
    }

    public void setMatches(List<MatchSummary> matches) {
        this.matches = new ArrayList<>(matches);
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }
}
