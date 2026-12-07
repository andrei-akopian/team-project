package Game.use_cases;

import Game.entities.Bot.Bot;
import Game.entities.Bot.BotFactory;
import Game.entities.Game;

import java.util.concurrent.TimeUnit;

public class BotGameInteractor implements GameInputBoundary {
    private final Game game;
    private final GameOutputBoundary gamePresenter;
    private final BoardOutputBoundary boardPresenter;
    private final Bot bot;

    public BotGameInteractor(GameOutputBoundary gamePresenter, String difficulty) {
        this.gamePresenter = gamePresenter;
        this.boardPresenter = null;
        this.game = new Game();
        BotFactory botbuilder = new BotFactory();
        this.bot = botbuilder.build(difficulty, 2);
    }

    public BotGameInteractor(
            BoardOutputBoundary boardOutputBoundary, GameOutputBoundary gamePresenter, String difficulty) {
        this.gamePresenter = gamePresenter;
        this.boardPresenter = boardOutputBoundary;
        this.game = new Game();
        BotFactory botbuilder = new BotFactory();
        this.bot = botbuilder.build(difficulty, 2);
    }

    @Override
    public void execute(Move move) {
        final int player = game.getTurn();
        game.playerInput(move.row, move.column);
        final int winner = game.getWinner();
        final GameOutputData gameOutputData = new GameOutputData(move.row, move.column, player, winner);
        gamePresenter.prepareView(gameOutputData);
        if (winner != 0) {
            return;
        } else {
            delay();
            botMove();
        }
    }

    private void delay() {
        try {
            TimeUnit.MILLISECONDS.sleep(250);
        } catch (InterruptedException e) {

        }
    }

    public void botMove() {
        final int player = game.getTurn();
        int[] coordinates = bot.calculateMove(game.getBoard());
        Move move = new Move(coordinates[0], coordinates[1]);
        game.playerInput(move.row, move.column);
        final int winner = game.getWinner();
        final GameOutputData gameOutputData = new GameOutputData(move.row, move.column, player, winner);
        gamePresenter.prepareView(gameOutputData);
    }

    @Override
    public void undo() {
        if (boardPresenter == null) {
            System.err.println("Board presenter is null");
            return;
        }
        // bot move
        game.undo();
        // player move
        game.undo();

        BoardOutputDecorator boardOutput = new BoardOutputDecorator(game.getBoard(), game.getTurn());
        boardPresenter.prepareView(boardOutput);
    }
}
