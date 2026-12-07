package Tutorial.view;

import javax.swing.JPanel;
import java.awt.BorderLayout;

public class TutorialPanel extends JPanel {
    public TutorialPanel() {
        setLayout(new BorderLayout());
        setSize(800, 800);
        add(new RulesPanel(), BorderLayout.NORTH);
        add(new PuzzlesPanel(), BorderLayout.CENTER);
        setVisible(true);
    }
}