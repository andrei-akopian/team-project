package Game.entities.Bot.Heuristics;

public class HeuristicStrategy {
  private HeuristicCalculatorInterface heuristicCalculator = new ExpHeuristicDecorator(2);
  private WeightInitializationInterface weightInitializer = new PlatoInitialization();
  public HeuristicStrategy() { }
  public void initializeWeights(int[][] heuristicBoard) {
    weightInitializer.initializeWeights(heuristicBoard);
  }

  public int calculateHeuristic(int[] directional_array, int position) {
    return heuristicCalculator.calculateHeuristic(directional_array, position);
  }
}
