package Menus;

import Game.interface_adapters.GameController;
import Game.interface_adapters.GamePresenter;
import Game.interface_adapters.GameViewModel;
import Game.use_cases.GameInteractor;

import javax.swing.*;
import java.awt.BorderLayout;

public class PlayerVsPlayerPanel extends JPanel {
    public PlayerVsPlayerPanel() {
        setLayout(new BorderLayout());
        JLabel title = new JLabel("Player vs. Player");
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
        view.setController(new GameController(new GameInteractor(presenter)));
    }
}
