package Menus;

import Game.interface_adapters.BoardViewModel;

public interface BoardViewModelListener {
  void onFullBoardUpdated(BoardViewModel boardViewModel);
}
