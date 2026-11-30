package use_case.login;

/** Receives successful login results or user-facing error messages. */
public interface LoginOutputBoundary {
    /**
     * Presents the successful use case result.
     * @param data request or result data
     */
    void prepareSuccessView(LoginOutputData data);
    /**
     * Presents a user-facing failure message.
     * @param error message to display to the user
     */
    void prepareFailView(String error);
}
