package Game.use_cases;

public interface GameInputBoundary {
    void execute(int row, int column);
    void undo();
}
