package Game.entities.Bot;

import Game.entities.Board;

import java.util.ArrayList;

public class BoardAnalyzer {
  public final Board board;

  public BoardAnalyzer(Board board) {
    this.board = board;
  }

  /**
   * @return row and column of a winning move, or null if none exists.
   */
  public int[] findWinningMove(int player) {
    for (int row = 0; row < board.BOARD_SIZE; row++) {
      for (int column = 0; column < board.BOARD_SIZE; column++) {
        if (board.tileIsEmpty(row, column) && isMoveWinning(row, column, player)) {
          return new int[]{row, column};
        }
      }
    }
    return null;
  }

  /**
   * @return row and column of a fork move, or null if none exists.
   */
  public int[] findForkMove(int player) {
    // trivially, if winning move exists, no forking is necessary.
    int[] candidate = findWinningMove(player);
    if (candidate != null) {
      return candidate;
    }
    // otherwise search for a proper fork
    for (int row = 0; row < board.BOARD_SIZE; row++) {
      for (int column = 0; column < board.BOARD_SIZE; column++) {
        if (board.tileIsEmpty(row, column) && tileIsFork(row, column, player)) {
          return new int[]{row, column};
        }
      }
    }
    return null;
  }

  public boolean tileIsFork(int row, int column, int player) {
    if (!board.makeMove(row, column, player)) {
      return false;
    }
    ArrayList<int[]> moves = findAllWinningMoves(player);
    board.undo();
    return moves.size() >= 2;
  }

  /**
   * @return Return list of winning moves
   */
  public ArrayList<int[]> findAllWinningMoves(int player) {
    ArrayList<int[]> winningMoves = new ArrayList<>();
    for (int row = 0; row < board.BOARD_SIZE; row++) {
      for (int column = 0; column < board.BOARD_SIZE; column++) {
        if (board.tileIsEmpty(row, column) && isMoveWinning(row, column, player)) {
          winningMoves.add(new int[]{row, column});
        }
      }
    }
    return winningMoves;
  }

  /**
   * Try a move without actually making it.
   *
   * @param move
   * @param player
   * @return
   */
  public boolean emulateMove(int row, int column, int player) {
    boolean success = board.makeMove(row, column, player);
    if (success) {
      board.undo();
    }
    return success;
  }

  /**
   * See if a move is a winning move without making it.
   *
   * @param move
   * @param player
   * @return
   */
  public boolean isMoveWinning(int row, int column, int player) {
    if (!board.makeMove(row, column, player)) {
      return false;
    }
    boolean player_won = board.getWinner() == player;
    board.undo();
    return player_won;
  }
}
