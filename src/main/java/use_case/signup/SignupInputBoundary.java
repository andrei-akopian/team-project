package use_case.signup;

/** Accepts requests to create an account. */
public interface SignupInputBoundary {
    /**
     * Validates and executes the signup request, reporting the result through the output boundary.
     * @param data request or result data
     */
    void execute(SignupInputData data);
}
