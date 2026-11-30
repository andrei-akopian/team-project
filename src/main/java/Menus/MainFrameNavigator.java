package Menus;

import interface_adapter.navigation.ViewNavigator;
import java.awt.Window;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/** Adapts account navigation to the existing MainFrame containing a panel. */
public class MainFrameNavigator implements ViewNavigator {
    private final JPanel view;

    /**
     * Locates the main window containing the supplied panel when navigation is requested.
     * @param view account panel to configure or locate in its window
     */
    public MainFrameNavigator(JPanel view) {
        this.view = view;
    }

    /** {@inheritDoc} */
    @Override
    public void showView(String viewName) {
        Window window = SwingUtilities.getWindowAncestor(view);
        if (window instanceof MainFrame) {
            ((MainFrame) window).showView(viewName);
        }
    }
}
