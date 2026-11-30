package interface_adapter.login;

import interface_adapter.navigation.ViewNavigator;
import use_case.login.LoginOutputBoundary;
import use_case.login.LoginOutputData;

/** Updates login display state and requests the menu after successful login. */
public class LoginPresenter implements LoginOutputBoundary {
    private final LoginViewModel viewModel;
    private final ViewNavigator navigator;

    /**
     * Connects login results to display state and menu navigation.
     * @param viewModel display state to update
     * @param navigator navigation interface used after login
     */
    public LoginPresenter(LoginViewModel viewModel, ViewNavigator navigator) {
        this.viewModel = viewModel;
        this.navigator = navigator;
    }

    /** {@inheritDoc} */
    @Override
    public void prepareSuccessView(LoginOutputData data) {
        LoginState state = viewModel.getState();
        state.setUsername(data.getUsername());
        state.setError("");
        state.setLoggedIn(true);
        viewModel.fireStateChanged();
        navigator.showView("PLAYMENUVIEW");
    }

    /** {@inheritDoc} */
    @Override
    public void prepareFailView(String error) {
        viewModel.getState().setError(error);
        viewModel.fireStateChanged();
    }
}
