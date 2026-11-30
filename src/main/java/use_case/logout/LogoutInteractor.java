package use_case.logout;

import use_case.login.LoginUserDataAccessInterface;

/** Clears the same in-memory account session that the login use case sets. */
public class LogoutInteractor implements LogoutInputBoundary {
    private final LoginUserDataAccessInterface accountSession;
    private final LogoutOutputBoundary presenter;

    /**
     * Creates the logout use case with the current account session.
     * @param accountSession repository that holds the logged-in username
     * @param presenter receiver of the logout result
     */
    public LogoutInteractor(LoginUserDataAccessInterface accountSession, LogoutOutputBoundary presenter) {
        this.accountSession = accountSession;
        this.presenter = presenter;
    }

    /** {@inheritDoc} */
    @Override
    public void execute() {
        accountSession.setCurrentUsername(null);
        presenter.prepareSuccessView();
    }
}
