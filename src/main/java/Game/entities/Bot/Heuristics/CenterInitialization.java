package Game.entities.Bot.Heuristics;

public class CenterInitialization implements WeightInitializationInterface {
  @Override
  public void initializeWeights(int[][] heuristicBoard) {
    int height = heuristicBoard.length;
    int width = heuristicBoard[0].length;
    for (int row = 0; row < heuristicBoard.length; row++) {
      for (int column = 0; column < heuristicBoard[row].length; column++) {
          heuristicBoard[row][column] =
                  (-Math.abs(row - height / 2) - Math.abs(column - width / 2)) / 2;
      }
    }
  }
}
