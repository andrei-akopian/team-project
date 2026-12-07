package Game.entities.Bot;

import Game.entities.Board;
import Game.use_cases.Move;

/**
 * The base class for a bot. It handles everything except making moves.
 */
public abstract class BaseBot implements Bot {
  private int playerid;
  public BaseBot(int playerid) {
    this.playerid = playerid;
  }

  @Override
  public Move calculateMove(Board board) {
    throw new UnsupportedOperationException("Not supported yet.");
  }

  @Override
  public int getPlayerId() {
    return playerid;
  }

  public int otherPlayerId() {
    if (playerid == 1) {
      return 2;
    } else if (playerid == 2) {
      return 1;
    }
    return 0;
  }
}
