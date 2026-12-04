package Tutorial.view;
import Tutorial.entities.Puzzle;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class TutorialPanel extends JPanel {
    public TutorialPanel(Map<String, List<Puzzle>> puzzles) {
        setLayout(new BorderLayout());
        setSize(800, 800);
        add(new RulesPanel(), BorderLayout.NORTH);
        add(new PuzzlesPanel(puzzles), BorderLayout.CENTER);
        setVisible(true);
    }
}