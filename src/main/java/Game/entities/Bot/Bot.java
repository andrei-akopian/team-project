package Game.entities.Bot;

import Game.entities.Board;

public interface Bot {
    int[] calculateMove(Board board);

    int getPlayerId();
}
