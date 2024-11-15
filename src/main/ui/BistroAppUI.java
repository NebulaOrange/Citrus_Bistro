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

    // starts the application
	public static void main(String[] args) {
		new BistroAppUI();
	}

    // MODIFIES: this
    // EFFECTS: draws the JFrame window where this BistroAppUI will operate
    private void initializeGraphics() {
        desktop = new JDesktopPane();
		desktop.addMouseListener(new DesktopFocusAction());
		controlPanel = new JInternalFrame("Order Panel", true, false, false, false);
		controlPanel.setLayout(new BorderLayout());

        setContentPane(desktop);
		setTitle("CPSC 210: BistTroApp");
		setSize(WIDTH, HEIGHT);

        controlPanel.pack();
		controlPanel.setVisible(true);
		desktop.add(controlPanel);

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		centreOnScreen();
		setVisible(true);
    }


    // MODIFIES: this
    // EFFECTS: instantiates dishs with ArrayList
    // this method is called by the BistroAppUI constructor
    private void initializeFields() {
        dishs = new ArrayList<Dish>();
    }

    /**
	 * Represents action to be taken when user clicks desktop
	 * to switch focus. (Needed for key handling.)
	 */
	private class DesktopFocusAction extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			BistroAppUI.this.requestFocusInWindow();
		}
	}


    /**
	 * Helper to centre main application window on desktop
	 */
	private void centreOnScreen() {
		int width = Toolkit.getDefaultToolkit().getScreenSize().width;
		int height = Toolkit.getDefaultToolkit().getScreenSize().height;
		setLocation((width - getWidth()) / 2, (height - getHeight()) / 2);
	}
	
}
