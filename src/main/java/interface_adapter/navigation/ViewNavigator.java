package interface_adapter.navigation;

/** Switches between views already registered in the main window. */
public interface ViewNavigator {
    /**
     * Shows a panel registered under the supplied name.
     * @param viewName name of a panel registered in the main window
     */
    void showView(String viewName);
}
