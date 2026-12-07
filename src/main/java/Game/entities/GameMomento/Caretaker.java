package Game.entities.GameMomento;

import Game.entities.Game;

import java.util.Stack;

public class Caretaker {
  private final Stack<Momento> history = new Stack<>();
  public Caretaker() {
    new Stack<Momento>();
  }

  public void save(Game game){
    Momento momento = new Momento(game.getTurn(), game.getBoard().copy());
    history.push(momento);
  }

  public void undo(Game game) {
    if (!history.isEmpty()) {
      Momento momento = history.pop();
      game.restore(momento);
    }
  }
}
