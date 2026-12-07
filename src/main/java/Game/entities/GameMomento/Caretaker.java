package Game.entities.GameMomento;

import Game.entities.Board;
import Game.entities.Game;

import java.util.Stack;

public class Caretaker {
  private final Stack<Momento> history = new Stack<>();
  private final Momento emptyBoard = new Momento(1, new Board());

  public Caretaker() {}

  public void save(Game game){
    Momento momento = new Momento(game.getTurn(), game.getBoard().copy());
    history.push(momento);
  }

  public void undo(Game game) {
    if (!history.isEmpty()) {
      Momento momento = history.pop();
      game.restore(momento.getBoard(), momento.getTurn());
    } else {
      game.restore(emptyBoard.getBoard(), emptyBoard.getTurn());
    }
  }
}
