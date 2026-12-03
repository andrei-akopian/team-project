package Tutorial.view;

import Tutorial.entities.Puzzle;

import javax.swing.JFrame;
import java.awt.BorderLayout;
import java.util.List;
import java.util.Map;

public class TutorialView extends JFrame {
    /**
     * creates the view for the tutorial
     * @param puzzles the map of tutorial puzzles by level
     */
    public TutorialView(Map<String, List<Puzzle>> puzzles) {
        setLayout(new BorderLayout());
        setTitle("Tutorial");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 800);
        add(new RulesPanel(), BorderLayout.NORTH);
        add(new PuzzlesPanel(puzzles), BorderLayout.CENTER);
        setVisible(true);
    }
}