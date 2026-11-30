package use_case.logout;

/** Presents the result of ending the account session. */
public interface LogoutOutputBoundary {

    /** Presents the account page after logout. */
    void prepareSuccessView();
}
