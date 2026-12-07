package Menus;

import Game.interface_adapters.*;
import Game.use_cases.GameInteractor;

import javax.swing.*;
import java.awt.*;

public class PlayerVsPlayerPanel extends JPanel {
    public PlayerVsPlayerPanel() {
        setLayout(new BoxLayout(this,  BoxLayout.Y_AXIS));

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

        add(title);
        add(playButton);
        setBorder(BorderFactory.createEmptyBorder(300, 0, 300, 0));
    }
    public void open() {
        GameViewModel model = new GameViewModel();
        BoardViewModel board = new BoardViewModel();
        GameView view = new GameView(model);
        board.addListener(view);
        GamePresenter presenter = new GamePresenter(model);
        BoardPresenter boardPresenter = new BoardPresenter(board);
        view.setController(new GameController(new GameInteractor(presenter, boardPresenter)));
    }
}
