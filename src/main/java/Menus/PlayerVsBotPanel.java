package Menus;

import Game.interface_adapters.GameController;
import Game.interface_adapters.GamePresenter;
import Game.interface_adapters.GameViewModel;
import Game.use_cases.BotGameInteractor;
import Game.use_cases.GameInteractor;

import javax.swing.*;
import java.awt.*;

public class PlayerVsBotPanel extends JPanel {
  public PlayerVsBotPanel() {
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
    view.setController(new GameController(new BotGameInteractor(presenter)));
  }
}
