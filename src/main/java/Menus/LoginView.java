package Menus;

import interface_adapter.login.LoginController;
import interface_adapter.login.LoginState;
import interface_adapter.login.LoginViewModel;
import interface_adapter.login.LoginViewModelListener;
import interface_adapter.logout.LogoutController;
import interface_adapter.signup.SignupController;
import interface_adapter.signup.SignupState;
import interface_adapter.signup.SignupViewModel;
import interface_adapter.signup.SignupViewModelListener;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/** A single JPanel containing the login form, signup form, and signed-in account panel. */
public class LoginView extends JPanel
    implements LoginViewModelListener, SignupViewModelListener {
    private final LoginViewModel loginViewModel;
    private final SignupViewModel signupViewModel;
    private LoginController loginController;
    private SignupController signupController;
    private LogoutController logoutController;

    private final CardLayout formLayout = new CardLayout();
    private final JPanel forms = new JPanel(formLayout);
    private final JTextField loginUsername = new JTextField(20);
    private final JPasswordField loginPassword = new JPasswordField(20);
    private final JTextField signupUsername = new JTextField(20);
    private final JPasswordField signupPassword = new JPasswordField(20);
    private final JPasswordField repeatPassword = new JPasswordField(20);
    private final JLabel loginMessage = new JLabel(" ");
    private final JLabel signupMessage = new JLabel(" ");
    private final JButton loginButton = new JButton("Log in");
    private final JButton signupButton = new JButton("Create account");
    private final JButton logoutButton = new JButton("Log out");
    private final JLabel signedInUsername = new JLabel();

    /**
     * Builds the two forms and subscribes to the supplied view models; no repository or use case is created.
     * @param loginViewModel login state observed by this panel
     * @param signupViewModel signup state observed by this panel
     */
    public LoginView(LoginViewModel loginViewModel, SignupViewModel signupViewModel) {
        this.loginViewModel = loginViewModel;
        this.signupViewModel = signupViewModel;
        loginViewModel.addListener(this);
        signupViewModel.addListener(this);

        setLayout(new GridBagLayout());
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        forms.add(createLoginForm(), "LOGIN");
        forms.add(createSignupForm(), "SIGNUP");
        forms.add(createAccountPanel(), "ACCOUNT");
        add(forms);
        updateButtons();
        showLoginForm();
    }

    private JPanel createLoginForm() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setName("loginForm");
        panel.add(new JLabel("Log in"), BorderLayout.NORTH);
        JPanel fields = new JPanel(new GridLayout(0, 2, 10, 10));
        loginUsername.setName("loginUsername");
        loginPassword.setName("loginPassword");
        loginMessage.setName("loginMessage");
        fields.add(new JLabel("Username"));
        fields.add(loginUsername);
        fields.add(new JLabel("Password"));
        fields.add(loginPassword);
        panel.add(fields, BorderLayout.CENTER);

        JPanel actions = new JPanel(new GridLayout(0, 1, 5, 5));
        loginButton.setName("loginButton");
        loginButton.addActionListener(e -> {
            loginViewModel.getState().setUsername(loginUsername.getText());
            String password = new String(loginPassword.getPassword());
            loginPassword.setText("");
            loginController.execute(loginUsername.getText(), password);
        });
        loginPassword.addActionListener(e -> {
            loginButton.doClick();
        });
        JButton openSignup = new JButton("Sign up instead");
        openSignup.setName("openSignup");
        openSignup.addActionListener(e -> {
            showSignupForm();
        });
        actions.add(loginMessage);
        actions.add(loginButton);
        actions.add(openSignup);
        panel.add(actions, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createSignupForm() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setName("signupForm");
        panel.add(new JLabel("Create an account"), BorderLayout.NORTH);
        JPanel fields = new JPanel(new GridLayout(0, 2, 10, 10));
        signupUsername.setName("signupUsername");
        signupPassword.setName("signupPassword");
        repeatPassword.setName("repeatPassword");
        signupMessage.setName("signupMessage");
        fields.add(new JLabel("Username"));
        fields.add(signupUsername);
        fields.add(new JLabel("Password"));
        fields.add(signupPassword);
        fields.add(new JLabel("Confirm password"));
        fields.add(repeatPassword);
        panel.add(fields, BorderLayout.CENTER);

        JPanel actions = new JPanel(new GridLayout(0, 1, 5, 5));
        signupButton.setName("signupButton");
        signupButton.addActionListener(e -> {
            String password = new String(signupPassword.getPassword());
            String confirmation = new String(repeatPassword.getPassword());
            signupPassword.setText("");
            repeatPassword.setText("");
            signupController.execute(signupUsername.getText(), password, confirmation);
        });
        repeatPassword.addActionListener(e -> {
            signupButton.doClick();
        });
        JButton openLogin = new JButton("Back to log in");
        openLogin.setName("openLogin");
        openLogin.addActionListener(e -> {
            showLoginForm();
        });
        actions.add(signupMessage);
        actions.add(signupButton);
        actions.add(openLogin);
        panel.add(actions, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createAccountPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setName("accountPanel");
        signedInUsername.setName("signedInUsername");
        logoutButton.setName("logoutButton");
        logoutButton.addActionListener(e -> {
            logoutController.execute();
        });
        panel.add(signedInUsername, BorderLayout.CENTER);
        panel.add(logoutButton, BorderLayout.SOUTH);
        return panel;
    }

    private void updateButtons() {
        boolean loggedIn = loginViewModel.getState().isLoggedIn();
        loginButton.setEnabled(loginController != null && !loggedIn);
        signupButton.setEnabled(signupController != null && !loggedIn);
        logoutButton.setEnabled(logoutController != null && loggedIn);
    }

    /**
     * Supplies the controllers and enables the actions for the current login status.
     * @param loginController controller for the login form
     * @param signupController controller for the signup form
     * @param logoutController controller for the logout button
     */
    public void setControllers(LoginController loginController, SignupController signupController,
        LogoutController logoutController) {
        this.loginController = loginController;
        this.signupController = signupController;
        this.logoutController = logoutController;
        updateButtons();
    }

    /**
     * Returns the login display model used by this panel.
     * @return the login view model supplied to the panel
     */
    public LoginViewModel getLoginViewModel() {
        return loginViewModel;
    }

    /**
     * Returns the signup display model used by this panel.
     * @return the signup view model supplied to the panel
     */
    public SignupViewModel getSignupViewModel() {
        return signupViewModel;
    }

    /**
     * Clears passwords and shows either the signed-in account or the login form.
     */
    public void showLoginForm() {
        loginPassword.setText("");
        signupPassword.setText("");
        repeatPassword.setText("");
        LoginState state = loginViewModel.getState();
        if (state.isLoggedIn()) {
            signedInUsername.setText("Signed in as " + state.getUsername());
            formLayout.show(forms, "ACCOUNT");
            return;
        }
        signedInUsername.setText("");
        String error = state.getError();
        loginMessage.setText(error.isEmpty() ? " " : error);
        formLayout.show(forms, "LOGIN");
    }

    /**
     * Shows the signup form when signed out, clearing all password fields.
     */
    public void showSignupForm() {
        if (loginViewModel.getState().isLoggedIn()) {
            return;
        }
        signupUsername.setText(loginUsername.getText());
        loginPassword.setText("");
        signupPassword.setText("");
        repeatPassword.setText("");
        String error = signupViewModel.getState().getError();
        signupMessage.setText(error.isEmpty() ? " " : error);
        formLayout.show(forms, "SIGNUP");
    }

    /** {@inheritDoc} */
    @Override
    public void onLoginStateChanged(LoginState state) {
        loginUsername.setText(state.getUsername());
        updateButtons();
        showLoginForm();
    }

    /** {@inheritDoc} */
    @Override
    public void onSignupStateChanged(SignupState state) {
        signupMessage.setText(state.getError().isEmpty() ? " " : state.getError());
        if (state.isSignupSuccessful()) {
            loginUsername.setText(state.getUsername());
            showLoginForm();
            loginMessage.setText("Account created. Please log in.");
        }
    }
}
