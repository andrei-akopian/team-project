package Game.entities.Bot.Heuristics;

public class HeuristicStrategy {
  private HeuristicCalculatorInterface heuristicCalculator = new ExpHeuristicCalculator(2);
  private WeightInitializationInterface weightInitializer = new PlatoInitialization();
  public HeuristicStrategy() {}
  public void initializeWeights(int[][] heuristicBoard) {
    weightInitializer.initializeWeights(heuristicBoard);
  }
}
