package account;

import Menus.LoginView;
import app.AccountViewFactory;
import data_access.InMemoryUserDataAccessObject;
import entity.User;
import entity.UserFactory;
import interface_adapter.login.LoginViewModel;
import interface_adapter.signup.SignupViewModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests account form interactions on Swing's event dispatch thread. */
public class AccountLoginViewTest {
    private LoginView view;
    private InMemoryUserDataAccessObject users;
    private String destination;

    @BeforeEach
    void setUp() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            view = new LoginView(new LoginViewModel(), new SignupViewModel());
            users = new InMemoryUserDataAccessObject();
            AccountViewFactory.configure(view, users, users, name -> {
                destination = name;
            });
        });
    }

    /** Constructing a view does not wire use cases or enable submission. */
    @Test
    void testConstructorLeavesAssemblyToCaller() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            LoginView unconfigured = new LoginView(new LoginViewModel(), new SignupViewModel());
            assertFalse(((JButton) AccountTestSupport.find(unconfigured, "loginButton")).isEnabled());
            assertFalse(((JButton) AccountTestSupport.find(unconfigured, "signupButton")).isEnabled());
        });
    }

    /** Users can move between login and signup without opening another window. */
    @Test
    void testFormsSwitchInBothDirections() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            assertTrue(AccountTestSupport.find(view, "loginForm").isVisible());
            button("openSignup").doClick();
            assertTrue(AccountTestSupport.find(view, "signupForm").isVisible());
            button("openLogin").doClick();
            assertTrue(AccountTestSupport.find(view, "loginForm").isVisible());
        });
    }

    /** A mismatched confirmation leaves the signup form open with an error. */
    @Test
    void testSignupDisplaysValidationError() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            button("openSignup").doClick();
            fillSignup("secret", "different");
            button("signupButton").doClick();
            assertTrue(message("signupMessage").contains("do not match"));
            assertTrue(AccountTestSupport.find(view, "signupForm").isVisible());
            assertFalse(users.existsByName("Jean"));
        });
    }

    /** A successful signup returns to login and clears password fields. */
    @Test
    void testSignupReturnsToLogin() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            button("openSignup").doClick();
            fillSignup("secret", "secret");
            button("signupButton").doClick();
            assertTrue(AccountTestSupport.find(view, "loginForm").isVisible());
            assertEquals("Jean", field("loginUsername").getText());
            assertTrue(message("loginMessage").contains("Account created"));
            assertEquals(0, ((JPasswordField) field("signupPassword")).getPassword().length);
            assertNull(destination);
        });
    }

    /** Incorrect passwords display an error without navigating. */
    @Test
    void testLoginDisplaysCredentialError() throws Exception {
        users.save(new UserFactory().create("Jean", "secret"));
        SwingUtilities.invokeAndWait(() -> {
            field("loginUsername").setText("Jean");
            field("loginPassword").setText("wrong");
            button("loginButton").doClick();
            assertTrue(message("loginMessage").contains("Incorrect"));
            assertNull(destination);
        });
    }

    /** The login button runs the configured use case and requests the menu. */
    @Test
    void testLoginNavigatesAfterSuccess() throws Exception {
        users.save(new UserFactory().create("Jean", "secret"));
        SwingUtilities.invokeAndWait(() -> {
            field("loginUsername").setText("Jean");
            field("loginPassword").setText("secret");
            button("loginButton").doClick();
            assertEquals("PLAYMENUVIEW", destination);
            assertEquals("Jean", users.getCurrentUsername());
            assertEquals(0, ((JPasswordField) field("loginPassword")).getPassword().length);
        });
    }

    /** Logout clears the session and unlocks both forms so a second account can log in. */
    @Test
    void testLogoutAllowsAnotherAccountToLogIn() throws Exception {
        users.save(new UserFactory().create("Jean", "secret"));
        users.save(new UserFactory().create("Alex", "another password"));
        SwingUtilities.invokeAndWait(() -> {
            field("loginUsername").setText("Jean");
            field("loginPassword").setText("secret");
            button("loginButton").doClick();
            assertEquals("Jean", users.getCurrentUsername());
            assertEquals("Signed in as Jean", message("signedInUsername"));
            assertTrue(AccountTestSupport.find(view, "accountPanel").isVisible());
            assertFalse(button("loginButton").isEnabled());
            assertFalse(button("signupButton").isEnabled());

            button("logoutButton").doClick();
            assertNull(users.getCurrentUsername());
            assertTrue(users.existsByName("Jean"));
            assertEquals("LOGINVIEW", destination);
            assertTrue(AccountTestSupport.find(view, "loginForm").isVisible());
            assertFalse(button("logoutButton").isEnabled());
            assertTrue(button("loginButton").isEnabled());
            assertTrue(button("signupButton").isEnabled());
            assertEquals("", field("loginUsername").getText());
            assertEquals(0, ((JPasswordField) field("loginPassword")).getPassword().length);

            field("loginUsername").setText("Alex");
            field("loginPassword").setText("another password");
            button("loginButton").doClick();
            assertEquals("Alex", users.getCurrentUsername());
            assertEquals("Signed in as Alex", message("signedInUsername"));
            assertEquals("PLAYMENUVIEW", destination);
        });
    }

    /** A failed repository request leaves the login form available for retry. */
    @Test
    void testLoginCanRetryAfterRepositoryFailure() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            InMemoryUserDataAccessObject unavailable = new InMemoryUserDataAccessObject() {
                @Override
                public User get(String username) {
                    throw new IllegalStateException("Repository unavailable.");
                }
            };
            AccountViewFactory.configure(view, unavailable, unavailable, name -> {
                destination = name;
            });
            field("loginUsername").setText("Jean");
            field("loginPassword").setText("secret");
            button("loginButton").doClick();
            assertTrue(button("loginButton").isEnabled());
            assertTrue(message("loginMessage").contains("Unable to log in"));
            assertNull(destination);
        });
    }

    private void fillSignup(String password, String confirmation) {
        field("signupUsername").setText("Jean");
        field("signupPassword").setText(password);
        field("repeatPassword").setText(confirmation);
    }

    private JTextField field(String name) {
        return (JTextField) AccountTestSupport.find(view, name);
    }

    private JButton button(String name) {
        return (JButton) AccountTestSupport.find(view, name);
    }

    private String message(String name) {
        return ((JLabel) AccountTestSupport.find(view, name)).getText();
    }
}
