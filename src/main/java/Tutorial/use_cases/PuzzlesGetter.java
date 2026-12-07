package Tutorial.use_cases;

import Tutorial.data.PuzzlesData;
import Tutorial.entities.Puzzle;
import Tutorial.interface_adaptors.PuzzlesAccessInterface;

import java.util.List;
import java.util.Map;

public class PuzzlesGetter implements PuzzlesAccessInterface  {
    private PuzzlesData puzzles = new PuzzlesData();

    @Override
    public Map<String, List<Puzzle>> getPuzzles() {
        return puzzles.puzzles;
    }
}
