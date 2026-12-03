package Tutorial;

import Tutorial.data.PuzzlesData;
import Tutorial.view.TutorialView;

import javax.swing.SwingUtilities;

public class Main {
    static void main() {
        SwingUtilities.invokeLater(() -> new TutorialView(new PuzzlesData().getPuzzles()));
    }
}