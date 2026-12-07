package Game.entities.Bot.Heuristics;

public class ExpHeuristicDecorator implements HeuristicCalculatorInterface {
  public final int exponent;
  private final LinearHeuristicCalculator linearHeuristicCalculator;
  public ExpHeuristicDecorator(int exponent) {
    this.exponent = exponent;
    linearHeuristicCalculator = new LinearHeuristicCalculator();
  }
  @Override
  public int calculateHeuristic(int[] directional_array, int position) {
    int original_score = linearHeuristicCalculator.calculateHeuristic(directional_array, position);
    double new_score = Math.round(Math.pow(original_score, exponent));
    return (int) new_score;
  }
}
