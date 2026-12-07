package Game.interface_adapters;

import Game.use_cases.BoardOutputBoundary;
import Game.use_cases.BoardOutputDecorator;

public class BoardPresenter implements BoardOutputBoundary {
  private final BoardViewModel boardViewModel;

  public BoardPresenter(BoardViewModel boardViewModel) {
    this.boardViewModel = boardViewModel;
  }

  public void prepareView(BoardOutputDecorator board) {

  }
}
