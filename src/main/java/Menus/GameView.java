package Menus;


import Game.interface_adapters.BoardPresenter;
import Game.interface_adapters.GameController;
import Game.interface_adapters.GamePresenter;
import Game.interface_adapters.DrawingPanel;
import Game.interface_adapters.BoardViewModel;
import Game.interface_adapters.GameViewModel;
import Game.use_cases.GameInputBoundary;
import Game.use_cases.GameInteractor;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLayeredPane;
import javax.swing.SwingUtilities;
import javax.swing.border.LineBorder;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.GridLayout;

public class GameView extends JFrame implements GameViewModelListener, BoardViewModelListener {
    private final int BOARD_SIZE = AppConfig.getInt("board_size");
    private JButton[][] buttons = new JButton[BOARD_SIZE][BOARD_SIZE];
    private JPanel board;
    private DrawingPanel drawingpanel;
    private JButton undobutton;
    private JPanel container;

    private GameController gameController;
    private GameViewModel gameViewModel;

    public GameView(GameViewModel gameViewModel) {
        this();
        this.gameViewModel = gameViewModel;
        this.gameViewModel.addListener(this);
    }

    public GameView() {
        gameController = null;
        setTitle("Five in a Row");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(800, 800));
        layeredPane.setOpaque(false);

        board = new JPanel(new GridLayout(BOARD_SIZE, BOARD_SIZE));
        populateBoardButtons();
        board.setBounds(0, 0, 800, 800);
        board.setOpaque(false);

        container = new JPanel(new GridBagLayout());

        drawingpanel = new DrawingPanel();
        drawingpanel.setOpaque(false);
        drawingpanel.setBounds(0, 0, 800, 800);
        drawingpanel.setBackground(new Color(0, 0, 0, 0));

        undobutton = new JButton("Undo");
        undobutton.addActionListener(e -> {
            gameController.undo();
        });

        layeredPane.add(board, JLayeredPane.DEFAULT_LAYER);
//        layeredPane.add(drawingpanel, JLayeredPane.PALETTE_LAYER);
        container.add(layeredPane);
        container.add(undobutton);
        container.setBackground(new Color(60, 60, 60));
        add(container);

        pack();
        setSize(1000, 1000);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void populateBoardButtons() {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                JButton button = new JButton();
                buttons[row][col] = button;

                final int r = row;
                final int c = col;

                button.addActionListener(e -> {
                    if (gameController != null) {
                        gameController.execute(r, c);
                    }
                });

                button.setBackground(new Color(255, 228, 163));
                button.setOpaque(true);
                button.setContentAreaFilled(true);
                button.setBorder(new LineBorder(Color.GRAY, 1));

                board.add(button);
            }
        }
    }

    public void setButtons(Color[][] colors, boolean[][] tilesEnabled) {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                JButton button = buttons[row][col];
                button.setBackground(colors[row][col]);
                if (tilesEnabled[row][col]) {
                    button.setOpaque(true);
                    button.setContentAreaFilled(true);
                    button.setEnabled(true);
                } else {
                    button.setOpaque(true);
                    button.setEnabled(false);
                }
            }
        }
    }

    public void onFullBoardUpdated(BoardViewModel boardViewModel) {
        setButtons(boardViewModel.getButtonColors(), boardViewModel.getButtonEnabled());
        container.setBackground(boardViewModel.getBgcolor());
        if (boardViewModel.getWinner() != 0) {
            handleWin(boardViewModel.getBgcolor(), boardViewModel.getStatusMessage());
        }
    }

    public void onBoardUpdated(GameViewModel gameViewModel) {
        JButton button = buttons[gameViewModel.getRow()][gameViewModel.getColumn()];
        button.setBackground(gameViewModel.getColor());

        int player = gameViewModel.getPlayer();
        if (player == 0) {
            button.setOpaque(true);
            button.setContentAreaFilled(true);
            button.setEnabled(true);
            container.setBackground(gameViewModel.getBgcolor());
            return;
        }

        button.setOpaque(true);
        button.setEnabled(false);

        if (gameViewModel.getWinner() != 0) {
            handleWin(gameViewModel.getBgcolor(), gameViewModel.getStatusMessage());
        } else {
            container.setBackground(gameViewModel.getBgcolor());
        }
    }

    public void handleWin(Color color, String statusMessage) {
        setTitle(statusMessage);
        System.out.println(statusMessage);
        disableButtons();
    }

    public void disableButtons() {
        for (JButton[] buttons_row : buttons) {
            for (JButton button : buttons_row) {
                button.setEnabled(false);
            }
        }
        undobutton.setEnabled(false);
    }

    public void setController(GameController gameController) {
        this.gameController = gameController;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            GameViewModel gameViewModel = new GameViewModel();
            GameView view = new GameView(gameViewModel);
            BoardViewModel boardViewModel = new BoardViewModel();
            boardViewModel.addListener(view);

            GamePresenter presenter = new GamePresenter(gameViewModel);
            BoardPresenter boardPresenter = new BoardPresenter(boardViewModel);

            GameInputBoundary interactor =
                    new GameInteractor(presenter, boardPresenter);

            GameController controller =
                    new GameController(interactor);

            view.setController(controller);
            view.setVisible(true);
        });
    }
}
