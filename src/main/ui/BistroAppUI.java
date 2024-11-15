// Referenced from the AlarmSystem and SimpleDrawingPlayer
// https://github.students.cs.ubc.ca/CPSC210/AlarmSystem.git
// https://github.students.cs.ubc.ca/CPSC210/SimpleDrawingPlayer-Starter.git

package ui;

import javax.swing.*;
import java.util.List;
import java.util.ArrayList;
import model.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Represents application's main window frame.
 */

public class BistroAppUI extends JFrame {
    public static final int WIDTH = 1000;
    public static final int HEIGHT = 700;
    private List<Dish> dishs;
    private Order order;
	private KeyPad kp;
	private JComboBox<String> printCombo;
	private JDesktopPane desktop;
	private JInternalFrame controlPanel;

    public BistroAppUI() {
        super("BistroApp");
        initializeFields();
        initializeGraphics();

    }

    // MODIFIES: this
    // EFFECTS: draws the JFrame window where this BistroAppUI will operate
    private void initializeGraphics() {
        setLayout(new BorderLayout());
        setMinimumSize(new Dimension(WIDTH, HEIGHT));
        createButton();
    }

    private void createButton() {
        JPanel dishArea = new JPanel();
        dishArea.setLayout(new GridLayout(0,1));
		dishArea.setSize(new Dimension(0, 0));
		add(dishArea, BorderLayout.SOUTH);
        
        
    
    }

    // MODIFIES: this
    // EFFECTS: instantiates dishs with ArrayList
    // this method is called by the BistroAppUI constructor
    private void initializeFields() {
        dishs = new ArrayList<Dish>();
    }
}
