package Game.entities.Gamememento;

import Game.entities.Board;

public class memento {
    private final Board board;
    private final int turn;
    public memento(int turn, Board board) {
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
