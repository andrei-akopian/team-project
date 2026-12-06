package Game.entities.Bot;

import Game.entities.Board;
import Game.entities.Bot.Heuristics.HeuristicStrategy;
import Game.use_cases.Move;

public class HeuristicBoardAnalyzer extends BoardAnalyzer {
  public int[][] heuristicBoard;
  public HeuristicBoardAnalyzer(Board board) {
    super(board);
    heuristicBoard = new int[board.BOARD_SIZE][board.BOARD_SIZE];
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
    int wrow = row;
    int wcol = column;
    int[] record = new int[2*board.WIN_THRESHOLD-1];
    int j = 0;
    int spot = -1;
    for (int i=-board.WIN_THRESHOLD+1; i<board.WIN_THRESHOLD; i++) {
      wrow = row + drow * i;
      wcol = column + dcolumn * i;
      if (!board.inBounds(wrow, wcol)){
        continue;
      }
      if (i==0) {
        spot = j;
      }
      record[j] = board.getTile(wrow, wcol);
      j++;
    }
    // now find the left and rightmost colors to the tile and their quantities
    // 6 cases left is white or black or none, right is white or black or none
    int rquant = 0;
    int rplayer = 0;
    int lquant = 0;
    int lplayer = 0;
    for (int i=spot; i>=0; i--) {
      if (record[i]==0) {
        continue;
      } else {
        if (lplayer == 0) {
          lplayer = record[i];
        } else {
          if (lplayer == record[i]) {
            lquant++;
          } else {
            break;
          }
        }
      }
    }

    for (int i=spot; i<record.length; i++) {
      if (record[i]==0) {
        continue;
      } else {
        if (rplayer == 0) {
          rplayer = record[i];
        } else {
          if (rplayer == record[i]) {
            rquant++;
          } else {
            break;
          }
        }
      }
    }

    // now handle the cases
    return lquant + rquant;
  }

  public int analyzePosition(int row, int col) {
    int sum = (-Math.abs(row - board.BOARD_SIZE/2) - Math.abs(col - board.BOARD_SIZE/2))/2;
    sum += directionalscan(row, col, 1, 1);
    sum += directionalscan(row, col, 1, 0);
    sum += directionalscan(row, col, 0, 1);
    return sum;
  }

  public void buildHeuristicBoard() {
    HeuristicStrategy strategy = new HeuristicStrategy();
    strategy.initializeWeights(heuristicBoard);
    for (int row = 0; row < board.BOARD_SIZE; row++) {
        for(int column = 0; column < board.BOARD_SIZE; column++) {
          heuristicBoard[row][column] = analyzePosition(row, column);
        }
    }
  }

  public Move maxEmptyPosition() {
    int max = Integer.MIN_VALUE;
    Move move = null;
    for (int row = 0; row < board.BOARD_SIZE; row++) {
      for(int column = 0; column < board.BOARD_SIZE; column++) {
        if (board.tileIsEmpty(row, column) && heuristicBoard[row][column] > max) {
          max = heuristicBoard[row][column];
          move = new Move(row, column);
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
  }}
