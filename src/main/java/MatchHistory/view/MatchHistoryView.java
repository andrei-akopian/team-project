package MatchHistory.view;

import MatchHistory.interface_adapters.view_history.ViewHistoryController;
import MatchHistory.interface_adapters.view_history.ViewHistoryState;
import MatchHistory.interface_adapters.view_history.ViewHistoryViewModel;
import MatchHistory.interface_adapters.view_history.ViewHistoryViewModelListener;
import MatchHistory.use_cases.view_history.ViewHistoryOutputData.MatchSummary;
import interface_adapter.login.LoginState;
import interface_adapter.login.LoginViewModel;
import interface_adapter.login.LoginViewModelListener;
import java.awt.BorderLayout;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;

public class MatchHistoryView extends JPanel
        implements ViewHistoryViewModelListener, LoginViewModelListener {
    private final ViewHistoryViewModel viewModel;
    private final LoginViewModel loginViewModel;
    private ViewHistoryController controller;
    private Consumer<String> replayHandler;

    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> matchList = new JList<>(listModel);
    private final List<String> matchNums = new ArrayList<>();
    private final JLabel message = new JLabel(" ");
    private final JButton replayButton = new JButton("Replay selected game");

    public MatchHistoryView(ViewHistoryViewModel viewModel, LoginViewModel loginViewModel) {
        this.viewModel = viewModel;
        this.loginViewModel = loginViewModel;
        viewModel.addListener(this);
        loginViewModel.addListener(this);

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        setName("matchHistoryView");

        JLabel title = new JLabel("Match History");
        title.setName("matchHistoryTitle");
        message.setName("matchHistoryMessage");
        matchList.setName("matchList");
        matchList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        replayButton.setName("replayButton");
        replayButton.setEnabled(false);

        JPanel top = new JPanel(new BorderLayout(5, 5));
        top.add(title, BorderLayout.NORTH);
        top.add(message, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(matchList), BorderLayout.CENTER);
        add(replayButton, BorderLayout.SOUTH);

        matchList.addListSelectionListener(e -> updateReplayButton());
        replayButton.addActionListener(e -> replaySelected());
        matchList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    replaySelected();
                }
            }
        });
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                refresh();
            }
        });
        refresh();
    }

    public void setController(ViewHistoryController controller) {
        this.controller = controller;
        refresh();
    }

    public void setReplayHandler(Consumer<String> replayHandler) {
        this.replayHandler = replayHandler;
    }

    public void refresh() {
        LoginState login = loginViewModel.getState();
        if (!login.isLoggedIn()) {
            showMatches(List.of());
            message.setText("Please log in to see match history.");
            return;
        }
        if (controller != null) {
            controller.execute(login.getUsername());
        }
    }

    private void showMatches(List<MatchSummary> matches) {
        listModel.clear();
        matchNums.clear();
        for (int i = matches.size() - 1; i >= 0; i--) {
            MatchSummary m = matches.get(i);
            listModel.addElement("#" + m.matchNum() + "   " + m.gameMode() + "   "
                    + m.player1() + " vs " + m.player2() + "   " + m.result()
                    + "   (" + m.moveCount() + " moves)");
            matchNums.add(m.matchNum());
        }
        updateReplayButton();
    }

    private void updateReplayButton() {
        replayButton.setEnabled(matchList.getSelectedIndex() >= 0 && replayHandler != null);
    }

    private void replaySelected() {
        int index = matchList.getSelectedIndex();
        if (index >= 0 && replayHandler != null) {
            replayHandler.accept(matchNums.get(index));
        }
    }

    @Override
    public void onViewHistoryStateChanged(ViewHistoryState state) {
        if (!loginViewModel.getState().isLoggedIn()) {
            return;
        }
        showMatches(state.getMatches());
        if (!state.getError().isEmpty()) {
            message.setText(state.getError());
        }
        else if (state.getMatches().isEmpty()) {
            message.setText("Play a game!");
        }
        else {
            message.setText(" ");
        }
    }

    @Override
    public void onLoginStateChanged(LoginState state) {
        refresh();
    }
}
