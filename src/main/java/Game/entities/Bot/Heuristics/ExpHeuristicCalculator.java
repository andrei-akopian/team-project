package Game.entities.Bot.Heuristics;

public class ExpHeuristicCalculator implements HeuristicCalculatorInterface {
  public final int exponent;
  private final LinearHeuristicCalculator linearHeuristicCalculator;
  public ExpHeuristicCalculator(int exponent) {
    this.exponent = exponent;
    linearHeuristicCalculator = new LinearHeuristicCalculator();
  }
  @Override
  public int calculateHeuristic() {
    return (int) Math.round(Math.pow(linearHeuristicCalculator.calculateHeuristic(), this.exponent));
  }
}
