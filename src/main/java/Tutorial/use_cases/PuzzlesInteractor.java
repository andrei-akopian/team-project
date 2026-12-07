package Tutorial.use_cases;
import Game.entities.Game;
import Game.use_cases.BoardOutputBoundary;
import Game.use_cases.BoardOutputDecorator;
import Game.use_cases.GameInputBoundary;
import Game.use_cases.GameOutputBoundary;
import Game.use_cases.GameOutputData;
import Game.use_cases.Move;
import Tutorial.entities.Puzzle;

public class PuzzlesInteractor implements GameInputBoundary {
    private final Game game = new Game();
    private final Puzzle puzzle;
    private final Move[] moves;
    private final GameOutputBoundary presenter;
    private final BoardOutputBoundary boardPresenter;
    private int step = 0;

    public PuzzlesInteractor(Puzzle puzzle, GameOutputBoundary presenter, BoardOutputBoundary boardPresenter) {
        this.puzzle = puzzle;
        this.moves = puzzle.getMoves();
        this.presenter = presenter;
        this.boardPresenter = boardPresenter;
    }

    /**
     * generates the starting position of the puzzle
     */
    public void initialisePosition() {
        for (Move move : puzzle.getStart()) { play(move.row, move.column); }
    }

    /**
     * makes a move
     * @param m move
     */
    private void play(int row, int column) {
        int player = game.getTurn();
        game.playerInput(row, column);
        presenter.prepareView(new GameOutputData(row, column, player, game.getWinner()));
    }

    /**
     * plays the user's move if it is correct according to the solution
     * if the puzzle is not completed, also plays the response to the user's move
     * @param move user's move
     */
    @Override
    public void execute(int row, int column) {
        if (step >= moves.length) { return; }
        if (row != moves[step].row || column != moves[step].column) { return; }
        play(row, column);
        step++;
        if (step < moves.length) {
            play(moves[step].row, moves[step].column);
            step++;
        }
    }

    /**
     * if the puzzle is not completed and not at the start,
     * then undo the last 2 moves: the user's last move and the automated response to it
     */
    @Override
    public void undo() {
        if (step <= 0 || step == moves.length) { return; }
        step -= 2;
        game.undo();
        game.undo();
        BoardOutputDecorator boardOutputDecorator = new BoardOutputDecorator(game.getBoard(),  game.getTurn());
        boardPresenter.prepareView(boardOutputDecorator);
    }
}