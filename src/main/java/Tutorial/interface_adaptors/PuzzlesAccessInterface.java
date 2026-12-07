package Tutorial.interface_adaptors;

import Tutorial.entities.Puzzle;

import java.util.List;
import java.util.Map;

public interface PuzzlesAccessInterface {
    public Map<String, List<Puzzle>> getPuzzles();
}
