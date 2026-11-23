package Game;

public class BoardOutputData {
  private final boolean game_ended;
  private final int[][] boardState;
  private final int winner;
  private final Move[] winning_tiles;
  private final int current_turn;
  public BoardOutputData(boolean game_ended, int[][] boardState, int winner, Move[] winning_tiles, int current_turn) {
      this.game_ended = game_ended;
      this.boardState = boardState;
      this.winner = winner;
      this.winning_tiles = winning_tiles;
      this.current_turn = current_turn;
  }
  public boolean isGameEnded() {
    return game_ended;
  }
  public int[][] getBoardState() {
    return boardState;
  }
  public int getWinner() {
    return winner;
  }
  public Move[] getWinning_tiles() {
    return winning_tiles;
  }
}
