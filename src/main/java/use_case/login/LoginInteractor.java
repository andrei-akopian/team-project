package use_case.login;

import entity.PasswordHasher;
import entity.User;

/** Validates login input and credentials through the account repository. */
public class LoginInteractor implements LoginInputBoundary {
    private final LoginUserDataAccessInterface userDataAccess;
    private final LoginOutputBoundary presenter;

    /**
     * Creates a login use case with an injected repository and output boundary.
     * @param userDataAccess repository used by this use case
     * @param presenter receiver of use case results
     */
    public LoginInteractor(LoginUserDataAccessInterface userDataAccess,
        LoginOutputBoundary presenter) {
        this.userDataAccess = userDataAccess;
        this.presenter = presenter;
    }

    /** {@inheritDoc} */
    @Override
    public void execute(LoginInputData data) {
        String username = data.getUsername() == null ? "" : data.getUsername().trim();
        String password = data.getPassword();
        if (username.isEmpty() || password == null || password.trim().isEmpty()) {
            presenter.prepareFailView("Enter a username and password.");
            return;
        }

        try {
            User user = userDataAccess.get(username);
            if (user == null || !PasswordHasher.verify(password, user.getPasswordHash())) {
                presenter.prepareFailView("Incorrect username or password.");
                return;
            }
            userDataAccess.setCurrentUsername(username);
        }
        catch (IllegalStateException e) {
            presenter.prepareFailView("Unable to log in. Please try again.");
            return;
        }
        presenter.prepareSuccessView(new LoginOutputData(username));
    }
}
