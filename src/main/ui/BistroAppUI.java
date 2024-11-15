// Referenced from the AlarmSystem and SimpleDrawingPlayer
// https://github.students.cs.ubc.ca/CPSC210/AlarmSystem.git
// https://github.students.cs.ubc.ca/CPSC210/SimpleDrawingPlayer-Starter.git

package ui;

import javax.swing.*;
import java.util.List;
import java.util.ArrayList;
import model.*;
import java.awt.*;

/**
 * Represents application's main window frame.
 */

public class BistroAppUI extends JFrame {
    public static final int WIDTH = 1000;
    public static final int HEIGHT = 700;
    private List<Dish> dishs;

    public BistroAppUI() {
        super("BistroApp");
        initializeFields();
        initializeGraphics();
        createButton();
    }

    private void createButton() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createButton'");
    }

    private void initializeGraphics() {
        setLayout(new BorderLayout());
        setMinimumSize(new Dimension(WIDTH, HEIGHT));
    }

    // MODIFIES: this
    // EFFECTS: instantiates dishs with ArrayList
    // this method is called by the BistroAppUI constructor
    private void initializeFields() {
        dishs = new ArrayList<Dish>();
    }
}
