// Referenced from the AlarmSystem and SimpleDrawingPlayer
// https://github.students.cs.ubc.ca/CPSC210/AlarmSystem.git

package ui;

import java.awt.Component;

import javax.swing.JInternalFrame;

/**
 * Represents the menu user interface as an internal frame.
 * 
 * MODIFIES:  The graphical user interface (GUI) components
 * EFFECTS: Creates and displays an internal frame that represents the menu,
 *          positioned relative to its parent component.
 */
public class MenuUI extends JInternalFrame {
    private static final int WIDTH = 175;
    private static final int HEIGHT = 250;
    private Component theParent;

    /**
     * Constructor
     * 
     * @param r      the remote control
     * @param parent the parent component
     */
    public MenuUI(Component parent) {
        super("Menu", false, false, false, false);

        theParent = parent;

        toFront();
        setSize(WIDTH, HEIGHT);
        setPosition(parent);
        setVisible(true);
    }

    /**
     * Sets the position of this remote control UI relative to parent component
     * 
     * @param parent the parent component
     */
    private void setPosition(Component parent) {
        setLocation(parent.getWidth() - getWidth(), 0);
    }
}
