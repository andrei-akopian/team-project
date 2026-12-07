package Game.interface_adapters;

import Menus.BoardViewModelListener;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class BoardViewModel {
  private Color bgcolor;
  private Color[][] buttonColors;
  private boolean[][] buttonEnabled;
  private int winner;
  private String statusMessage;

  private final List<BoardViewModelListener> listeners = new ArrayList<>();

  public void addListener(BoardViewModelListener listener) {
    listeners.add(listener);
  }

  public void updateBoard() {
    for (BoardViewModelListener listener : listeners) {
      listener.onFullBoardUpdated(this);
    }
  }

  public BoardViewModel() {
    this.bgcolor = null;
    this.buttonColors = null;
    this.buttonEnabled = null;
    this.winner = 0;
    this.statusMessage = null;
  }

  public void setMoveResult(Color bgcolor,
                            Color[][] tileColors,
                            boolean[][] tileEnabled,
                            int winner,
                            String statusMessage) {
    this.bgcolor = bgcolor;
    this.buttonColors = tileColors;
    this.buttonEnabled = tileEnabled;
    this.winner = winner;
    this.statusMessage = statusMessage;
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
