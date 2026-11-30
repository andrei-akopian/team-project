package interface_adapter.signup;

import use_case.signup.SignupOutputBoundary;
import use_case.signup.SignupOutputData;

/** Updates signup display state after success or failure. */
public class SignupPresenter implements SignupOutputBoundary {
    private final SignupViewModel viewModel;

    /**
     * Connects signup results to the supplied display state.
     * @param viewModel display state to update
     */
    public SignupPresenter(SignupViewModel viewModel) {
        this.viewModel = viewModel;
    }

    /** {@inheritDoc} */
    @Override
    public void prepareSuccessView(SignupOutputData data) {
        SignupState state = viewModel.getState();
        state.setUsername(data.getUsername());
        state.setError("");
        state.setSignupSuccessful(true);
        viewModel.fireStateChanged();
    }

    /** {@inheritDoc} */
    @Override
    public void prepareFailView(String error) {
        SignupState state = viewModel.getState();
        state.setError(error);
        state.setSignupSuccessful(false);
        viewModel.fireStateChanged();
    }
}
