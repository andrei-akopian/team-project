package app;

import MatchHistory.data_access.JsonMatchHistoryDAO;
import MatchHistory.interface_adapters.view_history.ViewHistoryController;
import MatchHistory.interface_adapters.view_history.ViewHistoryPresenter;
import MatchHistory.interface_adapters.view_history.ViewHistoryViewModel;
import MatchHistory.use_cases.MatchHistoryDataAccessInterface;
import MatchHistory.use_cases.view_history.ViewHistoryInteractor;
import MatchHistory.view.MatchHistoryView;
import interface_adapter.login.LoginViewModel;
import MatchHistory.interface_adapters.replay.ReplayFactory;

public class MatchHistoryViewFactory {

    public static MatchHistoryView create(LoginViewModel loginViewModel) {
        return create(loginViewModel, new JsonMatchHistoryDAO());
    }

    public static MatchHistoryView create(LoginViewModel loginViewModel,
                                          MatchHistoryDataAccessInterface dataAccess) {
        ViewHistoryViewModel viewModel = new ViewHistoryViewModel();
        MatchHistoryView view = new MatchHistoryView(viewModel, loginViewModel);
        ViewHistoryPresenter presenter = new ViewHistoryPresenter(viewModel);
        ViewHistoryInteractor interactor = new ViewHistoryInteractor(dataAccess, presenter);
        view.setController(new ViewHistoryController(interactor));
        view.setReplayHandler(matchNum -> {
            String username = loginViewModel.getState().getUsername();
            ReplayFactory.create(username, matchNum).start();
        });
        return view;
    }
}
