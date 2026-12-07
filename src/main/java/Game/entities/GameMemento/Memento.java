package Game.entities.GameMemento;

import Game.entities.Board;

public class Memento {
    private final Board board;
    private final int turn;
    public Memento(int turn, Board board) {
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
