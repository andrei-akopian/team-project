package Tutorial.use_cases;
import Game.entities.Game;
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
    private int step = 0;

    public PuzzlesInteractor(Puzzle puzzle, GameOutputBoundary presenter) {
        this.puzzle = puzzle;
        this.moves = puzzle.getMoves();
        this.presenter = presenter;
    }

    /**
     * generates the starting position of the puzzle
     */
    public void initialisePosition() {
        for (Move m : puzzle.getStart()) { play(m); }
    }

    /**
     * makes a move
     * @param m move
     */
    private void play(Move m) {
        int player = game.getTurn();
        game.playerInput(m);
        presenter.prepareView(new GameOutputData(m.row, m.column, player, game.getWinner()));
    }

    /**
     * plays the user's move if it is correct according to the solution
     * if the puzzle is not completed, also plays the response to the user's move
     * @param move user's move
     */
    @Override
    public void execute(Move move) {
        if (step >= moves.length) { return; }
        if (move.row != moves[step].row || move.column != moves[step].column) { return; }
        play(move);
        step++;
        if (step < moves.length) {
            play(moves[step]);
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
        Move undonemove = game.undo();
        GameOutputData gameOutputData = new GameOutputData(undonemove.row, undonemove.column, 0, 0);
        presenter.prepareView(gameOutputData);
        undonemove = game.undo();
        gameOutputData = new GameOutputData(undonemove.row, undonemove.column, 0, 0);
        presenter.prepareView(gameOutputData);
    }
}