package use_case.login;

import data_access.InMemoryUserDataAccessObject;
import entity.User;
import entity.UserFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

/** Tests credential validation without a Swing view or real presenter. */
public class AccountLoginInteractorTest {
    private static User registeredUser;
    private InMemoryUserDataAccessObject users;
    private RecordingPresenter presenter;
    private LoginInteractor interactor;

    @BeforeAll
    static void createRegisteredUser() {
        registeredUser = new UserFactory().create("Jean", "secret");
    }

    @BeforeEach
    void setUp() {
        users = new InMemoryUserDataAccessObject();
        users.save(registeredUser);
        presenter = new RecordingPresenter();
        interactor = new LoginInteractor(users, presenter);
    }

    /** Correct credentials return the user and establish the current login. */
    @Test
    void testExecuteLogsInWithTrimmedUsername() {
        interactor.execute(new LoginInputData(" Jean ", "secret"));
        assertNull(presenter.error);
        assertEquals("Jean", presenter.output.getUsername());
        assertEquals("Jean", users.getCurrentUsername());
    }

    /** An unknown account must not establish a login. */
    @Test
    void testExecuteRejectsUnknownUser() {
        assertRejected(new LoginInputData("missing", "secret"));
    }

    /** Incorrect passwords must not establish a login. */
    @Test
    void testExecuteRejectsWrongPassword() {
        assertRejected(new LoginInputData("Jean", "wrong"));
    }

    /** A blank username is invalid. */
    @Test
    void testExecuteRejectsBlankUsername() {
        assertRejected(new LoginInputData("   ", "secret"));
    }

    /** A null username is reported through the output boundary. */
    @Test
    void testExecuteRejectsNullUsername() {
        assertRejected(new LoginInputData(null, "secret"));
    }

    /** A blank password is invalid. */
    @Test
    void testExecuteRejectsBlankPassword() {
        assertRejected(new LoginInputData("Jean", ""));
    }

    /** A null password is reported without throwing. */
    @Test
    void testExecuteRejectsNullPassword() {
        assertRejected(new LoginInputData("Jean", null));
    }

    /** Malformed stored credentials must never authenticate a user. */
    @Test
    void testExecuteRejectsMalformedStoredHash() {
        users.save(new User("invalid", "not-a-valid-hash"));
        assertRejected(new LoginInputData("invalid", "secret"));
    }

    /** An unavailable repository returns an error without logging in. */
    @Test
    void testExecuteReportsStorageFailure() {
        InMemoryUserDataAccessObject brokenUsers = new InMemoryUserDataAccessObject() {
            @Override
            public User get(String username) {
                throw new IllegalStateException("Storage unavailable.");
            }
        };
        new LoginInteractor(brokenUsers, presenter).execute(new LoginInputData("Jean", "secret"));
        assertNotNull(presenter.error);
        assertNull(presenter.output);
        assertNull(brokenUsers.getCurrentUsername());
    }

    private void assertRejected(LoginInputData data) {
        interactor.execute(data);
        assertNotNull(presenter.error);
        assertNull(presenter.output);
        assertNull(users.getCurrentUsername());
    }

    private static class RecordingPresenter implements LoginOutputBoundary {
        private LoginOutputData output;
        private String error;

        @Override
        public void prepareSuccessView(LoginOutputData data) {
            output = data;
        }

        @Override
        public void prepareFailView(String message) {
            error = message;
        }
    }
}
