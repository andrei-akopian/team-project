package Tutorial.view;

import Tutorial.entities.Puzzle;
import Tutorial.interface_adaptors.PuzzlesAccessInterface;
import Tutorial.interface_adaptors.PuzzlesAccessUseCase;
import Tutorial.use_cases.PuzzlesGetter;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import java.awt.CardLayout;
import java.awt.Component;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PuzzlesPanel extends JPanel {
    private final PuzzleOpener opener = new PuzzleOpener();
    private final PuzzlesAccessUseCase puzzlesAccess;

    /**
     * creates the panel where the user can access puzzles
     * */
    public PuzzlesPanel(PuzzlesAccessUseCase puzzlesAccess) {
        this.puzzlesAccess = puzzlesAccess;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("Puzzles", SwingConstants.CENTER);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        JTextArea description = new JTextArea(
                "Train to master the game by solving these puzzles! "
                        + "Find the unique optimal winning sequence of moves for black."
        );
        description.setEditable(false);
        description.setMaximumSize(description.getPreferredSize());

        JPanel puzzleSelection = new JPanel(new CardLayout());
        puzzleSelection.add(new JPanel(), "Select Level");
        List<String> names = new ArrayList<>();
        names.add("Select Level");
        Map<String, List<Puzzle>> puzzles = this.puzzlesAccess.getPuzzles();
        for (Map.Entry<String, List<Puzzle>> e : puzzles.entrySet()) {
            JPanel level = new JPanel();
            for (Puzzle p : e.getValue()) {
                JButton b = new JButton(p.getName());
                b.addActionListener(ev -> opener.open(p));
                level.add(b);
            }
            puzzleSelection.add(level, e.getKey());
            names.add(e.getKey());
        }

        CardLayout levelCards = (CardLayout) puzzleSelection.getLayout();
        JComboBox<String> levelSelection = new JComboBox<String>(names.toArray(new String[0]));
        levelSelection.addActionListener(e -> {
            String selected = (String) levelSelection.getSelectedItem();
            levelCards.show(puzzleSelection, selected);
        });
        levelSelection.setMaximumSize(levelSelection.getPreferredSize());

        add(title);
        add(description);
        add(Box.createVerticalStrut(10));
        add(levelSelection);
        add(Box.createVerticalStrut(10));
        add(puzzleSelection);
        setBorder(BorderFactory.createEmptyBorder(0, 100, 300, 100));
    }
}