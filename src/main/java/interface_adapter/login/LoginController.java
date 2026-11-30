package interface_adapter.login;

import use_case.login.LoginInputBoundary;
import use_case.login.LoginInputData;

/** Converts login form values into a request for the input boundary. */
public class LoginController {
    private final LoginInputBoundary interactor;

    /**
     * Connects login form submissions to the supplied input boundary.
     * @param interactor use case input boundary
     */
    public LoginController(LoginInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Validates and executes the login request, reporting the result through the output boundary.
     * @param username account username
     * @param password raw password; it is not trimmed
     */
    public void execute(String username, String password) {
        interactor.execute(new LoginInputData(username, password));
    }
}
