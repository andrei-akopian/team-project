package Menus;

import Game.interface_adapters.GameController;
import Game.interface_adapters.GamePresenter;
import Game.interface_adapters.GameViewModel;
import Game.use_cases.BotGameInteractor;
import Game.use_cases.GameInteractor;

import MatchHistory.data_access.JsonMatchHistoryDAO;
import MatchHistory.interface_adapters.MatchRecorder;
import interface_adapter.login.LoginViewModel;

import javax.swing.*;
import java.awt.*;

public class PlayerVsBotPanel extends JPanel {
  private final LoginViewModel loginViewModel;

  public PlayerVsBotPanel(LoginViewModel loginViewModel) {
    this.loginViewModel = loginViewModel;
    setLayout(new BorderLayout());
    JLabel title = new JLabel("Player vs. Bot");
    JButton playButton = new JButton("Play");
    playButton.addActionListener(e -> {
        open();
    });
    add(title, BorderLayout.NORTH);
    add(playButton, BorderLayout.EAST);
  }
  public void open() {
    GameViewModel model = new GameViewModel();
    GameView view = new GameView(model);
    GamePresenter presenter = new GamePresenter(model);
    model.addListener(new MatchRecorder(new JsonMatchHistoryDAO(),
            loginViewModel, "Player vs. Bot", "Computer"));
    view.setController(new GameController(new BotGameInteractor(presenter)));
  }
}
