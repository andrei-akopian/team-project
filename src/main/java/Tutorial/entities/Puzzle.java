package Tutorial.entities;
import Game.use_cases.Move;

/**
 * Stores the information to represent a puzzle
 */
public class Puzzle {
    private final String name;
    private final String level;
    private final Move[] start;
    private final Move[] moves;

    /**
     * Creates a puzzle object
     * @param name name of the puzzle
     * @param level level of difficulty of puzzle
     * @param start sequence of moves to initialize the puzzle
     * @param moves sequence of moves for the solution of the puzzle
     */
    public Puzzle(String name, String level, Move[] start, Move[] moves) {
        this.start = start;
        this.moves = moves;
        this.name = name;
        this.level = level;
    }

    /**
     * Gets the starting sequence of moves to initialise the puzzle
     * @return array of moves to start the puzzle
     */
    public Move[] getStart() {
        return start.clone();
    }

    /**
     * Gets the solution sequence of moves for the puzzle
     * @return array of player and response moves
     */
    public Move[] getMoves() {
        return moves.clone();
    }

    /**
     * Gets the name of the puzzle
     * @return name of puzzle
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the difficulty level of the puzzle
     * @return difficulty level of puzzle
     */
    public String getLevel() {
        return level;
    }
}