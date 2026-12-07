package Tutorial.view;

import Game.interface_adapters.BoardPresenter;
import Game.interface_adapters.BoardViewModel;
import Game.interface_adapters.GameController;
import Game.interface_adapters.GamePresenter;
import Game.interface_adapters.GameViewModel;
import Menus.GameView;
import Tutorial.use_cases.PuzzlesInteractor;
import Tutorial.entities.Puzzle;

public class PuzzleOpener {
    /**
     * starts a puzzle selected by the user
     * @param puzzle selected puzzle
     */
    public void open(Puzzle puzzle) {
        GameViewModel model = new GameViewModel();
        BoardViewModel boardViewModel = new BoardViewModel();
        GameView view = new GameView(model);
        boardViewModel.addListener(view);
        GamePresenter presenter = new GamePresenter(model);
        BoardPresenter boardPresenter = new BoardPresenter(boardViewModel);
        PuzzlesInteractor interactor = new PuzzlesInteractor(puzzle, presenter, boardPresenter);
        view.setController(new GameController(interactor));
        interactor.initialisePosition();
        view.setTitle(puzzle.getName());
    }
}
