package interface_adapter.logout;

import use_case.logout.LogoutInputBoundary;

/** Sends logout requests from the view to the use case. */
public class LogoutController {
    private final LogoutInputBoundary interactor;

    /**
     * Connects the logout action to its use case.
     * @param interactor logout use case input boundary
     */
    public LogoutController(LogoutInputBoundary interactor) {
        this.interactor = interactor;
    }

    /** Runs the logout use case. */
    public void execute() {
        interactor.execute();
    }
}
