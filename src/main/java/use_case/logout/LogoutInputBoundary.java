package use_case.logout;

/** Accepts a request to end the current account session. */
public interface LogoutInputBoundary {
    /** Ends the current session. */
    void execute();
}
