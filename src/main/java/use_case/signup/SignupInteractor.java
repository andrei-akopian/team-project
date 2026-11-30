package use_case.signup;

import entity.User;
import entity.UserFactory;

/** Validates signup input and saves a new account through the repository. */
public class SignupInteractor implements SignupInputBoundary {
    private final SignupUserDataAccessInterface userDataAccess;
    private final SignupOutputBoundary presenter;
    private final UserFactory userFactory;

    /**
     * Creates a signup use case with an injected repository, output boundary, and user factory.
     * @param userDataAccess repository used by this use case
     * @param presenter receiver of use case results
     * @param userFactory factory that creates users with hashed passwords
     */
    public SignupInteractor(SignupUserDataAccessInterface userDataAccess,
        SignupOutputBoundary presenter, UserFactory userFactory) {
        this.userDataAccess = userDataAccess;
        this.presenter = presenter;
        this.userFactory = userFactory;
    }

    /** {@inheritDoc} */
    @Override
    public void execute(SignupInputData data) {
        String username = data.getUsername() == null ? "" : data.getUsername().trim();
        String password = data.getPassword();
        if (username.isEmpty() || password == null || password.trim().isEmpty()) {
            presenter.prepareFailView("Enter a username and password.");
            return;
        }
        if (!password.equals(data.getRepeatPassword())) {
            presenter.prepareFailView("Passwords do not match.");
            return;
        }

        try {
            if (userDataAccess.existsByName(username)) {
                presenter.prepareFailView("Username is already taken.");
                return;
            }
            User user = userFactory.create(username, password);
            userDataAccess.save(user);
        }
        catch (IllegalStateException e) {
            presenter.prepareFailView("Unable to create the account. Please try again.");
            return;
        }
        presenter.prepareSuccessView(new SignupOutputData(username));
    }
}
