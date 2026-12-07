package Game.entities.GameMomento;

import Game.entities.Board;

public class Momento {
    private final Board board;
    private final int turn;
    public Momento(int turn, Board board) {
      this.board = board.copy();
      this.turn = turn;
    }
    public Board getBoard() {
      return board.copy();
    }
    public int getTurn() {
      return turn;
    }
}
