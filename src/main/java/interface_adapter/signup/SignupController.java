package interface_adapter.signup;

import use_case.signup.SignupInputBoundary;
import use_case.signup.SignupInputData;

/** Converts signup form values into a request for the input boundary. */
public class SignupController {
    private final SignupInputBoundary interactor;

    /**
     * Connects signup form submissions to the supplied input boundary.
     * @param interactor use case input boundary
     */
    public SignupController(SignupInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Validates and executes the signup request, reporting the result through the output boundary.
     * @param username account username
     * @param password raw password; it is not trimmed
     * @param repeatPassword confirmation of the raw password
     */
    public void execute(String username, String password, String repeatPassword) {
        interactor.execute(new SignupInputData(username, password, repeatPassword));
    }
}
