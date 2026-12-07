package Game.use_cases;

import Game.entities.Board;

public class BoardOutputDecorator {
  private Board board;
  private int turn;
  public BoardOutputDecorator(Board board, int turn) {
    this.board = board;
    this.turn = turn;
  }
}
