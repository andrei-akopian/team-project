package use_case.signup;

import data_access.InMemoryUserDataAccessObject;
import entity.PasswordHasher;
import entity.User;
import entity.UserFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests signup rules independently of Swing and the real presenter. */
public class AccountSignupInteractorTest {
    private InMemoryUserDataAccessObject users;
    private RecordingPresenter presenter;
    private SignupInteractor interactor;

    @BeforeEach
    void setUp() {
        users = new InMemoryUserDataAccessObject();
        presenter = new RecordingPresenter();
        interactor = new SignupInteractor(users, presenter, new UserFactory());
    }

    /** A valid signup saves a hash and returns the trimmed username. */
    @Test
    void testExecuteCreatesAccount() {
        interactor.execute(new SignupInputData(" Jean ", " secret ", " secret "));
        assertNull(presenter.error);
        assertEquals("Jean", presenter.output.getUsername());
        assertTrue(users.existsByName("Jean"));
        assertNull(users.getCurrentUsername());
        assertNotEquals(" secret ", users.get("Jean").getPasswordHash());
        assertTrue(PasswordHasher.verify(" secret ", users.get("Jean").getPasswordHash()));
        assertFalse(PasswordHasher.verify("secret", users.get("Jean").getPasswordHash()));
    }

    /** A duplicate signup cannot replace the original account. */
    @Test
    void testExecuteRejectsDuplicateUsername() {
        User original = new UserFactory().create("Jean", "original");
        users.save(original);
        interactor.execute(new SignupInputData("Jean", "new", "new"));
        assertEquals("Username is already taken.", presenter.error);
        assertNull(presenter.output);
        assertSame(original, users.get("Jean"));
    }

    /** Empty and whitespace-only usernames are invalid. */
    @Test
    void testExecuteRejectsBlankUsername() {
        assertRejected(new SignupInputData("   ", "secret", "secret"));
        assertFalse(users.existsByName(""));
    }

    /** A missing username must produce a normal validation failure. */
    @Test
    void testExecuteRejectsNullUsername() {
        assertRejected(new SignupInputData(null, "secret", "secret"));
    }

    /** Blank passwords must not create an account. */
    @Test
    void testExecuteRejectsBlankPassword() {
        assertRejected(new SignupInputData("Jean", "   ", "   "));
    }

    /** A missing password must not cause a null-pointer exception. */
    @Test
    void testExecuteRejectsNullPassword() {
        assertRejected(new SignupInputData("Jean", null, null));
    }

    /** Password confirmation must match exactly. */
    @Test
    void testExecuteRejectsDifferentPasswords() {
        assertRejected(new SignupInputData("Jean", "secret", "different"));
        assertEquals("Passwords do not match.", presenter.error);
    }

    /** A missing confirmation is treated as a mismatch. */
    @Test
    void testExecuteRejectsMissingConfirmation() {
        assertRejected(new SignupInputData("Jean", "secret", null));
    }

    /** A failed save must not report a successful signup. */
    @Test
    void testExecuteReportsStorageFailure() {
        InMemoryUserDataAccessObject brokenUsers = new InMemoryUserDataAccessObject() {
            @Override
            public void save(User user) {
                throw new IllegalStateException("Storage unavailable.");
            }
        };
        SignupInteractor broken = new SignupInteractor(brokenUsers, presenter, new UserFactory());
        broken.execute(new SignupInputData("Jean", "secret", "secret"));
        assertNotNull(presenter.error);
        assertNull(presenter.output);
        assertFalse(brokenUsers.existsByName("Jean"));
    }

    private void assertRejected(SignupInputData data) {
        interactor.execute(data);
        assertNotNull(presenter.error);
        assertNull(presenter.output);
        assertFalse(users.existsByName("Jean"));
    }

    private static class RecordingPresenter implements SignupOutputBoundary {
        private SignupOutputData output;
        private String error;

        @Override
        public void prepareSuccessView(SignupOutputData data) {
            output = data;
        }

        @Override
        public void prepareFailView(String message) {
            error = message;
        }
    }
}
