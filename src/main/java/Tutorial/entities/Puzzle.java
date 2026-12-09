package Tutorial.entities;

/**
 * Stores the information to represent a puzzle
 */
public class Puzzle {
    private final String name;
    private final String level;
    private final int[][] start;
    private final int[][] moves;

    /**
     * Creates a puzzle object
     * @param name name of the puzzle
     * @param level level of difficulty of puzzle
     * @param start row and column coordinates to initialize the puzzle
     * @param moves row and column coordinates for the solution of the puzzle
     */
    public Puzzle(String name, String level, int[][] start, int[][] moves) {
        this.start = copyCoordinates(start);
        this.moves = copyCoordinates(moves);
        this.name = name;
        this.level = level;
    }

    /**
     * Gets the starting sequence of moves to initialise the puzzle
     * @return row and column coordinates to start the puzzle
     */
    public int[][] getStart() {
        return copyCoordinates(start);
    }

    /**
     * Gets the solution sequence of moves for the puzzle
     * @return row and column coordinates for player and response moves
     */
    public int[][] getMoves() {
        return copyCoordinates(moves);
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

    private static int[][] copyCoordinates(int[][] coordinates) {
        int[][] copy = new int[coordinates.length][];
        for (int i = 0; i < coordinates.length; i++) {
            copy[i] = coordinates[i].clone();
        }
        return copy;
    }
}