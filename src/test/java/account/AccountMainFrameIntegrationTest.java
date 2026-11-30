package account;

import Menus.LoginView;
import Menus.MainFrame;
import data_access.ApiUserDataAccessObject;
import entity.PasswordHasher;
import entity.UserFactory;
import java.awt.Component;
import java.awt.Container;
import java.awt.Window;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Runs real window tests against a local API with -Djava.awt.headless=false. */
@EnabledIfSystemProperty(named = "java.awt.headless", matches = "false")
public class AccountMainFrameIntegrationTest {
    private AccountApiTestServer api;
    private MainFrame frame;

    @BeforeEach
    void startServer() throws Exception {
        api = new AccountApiTestServer();
    }

    @AfterEach
    void closeWindow() throws Exception {
        api.close();
        SwingUtilities.invokeAndWait(() -> {
            if (frame != null) {
                frame.dispose();
            }
        });
    }

    /** API signup, login, and menu return work in the application window. */
    @Test
    void testSignupLoginAndMenuRoundTrip() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            frame = new MainFrame(api.baseUri());
            frame.setVisible(true);
            LoginView view = findLoginView(frame.getContentPane());
            assertNotNull(view);
            ((JButton) AccountTestSupport.find(view, "openSignup")).doClick();
            field(view, "signupUsername").setText("Jean");
            field(view, "signupPassword").setText("secret");
            field(view, "repeatPassword").setText("secret");
            ((JButton) AccountTestSupport.find(view, "signupButton")).doClick();
            assertTrue(PasswordHasher.verify("secret", api.getSavedHash("Jean")));
            assertTrue(AccountTestSupport.find(view, "loginForm").isVisible());
            assertEquals("Jean", field(view, "loginUsername").getText());
            login(view);
            assertFalse(view.isVisible());
            AccountTestSupport.findButton(frame.getContentPane(), "Login View").doClick();
            assertTrue(view.isVisible());
            AccountTestSupport.findButton(frame.getContentPane(), "Play Menu View").doClick();
            assertFalse(view.isVisible());
            AccountTestSupport.findButton(frame.getContentPane(), "Login View").doClick();
            assertTrue(view.isVisible());
            int frames = 0;
            for (Window window : Window.getWindows()) {
                if (window instanceof JFrame && window.isDisplayable()) {
                    frames++;
                }
            }
            assertEquals(1, frames);
        });
    }

    /** A saved account can log in, return to the account panel, and log out. */
    @Test
    void testLoginLoadsSavedAccountAndCanLogOut() throws Exception {
        ApiUserDataAccessObject users = new ApiUserDataAccessObject(api.baseUri());
        users.save(new UserFactory().create("Jean", "secret"));
        SwingUtilities.invokeAndWait(() -> {
            frame = new MainFrame(api.baseUri());
            frame.setVisible(true);
            LoginView view = findLoginView(frame.getContentPane());
            login(view);
            assertFalse(view.isVisible());
            AccountTestSupport.findButton(frame.getContentPane(), "Login View").doClick();
            assertTrue(view.isVisible());
            assertTrue(AccountTestSupport.find(view, "accountPanel").isVisible());
            assertFalse(AccountTestSupport.find(view, "loginForm").isVisible());
            ((JButton) AccountTestSupport.find(view, "logoutButton")).doClick();
            assertTrue(view.isVisible());
            assertTrue(AccountTestSupport.find(view, "loginForm").isVisible());
            assertFalse(AccountTestSupport.find(view, "accountPanel").isVisible());
        });
        assertTrue(users.existsByName("Jean"));
    }

    private static void login(LoginView view) {
        field(view, "loginUsername").setText("Jean");
        field(view, "loginPassword").setText("secret");
        ((JButton) AccountTestSupport.find(view, "loginButton")).doClick();
    }

    private static JTextField field(LoginView view, String name) {
        return (JTextField) AccountTestSupport.find(view, name);
    }

    private static LoginView findLoginView(Container parent) {
        for (Component child : parent.getComponents()) {
            if (child instanceof LoginView) {
                return (LoginView) child;
            }
            if (child instanceof Container) {
                LoginView result = findLoginView((Container) child);
                if (result != null) {
                    return result;
                }
            }
        }
        return null;
    }
}
