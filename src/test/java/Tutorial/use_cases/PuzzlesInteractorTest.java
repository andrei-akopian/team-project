package Tutorial.use_cases;

import Game.use_cases.GameOutputBoundary;
import Game.use_cases.GameOutputData;
import Game.use_cases.BoardOutputBoundary;
import Game.use_cases.BoardOutputDecorator;
import Game.use_cases.Move;
import Tutorial.entities.Puzzle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PuzzlesInteractorTest {
    private RecordingPresenter presenter;

    @BeforeEach
    void setUp() {
        presenter = new RecordingPresenter();
    }

    @Test
    void initialisesStartingPositionInSequence() {
        Puzzle puzzle = puzzle(
                new Move[]{new Move(0, 0), new Move(0, 1)},
                new Move[]{});

        new PuzzlesInteractor(puzzle, presenter, presenter).initialisePosition();

        assertEquals(2, presenter.results.size());
        assertOutput(presenter.results.get(0), 0, 0, 1, 0);
        assertOutput(presenter.results.get(1), 0, 1, 2, 0);
    }

    @Test
    void wrongMoveProducesNoOutputOrProgress() {
        PuzzlesInteractor interactor = interactor(
                new Move[]{}, new Move[]{new Move(1, 1), new Move(1, 2)});

        interactor.execute(new Move(8, 8));

        assertTrue(presenter.results.isEmpty());
        interactor.undo();
        assertTrue(presenter.results.isEmpty());
    }

    @Test
    void correctMoveAutomaticallyPlaysResponseMove() {
        PuzzlesInteractor interactor = interactor(
                new Move[]{},
                new Move[]{new Move(1, 1), new Move(1, 2)});

        interactor.execute(new Move(1, 1));

        assertEquals(2, presenter.results.size());
        assertOutput(presenter.results.get(0), 1, 1, 1, 0);
        assertOutput(presenter.results.get(1), 1, 2, 2, 0);
    }

    @Test
    void ignoresMovesAfterPuzzleIsComplete() {
        PuzzlesInteractor interactor = interactor(
                new Move[]{},
                new Move[]{new Move(1, 1)});

        interactor.execute(new Move(1, 1));
        interactor.execute(new Move(2, 2));

        assertEquals(1, presenter.results.size());
        assertOutput(presenter.results.get(0), 1, 1, 1, 0);
    }

    @Test
    void undoDoesNothingAfterPuzzleIsComplete() {
        PuzzlesInteractor interactor = interactor(
                new Move[]{},
                new Move[]{new Move(1, 1), new Move(1, 2)});

        interactor.execute(new Move(1, 1));
        interactor.undo();

        assertEquals(2, presenter.results.size());
        assertOutput(presenter.results.get(0), 1, 1, 1, 0);
        assertOutput(presenter.results.get(1), 1, 2, 2, 0);

        interactor.execute(new Move(1, 1));
        assertEquals(2, presenter.results.size());
    }

    @Test
    void undoDoesNothingBeforeAnyMove() {
        PuzzlesInteractor interactor = interactor(
                new Move[]{},
                new Move[]{new Move(1, 1), new Move(1, 2)});

        interactor.undo();
        assertTrue(presenter.results.isEmpty());
    }

    private PuzzlesInteractor interactor(Move[] start, Move[] moves) {
        return new PuzzlesInteractor(puzzle(start, moves), presenter, presenter);
    }

    private Puzzle puzzle(Move[] start, Move[] moves) {
        return new Puzzle("Test", "Beginner", start, moves);
    }

    private void assertOutput(GameOutputData output,
                              int row,
                              int column,
                              int player,
                              int winner) {
        assertEquals(row, output.getRow());
        assertEquals(column, output.getColumn());
        assertEquals(player, output.getPlayer());
        assertEquals(winner, output.getWinner());
    }

    private static class RecordingPresenter implements GameOutputBoundary, BoardOutputBoundary {
        private final List<GameOutputData> results = new ArrayList<>();

        @Override
        public void prepareView(GameOutputData gameOutputData) {
            results.add(gameOutputData);
        }

        @Override
        public void prepareView(BoardOutputDecorator boardOutputDecorator) {
        }
    }
}
