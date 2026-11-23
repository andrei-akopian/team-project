package Game;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class BoardViewModel {
  public final int BOARD_SIZE = AppConfig.getInt("board_size");
  private Color[][] buttonColors;
  private int winning_strike_x1, winning_strike_y1, winning_strike_x2, winning_strike_y2;
  private String statusMessage;

  public BoardViewModel() {
  }

  private final List<BoardViewModelListener> listeners = new ArrayList<>();

  public void addListener(BoardViewModelListener listener) {
    listeners.add(listener);
  }

  public void updateBoard() {
    for (BoardViewModelListener listener : listeners) {
      listener.onBoardSet(this);
    }
  }

  public Color getButtonColor(int row, int column) {
    return buttonColors[row][column];
  }
}
