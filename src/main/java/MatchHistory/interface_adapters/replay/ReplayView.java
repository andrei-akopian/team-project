package MatchHistory.interface_adapters.replay;

import Game.use_cases.Move;
import Menus.AppConfig;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Dimension;
import java.awt.Color;
import java.awt.FlowLayout;
import java.util.List;

public class ReplayView extends JFrame implements ReplayViewModelListener {
    private static final int BOARD_SIZE = AppConfig.getInt("board_size");

    private final ReplayController controller;
    private final String username;
    private final String matchNum;

    private final BoardPanel boardPanel = new BoardPanel();
    private final JLabel statusLabel = new JLabel(" ", SwingConstants.CENTER);
    private final JButton previousButton = new JButton("Previous");
    private final JButton nextButton = new JButton("Next");

    private int step = 0;

    public ReplayView(ReplayViewModel viewModel, ReplayController controller,
                      String username, String matchNum) {
        super("Replay - Game #" + matchNum);
        this.controller = controller;
        this.username = username;
        this.matchNum = matchNum;
        viewModel.addListener(this);

        previousButton.addActionListener(_ -> controller.execute(username, matchNum, step - 1));
        nextButton.addActionListener(_ -> controller.execute(username, matchNum, step + 1));

        JPanel buttons = new JPanel(new FlowLayout());
        buttons.add(previousButton);
        buttons.add(nextButton);

        setLayout(new BorderLayout());
        add(statusLabel, BorderLayout.NORTH);
        add(boardPanel, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    public void start() {
        controller.execute(username, matchNum, 0);
        setVisible(true);
    }

    @Override
    public void onReplayStateChanged(ReplayState state) {
        if (!state.getError().isEmpty()) {
            statusLabel.setText(state.getError());
            return;
        }
        step = state.getStep();
        statusLabel.setText("Game #" + state.getMatchNum() + " - move "
                + state.getStep() + " of " + state.getTotalMoves());
        previousButton.setEnabled(state.getStep() > 0);
        nextButton.setEnabled(state.getStep() < state.getTotalMoves());
        boardPanel.setMoves(state.getMoves());
    }

    private static class BoardPanel extends JPanel {
        private static final Color EMPTY = new Color(255, 228, 163);
        private static final Color PLAYER_ONE = Color.BLACK;
        private static final Color PLAYER_TWO = Color.WHITE;

        private final JPanel[][] cells = new JPanel[BOARD_SIZE][BOARD_SIZE];

        BoardPanel() {
            super(new GridLayout(BOARD_SIZE, BOARD_SIZE));
            setPreferredSize(new Dimension(800, 800));
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    JPanel cell = new JPanel();
                    cell.setBackground(EMPTY);
                    cell.setBorder(new LineBorder(Color.GRAY, 1));
                    cells[row][col] = cell;
                    add(cell);
                }
            }
        }

        void setMoves(List<Move> moves) {
            for (JPanel[] cellRow : cells) {
                for (JPanel cell : cellRow) {
                    cell.setBackground(EMPTY);
                }
            }
            for (int i = 0; i < moves.size(); i++) {
                Move move = moves.get(i);
                cells[move.row][move.column].setBackground(i % 2 == 0 ? PLAYER_ONE : PLAYER_TWO);
            }
        }
    }
}