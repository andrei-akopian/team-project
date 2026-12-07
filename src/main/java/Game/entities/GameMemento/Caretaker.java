package Game.entities.Gamememento;

import Game.entities.Board;
import Game.entities.Game;

import java.util.Stack;

public class Caretaker {
  private final Stack<memento> history = new Stack<>();
  private final memento emptyBoard = new memento(1, new Board());

  public Caretaker() {}

  public void save(Game game){
    memento memento = new memento(game.getTurn(), game.getBoard().copy());
    history.push(memento);
  }

  public void undo(Game game) {
    if (!history.isEmpty()) {
      memento memento = history.pop();
      game.restore(memento.getBoard(), memento.getTurn());
    } else {
      game.restore(emptyBoard.getBoard(), emptyBoard.getTurn());
    }
  }
}
