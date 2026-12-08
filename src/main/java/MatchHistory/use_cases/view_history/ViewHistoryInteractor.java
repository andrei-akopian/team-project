package MatchHistory.use_cases.view_history;

import MatchHistory.entities.Match;
import MatchHistory.use_cases.MatchHistoryDataAccessInterface;
import java.util.List;

public class ViewHistoryInteractor implements ViewHistoryInputBoundary {
    private final MatchHistoryDataAccessInterface dataAccess;
    private final ViewHistoryOutputBoundary presenter;

    public ViewHistoryInteractor(MatchHistoryDataAccessInterface dataAccess,
                                 ViewHistoryOutputBoundary presenter) {
        this.dataAccess = dataAccess;
        this.presenter = presenter;
    }

    @Override
    public void execute(ViewHistoryInputData inputData) {
        List<Match> matches = dataAccess.getMatches(inputData.username());
        // An empty list is the "no games played" extension: the view shows nothing.
        List<ViewHistoryOutputData.MatchSummary> summaries = matches.stream()
                .map(m -> new ViewHistoryOutputData.MatchSummary(
                        m.getMatchNum(), m.getGameMode(), m.getResult(),
                        m.getPlayer1(), m.getPlayer2(), m.getMoves().size()))
                .toList();
        presenter.prepareSuccessView(new ViewHistoryOutputData(summaries));
    }
}
