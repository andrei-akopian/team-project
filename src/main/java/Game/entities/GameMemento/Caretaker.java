package Game.entities.GameMemento;

import Game.entities.Board;
import Game.entities.Game;

import java.util.Stack;

public class Caretaker {
  private final Stack<Memento> history = new Stack<>();
  private final Memento emptyBoard = new Memento(1, new Board());

  public Caretaker() { }

  public void save(Game game) {
    Memento memento = new Memento(game.getTurn(), game.getBoard().copy());
    history.push(memento);
  }

  public void undo(Game game) {
    if (!history.isEmpty()) {
      Memento memento = history.pop();
      game.restore(memento.getBoard(), memento.getTurn());
    } else {
      game.restore(emptyBoard.getBoard(), emptyBoard.getTurn());
    }
  }
}
