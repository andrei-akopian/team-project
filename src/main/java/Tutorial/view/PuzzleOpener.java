package Tutorial.view;

import Game.interface_adapters.GameController;
import Game.interface_adapters.GamePresenter;
import Menus.GameView;
import Game.interface_adapters.GameViewModel;
import Tutorial.use_cases.PuzzlesInteractor;
import Tutorial.entities.Puzzle;

public class PuzzleOpener {
    /**
     * starts a puzzle selected by the user
     * @param puzzle selected puzzle
     */
    public void open(Puzzle puzzle) {
        GameViewModel model = new GameViewModel();
        GameView view = new GameView(model);
        GamePresenter presenter = new GamePresenter(model);
        PuzzlesInteractor interactor = new PuzzlesInteractor(puzzle, presenter);
        view.setController(new GameController(interactor));
        interactor.initialisePosition();
        view.setTitle(puzzle.getName());
    }
}
