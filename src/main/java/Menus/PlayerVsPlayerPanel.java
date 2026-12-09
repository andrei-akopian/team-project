package Menus;

import Game.interface_adapters.BoardPresenter;
import Game.interface_adapters.BoardViewModel;
import Game.interface_adapters.GameController;
import Game.interface_adapters.GamePresenter;
import Game.interface_adapters.GameViewModel;
import Game.use_cases.GameInteractor;

import MatchHistory.data_access.JsonMatchHistoryDAO;
import MatchHistory.interface_adapters.MatchRecorder;
import interface_adapter.login.LoginViewModel;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;

public class PlayerVsPlayerPanel extends JPanel {
    private final LoginViewModel loginViewModel;
    private final JPanel centeredPanel;

    public PlayerVsPlayerPanel(LoginViewModel loginViewModel)  {
        this.loginViewModel = loginViewModel;
        this.centeredPanel = new JPanel();
        centeredPanel.setLayout(new BoxLayout(centeredPanel,  BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Player vs. Player");
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setFont(new Font("Arial", Font.BOLD, 28));

        JButton playButton = new JButton("Play");
        playButton.setFont(new Font("Arial", Font.PLAIN, 20));
        Dimension size = new Dimension(400, 200);
        playButton.setPreferredSize(size);
        playButton.setMaximumSize(size);
        playButton.setMinimumSize(size);
        playButton.addActionListener(e -> {
            open();
        });
        playButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        centeredPanel.add(title);
        centeredPanel.add(playButton);
        setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        add(centeredPanel);
    }
    public void open() {
        GameViewModel model = new GameViewModel();
        BoardViewModel board = new BoardViewModel();
        GameView view = new GameView(model);
        board.addListener(view);
        GamePresenter presenter = new GamePresenter(model);
        model.addListener(new MatchRecorder(new JsonMatchHistoryDAO(),
                loginViewModel, "Player vs. Player", "Player 2"));
        BoardPresenter boardPresenter = new BoardPresenter(board);
        view.setController(new GameController(new GameInteractor(presenter, boardPresenter)));
    }
}
