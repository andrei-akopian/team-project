package use_case.login;

/** Accepts requests to authenticate a user. */
public interface LoginInputBoundary {
    /**
     * Validates and executes the login request, reporting the result through the output boundary.
     * @param data request or result data
     */
    void execute(LoginInputData data);
}
