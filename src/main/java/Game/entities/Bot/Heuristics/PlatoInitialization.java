package Game.entities.Bot.Heuristics;

public class PlatoInitialization implements WeightInitializationInterface {

  @Override
  public void initializeWeights(int[][] heuristicBoard) {
    int height = heuristicBoard.length;
    int width = heuristicBoard[0].length;
    for (int row = 0; row < heuristicBoard.length; row++) {
      for (int column = 0; column < heuristicBoard[row].length; column++) {
        if (row > 2 && column > 2 && row < height - 3 && column < width - 3) {
          heuristicBoard[row][column] = 1;
        } else {
          heuristicBoard[row][column] = 0;
        }
      }
    }
  }
}
