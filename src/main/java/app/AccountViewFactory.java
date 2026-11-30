package app;

import Menus.LoginView;
import Menus.MainFrameNavigator;
import data_access.ApiUserDataAccessObject;
import entity.UserFactory;
import interface_adapter.login.LoginController;
import interface_adapter.login.LoginPresenter;
import interface_adapter.logout.LogoutController;
import interface_adapter.logout.LogoutPresenter;
import interface_adapter.navigation.ViewNavigator;
import interface_adapter.signup.SignupController;
import interface_adapter.signup.SignupPresenter;
import java.net.URI;
import use_case.login.LoginInteractor;
import use_case.login.LoginUserDataAccessInterface;
import use_case.logout.LogoutInteractor;
import use_case.signup.SignupInteractor;
import use_case.signup.SignupUserDataAccessInterface;

/** Wires account use cases, presenters, controllers, and repositories outside the view. */
public class AccountViewFactory {
    /**
     * Connects the account panel to the API through one shared repository.
     * @param view account panel to configure or locate in its window
     * @param apiBase base address of the account API
     */
    public static void configure(LoginView view, URI apiBase) {
        ApiUserDataAccessObject users = new ApiUserDataAccessObject(apiBase);
        configure(view, users, users, new MainFrameNavigator(view));
    }

    /**
     * Connects the supplied repositories, use cases, presenters, and controllers to the panel.
     * @param view account panel to configure or locate in its window
     * @param loginUsers repository used for login and logout; normally the same object as signupUsers
     * @param signupUsers repository used for signup; normally the same object as loginUsers
     * @param navigator navigation interface used after login
     */
    public static void configure(LoginView view,
        LoginUserDataAccessInterface loginUsers,
        SignupUserDataAccessInterface signupUsers,
        ViewNavigator navigator) {
        LoginPresenter loginPresenter = new LoginPresenter(view.getLoginViewModel(), navigator);
        SignupPresenter signupPresenter = new SignupPresenter(view.getSignupViewModel());
        LogoutPresenter logoutPresenter = new LogoutPresenter(view.getLoginViewModel(),
            view.getSignupViewModel(), navigator);
        LoginInteractor loginInteractor = new LoginInteractor(loginUsers, loginPresenter);
        SignupInteractor signupInteractor = new SignupInteractor(
            signupUsers, signupPresenter, new UserFactory());
        LogoutInteractor logoutInteractor = new LogoutInteractor(loginUsers, logoutPresenter);
        view.setControllers(new LoginController(loginInteractor),
            new SignupController(signupInteractor), new LogoutController(logoutInteractor));
    }
}
