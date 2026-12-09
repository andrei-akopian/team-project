package Menus;

import Game.interface_adapters.BoardPresenter;
import Game.interface_adapters.BoardViewModel;
import Game.interface_adapters.GameController;
import Game.interface_adapters.GamePresenter;
import Game.interface_adapters.GameViewModel;
import Game.use_cases.BotGameInteractor;

import MatchHistory.data_access.JsonMatchHistoryDAO;
import MatchHistory.interface_adapters.MatchRecorder;
import interface_adapter.login.LoginViewModel;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;

public class PlayerVsBotPanel extends JPanel {
  private final LoginViewModel loginViewModel;
  private final JComboBox<String> dropdown;
  private final JPanel centeredPanel;

  public PlayerVsBotPanel(LoginViewModel loginViewModel) {
    this.loginViewModel = loginViewModel;
    this.centeredPanel = new JPanel();
    centeredPanel.setLayout(new BoxLayout(centeredPanel, BoxLayout.Y_AXIS));

    JLabel title = new JLabel("Player vs. Bot");
    title.setFont(new Font("Arial", Font.BOLD, 28));
    title.setAlignmentX(Component.CENTER_ALIGNMENT);

    JLabel dropdownLabel = new JLabel("Select Bot Difficulty:");
    dropdownLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
    String[] options = {"Easy", "Medium", "Hard"};
    dropdown = new JComboBox<>(options);
    Dimension size = new Dimension(400, 100);
    dropdown.setPreferredSize(size);
    dropdown.setMaximumSize(size);
    dropdown.setMinimumSize(size);
    dropdown.setAlignmentX(Component.CENTER_ALIGNMENT);

    JButton playButton = new JButton("Play");
    playButton.setFont(new Font("Arial", Font.PLAIN, 20));
    size = new Dimension(400, 200);
    playButton.setPreferredSize(size);
    playButton.setMaximumSize(size);
    playButton.setMinimumSize(size);
    playButton.addActionListener(e -> {
        open();
    });
    playButton.setAlignmentX(Component.CENTER_ALIGNMENT);

    centeredPanel.add(title);
    centeredPanel.add(dropdownLabel);
    centeredPanel.add(dropdown);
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
            loginViewModel, "Player vs. Bot", "Computer"));
    BoardPresenter boardPresenter = new BoardPresenter(board);
    String difficulty = dropdown.getSelectedItem().toString();
    view.setController(new GameController(new BotGameInteractor(boardPresenter, presenter, difficulty)));
  }
}
