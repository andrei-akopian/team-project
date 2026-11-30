package use_case.signup;

/** Receives successful signup results or user-facing error messages. */
public interface SignupOutputBoundary {
    /**
     * Presents the successful use case result.
     * @param data request or result data
     */
    void prepareSuccessView(SignupOutputData data);
    /**
     * Presents a user-facing failure message.
     * @param error message to display to the user
     */
    void prepareFailView(String error);
}
