package Game;

import java.awt.*;

public class BoardPresenter implements BoardOutputBoundary {

  private final BoardViewModel boardViewModel;

  public BoardPresenter(BoardViewModel boardViewModel) {
    this.boardViewModel = boardViewModel;
  }

  @Override
  public void prepareView(BoardOutputData response) {
    String message;
    if (response.getWinner() != 0) {
      message = "Player " + response.getWinner() + " wins!";
    }
    else{
      message = "";
    }
  }
}
