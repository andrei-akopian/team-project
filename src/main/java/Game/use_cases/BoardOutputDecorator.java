package Game.use_cases;

import Game.entities.Board;

public class BoardOutputDecorator {
  private Board board;
  private int turn;
  public BoardOutputDecorator(Board board, int turn) {
    this.board = board;
    this.turn = turn;
  }

  public int getWinner() {
    return board.getWinner();
  }

  public int getTile(int row, int column) {
    return board.getTile(row, column);
  }

  public int getTurn() {
    return turn;
  }

  public int getBoardSize() {
    return board.BOARD_SIZE;
  }
}
