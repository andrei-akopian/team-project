package Menus;

import app.AccountViewFactory;
import interface_adapter.login.LoginViewModel;
import interface_adapter.signup.SignupViewModel;
import java.net.URI;

import app.MatchHistoryViewFactory;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.GridLayout;

import Tutorial.data.PuzzlesData;
import Tutorial.view.TutorialPanel;

public class MainFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel contentPanel;

    /**
     * Creates the application with the CSC207 account API.
     */
    public MainFrame() {
        this(URI.create("https://csc207-20269-vm.teach.cs.toronto.edu"));
    }

    /**
     * Creates the application using the supplied account API.
     * @param apiBase base address of the account API
     */
    public MainFrame(URI apiBase) {
        setTitle("My Application");
        setSize(1000, 1000);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);


        LoginView loginView = new LoginView(new LoginViewModel(), new SignupViewModel());
        AccountViewFactory.configure(loginView, apiBase);
        contentPanel.add(loginView, "LOGINVIEW");
        contentPanel.add(new TutorialPanel(new PuzzlesData().getPuzzles()), "TUTORIALPANEL");
        contentPanel.add(MatchHistoryViewFactory.create(loginView.getLoginViewModel()), "MATCHHISTORYVIEW");
        contentPanel.add(new PlayerVsPlayerPanel(loginView.getLoginViewModel()), "PLAYERPANEL");
        contentPanel.add(new PlayerVsBotPanel(loginView.getLoginViewModel()), "PLAYERBOTPANEL");

        add(createNavigationPanel(loginView.getLoginViewModel()), BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);

        showView("LOGINVIEW");
    }

    /**
     * Shows a panel registered under the supplied name.
     * @param viewName name of a panel registered in the main window
     */
    public void showView(String viewName) {
        cardLayout.show(contentPanel, viewName);
    }

    private JPanel createNavigationPanel(LoginViewModel loginViewModel) {
        JPanel panel = new JPanel();

        JButton loginviewButton = new JButton("Login View");
        JButton playerpanelButton = new JButton("Player vs. Player");
        JButton tutorialpanelButton = new JButton("Tutorial");
        JButton playerbotpanelButton = new JButton("Player vs. Bot");
        JButton matchhistoryButton = new JButton("Match History");

        loginviewButton.addActionListener(
                e -> showView("LOGINVIEW")
        );
        playerpanelButton.addActionListener(
                e -> showView("PLAYERPANEL")
        );
        tutorialpanelButton.addActionListener(
                e -> showView("TUTORIALPANEL")
        );
        playerbotpanelButton.addActionListener(
                e -> showView("PLAYERBOTPANEL")
        );
        matchhistoryButton.setEnabled(loginViewModel.getState().isLoggedIn());
        matchhistoryButton.addActionListener(
                e -> showView("MATCHHISTORYVIEW")
        );
        loginViewModel.addListener(
                state -> matchhistoryButton.setEnabled(state.isLoggedIn())
        );

        panel.setLayout(new GridLayout(0, 1));
        panel.add(loginviewButton);
        panel.add(playerpanelButton);
        panel.add(tutorialpanelButton);
        panel.add(playerbotpanelButton);
        panel.add(matchhistoryButton);
        return panel;
    }

    /**
     * Starts the application on the Swing event dispatch thread.
     * @param args command-line arguments, which are unused
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
