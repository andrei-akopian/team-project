package Game.entities.Bot.Heuristics;

public class LinearHeuristicCalculator implements HeuristicCalculatorInterface {
  public int calculateHeuristic(int[] directional_array, int position) {
    // find the left and rightmost colors to the tile and their quantities
    // 6 cases left is white or black or none, right is white or black or none
    int rquant = 0;
    int rplayer = 0;
    int lquant = 0;
    int lplayer = 0;

    // leftward scan
    for (int i = position; i >= 0; i--) {
      if (directional_array[i] == 0) {
        continue;
      } else {
        if (lplayer == 0) {
          lplayer = directional_array[i];
        } else {
          if (lplayer == directional_array[i]) {
            lquant++;
          } else {
            break;
          }
        }
      }
    }

    // rightward scan
    for (int i = position; i < directional_array.length; i++) {
      if (directional_array[i] == 0) {
        continue;
      } else {
        if (rplayer == 0) {
          rplayer = directional_array[i];
        } else {
          if (rplayer == directional_array[i]) {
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
}
