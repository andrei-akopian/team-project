package account;

import java.awt.Component;
import java.awt.Container;
import javax.swing.JButton;

/** Finds Swing components for account UI tests; assertions use JUnit directly. */
public class AccountTestSupport {
    /**
     * Finds a component by its test name.
     * @param parent container to search
     * @param name component name
     * @return matching component, or null if it is absent
     */
    public static Component find(Container parent, String name) {
        for (Component child : parent.getComponents()) {
            if (name.equals(child.getName())) {
                return child;
            }
            if (child instanceof Container) {
                Component result = find((Container) child, name);
                if (result != null) {
                    return result;
                }
            }
        }
        return null;
    }

    /**
     * Finds a button using its visible text.
     * @param parent container to search
     * @param text button text
     * @return matching button, or null if it is absent
     */
    public static JButton findButton(Container parent, String text) {
        for (Component child : parent.getComponents()) {
            if (child instanceof JButton && text.equals(((JButton) child).getText())) {
                return (JButton) child;
            }
            if (child instanceof Container) {
                JButton result = findButton((Container) child, text);
                if (result != null) {
                    return result;
                }
            }
        }
        return null;
    }
}
