package Tutorial.data;

import Tutorial.entities.Puzzle;
import Tutorial.interface_adaptors.PuzzlesAccessInterface;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Object storing the data for each puzzle.
 */
public class PuzzlesData implements PuzzlesAccessInterface {
    public final Map<String, List<Puzzle>> puzzles = new LinkedHashMap<>();

    /**
     * Creates the puzzle objects representing the puzzles and stores them in a map.
     */
    public PuzzlesData() {
        puzzles.put("Beginner", new ArrayList<>());
        puzzles.put("Intermediate", new ArrayList<>());
        puzzles.put("Advanced", new ArrayList<>());

        addPuzzle1();
        addPuzzle2();
        addPuzzle3();
        addPuzzle4();
        addPuzzle5();
    }

    public Map<String, List<Puzzle>> getPuzzles() {
        return puzzles;
    }

    private void add(Puzzle puzzle) {
        puzzles.get(puzzle.getLevel()).add(puzzle);
    }

    private void addPuzzle1() {
        int[][] start = {
                {0, 7}, {0, 8}, {1, 7}, {1, 8},
                {2, 7}, {2, 8}, {3, 7}, {3, 8}
        };
        int[][] moves = {{4, 7}};
        add(new Puzzle("Winning", "Beginner", start, moves));
    }

    private void addPuzzle2() {
        int[][] start = {
                {5, 11}, {5, 10}, {6, 10}, {7, 10}, {8, 11}, {9, 10},
                {8, 9}, {9, 9}, {7, 9}, {7, 8}, {8, 8}, {6, 8}, {8, 7}, {7, 7},
                {8, 6}, {6, 7}, {8, 4}, {9, 6}, {10, 6}, {10, 7}
        };
        int[][] moves = {{4, 12}};
        add(new Puzzle("Sneaky Sixes", "Beginner", start, moves));
    }

    private void addPuzzle3() {
        int[][] start = {
                {6, 9}, {4, 11}, {7, 8}, {4, 10}, {8, 7}, {4, 9}
        };
        int[][] moves = {{9, 6}, {10, 5}, {5, 10}};
        add(new Puzzle("Fork", "Intermediate", start, moves));
    }

    private void addPuzzle4() {
        int[][] start = {
                {6, 5}, {0, 3}, {4, 6}, {1, 4}, {5, 6}, {3, 6}, {7, 6},
                {4, 7}, {6, 7}, {5, 8}, {6, 8}, {6, 9}, {7, 10}, {7, 7}
        };
        int[][] moves = {{6, 6}, {8, 6}, {6, 4}};
        add(new Puzzle("Bluff", "Intermediate", start, moves));
    }

    private void addPuzzle5() {
        int[][] start = {
                {6, 6}, {5, 6}, {5, 7}, {4, 6}, {5, 8}, {5, 4},
                {5, 10}, {6, 9}, {8, 8}, {7, 9}, {9, 7}, {8, 9},
                {9, 8}, {10, 8}, {4, 5}, {6, 10}, {8, 10}, {4, 12}
        };
        int[][] moves = {
                {9, 9}, {5, 9}, {4, 9}, {5, 11}, {3, 13},
                {9, 10}, {7, 7}, {5, 5}, {10, 10}
        };
        add(new Puzzle("Threats", "Advanced", start, moves));
    }
}