package MatchHistory.interface_adapters.replay;

import MatchHistory.data_access.JsonMatchHistoryDAO;
import MatchHistory.use_cases.replay.ReplayInteractor;

public class ReplayFactory {
    public static ReplayView create(String username, String matchNum) {
        ReplayViewModel viewModel = new ReplayViewModel();
        ReplayPresenter presenter = new ReplayPresenter(viewModel);
        ReplayInteractor interactor = new ReplayInteractor(new JsonMatchHistoryDAO(), presenter);
        ReplayController controller = new ReplayController(interactor);
        return new ReplayView(viewModel, controller, username, matchNum);
    }
}