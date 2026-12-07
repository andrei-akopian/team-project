package Game.interface_adapters;

import Game.use_cases.GameInputBoundary;

public class GameController {
    private final GameInputBoundary gameInteractor;

    public GameController(GameInputBoundary gameInteractor) {
        this.gameInteractor = gameInteractor;
    }

    public void execute(int row, int col) {
        gameInteractor.execute(row, col);
    }

    public void undo() {
        gameInteractor.undo();
    }
}
