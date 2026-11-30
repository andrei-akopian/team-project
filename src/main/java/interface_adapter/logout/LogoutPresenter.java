package interface_adapter.logout;

import interface_adapter.login.LoginState;
import interface_adapter.login.LoginViewModel;
import interface_adapter.navigation.ViewNavigator;
import interface_adapter.signup.SignupState;
import interface_adapter.signup.SignupViewModel;
import use_case.logout.LogoutOutputBoundary;

/** Clears the displayed account and returns to the login form. */
public class LogoutPresenter implements LogoutOutputBoundary {
    private final LoginViewModel loginViewModel;
    private final SignupViewModel signupViewModel;
    private final ViewNavigator navigator;

    /**
     * Connects logout results to both form states and navigation.
     * @param loginViewModel login form state to reset
     * @param signupViewModel signup form state to reset
     * @param navigator navigation interface for returning to login
     */
    public LogoutPresenter(LoginViewModel loginViewModel, SignupViewModel signupViewModel,
        ViewNavigator navigator) {
        this.loginViewModel = loginViewModel;
        this.signupViewModel = signupViewModel;
        this.navigator = navigator;
    }

    /** {@inheritDoc} */
    @Override
    public void prepareSuccessView() {
        signupViewModel.setState(new SignupState());
        signupViewModel.fireStateChanged();
        loginViewModel.setState(new LoginState());
        loginViewModel.fireStateChanged();
        navigator.showView("LOGINVIEW");
    }
}
