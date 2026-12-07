package Game.use_cases;

import Game.entities.Game;

public class GameInteractor implements GameInputBoundary {
    private final Game game;
    private final GameOutputBoundary gamePresenter;
    private final BoardOutputBoundary boardPresenter;

    public GameInteractor(GameOutputBoundary gamePresenter) {
        this.gamePresenter = gamePresenter;
        boardPresenter = null;
        this.game = new Game();
    }

    public GameInteractor(GameOutputBoundary gamePresenter, BoardOutputBoundary boardPresenter) {
        this.gamePresenter = gamePresenter;
        this.game = new Game();
        this.boardPresenter = boardPresenter;
    }

    @Override
    public void execute(Move move) {
        int player = game.getTurn();
        game.playerInput(move.row, move.column);
        int winner = game.getWinner();
        final GameOutputData gameOutputData = new GameOutputData(move.row, move.column, player, winner);
        gamePresenter.prepareView(gameOutputData);
    }

    @Override
    public void undo() {
        if (game.getWinner() != 0) { return; }
        if (boardPresenter == null) {
            System.out.println("Undo doesn't work right now.");
            return;
        }
        game.undo();
        BoardOutputDecorator boardOutputDecorator = new BoardOutputDecorator(game.getBoard(), game.getTurn());
        boardPresenter.prepareView(boardOutputDecorator);
    }
}
