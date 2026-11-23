package Game;


import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.geom.Line2D;

public class GameView extends JFrame implements GameViewModelListener, BoardViewModelListener {
    private final int BOARD_SIZE = AppConfig.getInt("board_size");
    private JButton[][] buttons = new JButton[BOARD_SIZE][BOARD_SIZE];
    private JPanel board;
    private DrawingPanel drawingpanel;

    private GameController gameController;
    private final GameViewModel gameViewModel;

    public GameView(GameViewModel gameViewModel) {
        this.gameViewModel = gameViewModel;
        this.gameViewModel.addListener(this);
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

        JPanel container = new JPanel(new GridBagLayout());

        drawingpanel = new DrawingPanel();
        drawingpanel.setOpaque(false);
        drawingpanel.setBounds(0, 0, 800, 800);
        drawingpanel.setBackground(new Color(0, 0, 0, 0));

        JButton undobutton = new JButton("Undo");
        undobutton.addActionListener(e -> {
            gameController.undo();
        });

        layeredPane.add(board, JLayeredPane.DEFAULT_LAYER);
        layeredPane.add(drawingpanel, JLayeredPane.PALETTE_LAYER);
        container.add(layeredPane);
        container.add(undobutton);

        add(container);

        pack();
        setSize(1000,1000);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void populateBoardButtons () {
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

    @Override
    public void onBoardUpdated(GameViewModel gameViewModel) {
        JButton button = buttons[gameViewModel.getRow()][gameViewModel.getColumn()];
        button.setBackground(gameViewModel.getColor());
        int player = gameViewModel.getPlayer();
        if (player == 0) {
            button.setOpaque(true);
            button.setContentAreaFilled(true);
            button.setEnabled(true);
            return;
        }

        button.setOpaque(true);
        button.setEnabled(false);

        drawingpanel.repaint();

        if (gameViewModel.getWinner() != 0){
            handleWin(gameViewModel);
        }
    }

    @Override
    public void onBoardSet(BoardViewModel boardViewModel) {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                JButton button = buttons[row][col];
                button.setBackground(boardViewModel.getButtonColor(row, col));
            }
        }

        drawingpanel.repaint();

//        if (boardViewModel.getWinner() != 0){
//            handleWin(gameViewModel);
//        }
    }

    public void handleWin(GameViewModel gameViewModel) {
        Color color = gameViewModel.getColor();
        String text = gameViewModel.getStatusMessage();
        board.setBackground(color);
        setTitle(text);
        System.out.println(text);
        disableButtons();
    }

    public void disableButtons() {
        for (JButton[] buttons_row:buttons){
            for (JButton button: buttons_row){
                button.setEnabled(false);
            }
        }
    }

    public void setController(GameController gameController){
        this.gameController = gameController;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            GameViewModel gameViewModel = new GameViewModel();
            GameView view = new GameView(gameViewModel);

            GamePresenter presenter = new GamePresenter(gameViewModel);

            GameInputBoundary interactor =
                    new BotGameInteractor(presenter);

            GameController controller =
                    new GameController(interactor);

            view.setController(controller);
            view.setVisible(true);
        });
    }
}
