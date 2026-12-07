package Game.interface_adapters;

import java.awt.*;

public class BoardViewModel {
  private Color bgcolor;
  private Color[][] buttonColors;
  private boolean[][] buttonEnabled;
  private int winner;
  private String statusMessage;
  public BoardViewModel(Color bgcolor, Color[][] tileColors, boolean[][] tileEnabled, int winner, String statusMessage) {

  }

  public Color getBgcolor() {
    return bgcolor;
  }

  public String getStatusMessage() {
    return statusMessage;
  }

  public int getWinner() {
    return winner;
  }

  public boolean[][] getButtonEnabled() {
    return buttonEnabled;
  }

  public Color[][] getButtonColors() {
    return buttonColors;
  }
}
