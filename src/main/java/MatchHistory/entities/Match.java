package MatchHistory.entities;

import java.util.List;
import Game.use_cases.Move;

public class Match {
    private final String matchNum;
    private final String gameMode;
    private final String result;
    private final String player1;
    private final String player2;
    private final List<Move> moves;

    public Match(
            String matchNum,
            String gameMode,
            String result,
            String player1,
            String player2,
            List<Move> moves
    )
    {
       this.matchNum = matchNum;
       this.gameMode = gameMode;
       this.result = result;
       this.player1 = player1;
       this.player2 = player2;
       this.moves = List.copyOf(moves);
    }

    public String getMatchNum() {
        return matchNum;
    }

    public String getGameMode() {
        return gameMode;
    }

    public String getResult() {
        return result;
    }

    public String getPlayer1() {
        return player1;
    }

    public String getPlayer2() {
        return player2;
    }

    public List<Move> getMoves() {
        return moves;
    }

}
