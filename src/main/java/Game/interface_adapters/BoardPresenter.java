package Game.interface_adapters;

import Game.use_cases.BoardOutputBoundary;
import Game.use_cases.BoardOutputDecorator;
import java.awt.Color;

public class BoardPresenter implements BoardOutputBoundary {
  private final BoardViewModel boardViewModel;
  private final Color DEFAULT_TILE_COLOR = new Color(255, 228, 163);

  public BoardPresenter(BoardViewModel boardViewModel) {
    this.boardViewModel = boardViewModel;
  }

  public void prepareView(BoardOutputDecorator board) {
    int winner = board.getWinner();

    Color bgcolor;
    if (board.getWinner() != 0) {
      bgcolor = (board.getWinner() == 1) ? Color.WHITE : new Color(60, 60, 60);
    } else {
      bgcolor = (board.getTurn() == 1) ? new Color(60, 60, 60) : Color.WHITE;
    }

    int BOARD_SIZE = board.getBoardSize();
    Color[][] tileColors = new Color[BOARD_SIZE][BOARD_SIZE];
    boolean[][] tileEnabled = new boolean[BOARD_SIZE][BOARD_SIZE];

    for (int row = 0; row < BOARD_SIZE; row++) {
      for (int column = 0; column < BOARD_SIZE; column++) {
        if (board.getTile(row, column) == 0) {
          tileEnabled[row][column] = true;
          tileColors[row][column] = DEFAULT_TILE_COLOR;
        } else if (board.getTile(row, column) == 2) {
          tileEnabled[row][column] = false;
          tileColors[row][column] = Color.WHITE;
        } else if (board.getTile(row, column) == 1) {
          tileEnabled[row][column] = false;
          tileColors[row][column] = Color.BLACK;
        }
      }
    }

    String statusMessage;
    if (board.getWinner() != 0) {
      statusMessage = "Player " + board.getWinner() + " wins!";
    } else {
      statusMessage = "";
    }

    boardViewModel.setMoveResult(
        bgcolor,
        tileColors,
        tileEnabled,
        winner,
        statusMessage
    );
    boardViewModel.updateBoard();
  }
}
