package Tutorial.use_cases;

import Tutorial.data.PuzzlesData;
import Tutorial.entities.Puzzle;
import Tutorial.interface_adaptors.PuzzlesAccessInterface;
import Tutorial.interface_adaptors.PuzzlesAccessUseCase;

import java.util.List;
import java.util.Map;

public class PuzzlesGetter implements PuzzlesAccessUseCase {
    private PuzzlesAccessInterface puzzles;

    public PuzzlesGetter(PuzzlesAccessInterface puzzles) {
        this.puzzles = puzzles;
    }

    @Override
    public Map<String, List<Puzzle>> getPuzzles() {
        return puzzles.getPuzzles();
    }
}
