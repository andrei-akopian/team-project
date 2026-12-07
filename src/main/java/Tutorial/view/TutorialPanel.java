package Tutorial.view;

import Tutorial.interface_adaptors.PuzzlesAccessInterface;
import Tutorial.use_cases.PuzzlesGetter;

import javax.swing.JPanel;
import java.awt.BorderLayout;

public class TutorialPanel extends JPanel {
    private final PuzzlesAccessInterface puzzles;
    public TutorialPanel(PuzzlesAccessInterface puzzles) {
        this.puzzles = puzzles;
        setLayout(new BorderLayout());
        setSize(800, 800);
        add(new RulesPanel(), BorderLayout.NORTH);
        add(new PuzzlesPanel(new PuzzlesGetter(this.puzzles)), BorderLayout.CENTER);
        setVisible(true);
    }
}