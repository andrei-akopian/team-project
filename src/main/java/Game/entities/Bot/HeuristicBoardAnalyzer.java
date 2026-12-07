package Game.entities.Bot;

import Game.entities.Board;
import Game.entities.Bot.Heuristics.HeuristicStrategy;
import Game.use_cases.Move;

public class HeuristicBoardAnalyzer extends BoardAnalyzer {
  public int[][] heuristicBoard;
  public HeuristicStrategy heuristicStrategy;
  public HeuristicBoardAnalyzer(Board board) {
    super(board);
    heuristicBoard = new int[board.BOARD_SIZE][board.BOARD_SIZE];
    heuristicStrategy = new HeuristicStrategy();
    buildHeuristicBoard();
  }

  /// Scans a board location in all directions to determine stress on the point.
  /// Returns a heuristic about how interesting a point would be as a move
  /// (note this assumes that good black moves = good white moves)
  /// @param row row of point around which to scan
  /// @param column column of point around which to scan
  /// @param drow vector row component
  /// @param dcolumn vector column component
  public int directionalscan(int row, int column, int drow, int dcolumn) {
    int wrow;
    int wcol;
    int[] record = new int[2 * board.WIN_THRESHOLD - 1];
    int j = 0;
    int spot = -1;
    for (int i = -board.WIN_THRESHOLD + 1; i < board.WIN_THRESHOLD; i++) {
      wrow = row + drow * i;
      wcol = column + dcolumn * i;
      if (!board.inBounds(wrow, wcol)) {
        continue;
      }
      if (i == 0) {
        spot = j;
      }
      record[j] = board.getTile(wrow, wcol);
      j++;
    }
    return heuristicStrategy.calculateHeuristic(record, spot);
  }

  public int analyzePosition(int row, int col) {
    int sum = 0;
    sum += directionalscan(row, col, 1, 1);
    sum += directionalscan(row, col, 1, 0);
    sum += directionalscan(row, col, 0, 1);
    return sum;
  }

  public void buildHeuristicBoard() {
    heuristicStrategy.initializeWeights(heuristicBoard);
    for (int row = 0; row < board.BOARD_SIZE; row++) {
        for (int column = 0; column < board.BOARD_SIZE; column++) {
          heuristicBoard[row][column] += analyzePosition(row, column);
        }
    }
  }

  public Move findHeuristicMove() {
    int max = Integer.MIN_VALUE;
    int max_counter = 0;
    Move move = null;
    for (int row = 0; row < board.BOARD_SIZE; row++) {
      for (int column = 0; column < board.BOARD_SIZE; column++) {
        if (board.tileIsEmpty(row, column) && heuristicBoard[row][column] > max) {
          max = heuristicBoard[row][column];
          move = new Move(row, column);
          max_counter = 1;
        } else if (board.tileIsEmpty(row, column) && heuristicBoard[row][column] == max) {
          max_counter += 1;
          if (Math.random() * max_counter < 1) {
            move = new Move(row, column);
          }
        }
      }
    }
    return move;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    for (int row = 0; row < board.BOARD_SIZE; row++) {
      for (int column = 0; column < board.BOARD_SIZE; column++) {
        s.append(heuristicBoard[row][column]).append(" ");
      }
      s.append("\n");
    }
    return s.toString();
  }
}
