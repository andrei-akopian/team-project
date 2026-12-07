package Menus;

import Game.interface_adapters.*;
import Game.use_cases.BotGameInteractor;

import javax.swing.*;
import java.awt.*;

public class PlayerVsBotPanel extends JPanel {
  private final JComboBox<String> dropdown;
  public PlayerVsBotPanel() {
    setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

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

    add(title);
    add(dropdownLabel);
    add(dropdown);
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
    String difficulty = dropdown.getSelectedItem().toString();
    view.setController(new GameController(new BotGameInteractor(boardPresenter, presenter, difficulty)));
  }
}
