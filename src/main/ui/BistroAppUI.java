// Referenced from the AlarmSystem and SimpleDrawingPlayer
// https://github.students.cs.ubc.ca/CPSC210/AlarmSystem.git
// https://github.students.cs.ubc.ca/CPSC210/SimpleDrawingPlayer-Starter.git
// https://www.freepik.com/free-vector/hand-drawn-kawaii-food-collection_26386716.htm#fromView=keyword&page=1&position=15&uuid=f34b0e54-2ba1-460d-82ee-a14e50682f0a&new_detail=true

package ui;

import javax.swing.*;
import java.util.List;
import java.util.ArrayList;
import model.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;


/**
 * Represents application's main window frame.
 */

public class BistroAppUI extends JFrame {
    public static final int WIDTH = 800;
    public static final int HEIGHT = 800;
    private List<Dish> dishs;
    private Order order;
    private JDesktopPane desktop;
    private JInternalFrame controlPanel;
    private String name;
    
    
    /**
     * Constructs the BistroAppUI window and initializes its components.
     * 
     * MODIFIES: this
     * EFFECTS: Initializes and sets up fields, graphics, menu, and button panel
     */
    public BistroAppUI() {
        super("BistroApp");
        initializeFields();
        initializeGraphics();
        menu();
        addButtonPanel();

    }

    /**
     * Initializes and adds the main menu interface to the application.
     * 
     * MODIFIES: this
     * EFFECTS:  Creates and adds the main menu interface to the desktop pane
     */
    private void menu() {
        addMenu();   
    }

    /**
     * Adds user interface for remote to the system.
     * 
     * @param r the remote control
     */
    private void addMenu() {
        MenuUI menuUI = new MenuUI(this);
        desktop.add(menuUI);
        menuUI.toFront();
        setVisible(true);

        MenuInfoUI menuInfo = new MenuInfoUI();

        menuUI.add(menuInfo, BorderLayout.NORTH);
       
    }

    /**
     * Helper to add control buttons.
     */
    private void addButtonPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 2));
        buttonPanel.add(new JButton(new PlaceOrder()));
        // buttonPanel.add(new JButton(new RemoveDishs()));
        // buttonPanel.add(new JButton(new AddDishs()));
        // buttonPanel.add(new JButton(new DisarmAction()));
        // buttonPanel.add(new JButton(new AddSensorAction()));
        // buttonPanel.add(new JButton(new ClearLogAction()));
        // buttonPanel.add(new JButton(new PrintLogAction()));
        // buttonPanel.add(createPrintCombo());

        controlPanel.add(buttonPanel, BorderLayout.WEST);
    }

    // MODIFIES: this
    // EFFECTS: draws the JFrame window where this BistroAppUI will operate
    private void initializeGraphics() {
        desktop = new JDesktopPane();
        desktop.addMouseListener(new DesktopFocusAction());
        controlPanel = new JInternalFrame("Order Panel", false, false, false, false);
        controlPanel.setLayout(new BorderLayout());

        setContentPane(desktop);
        setTitle("CPSC 210: BistTroApp");
        setSize(WIDTH, HEIGHT);

        controlPanel.pack();
        controlPanel.setVisible(true);
        controlPanel.setSize(200, 150);
        desktop.add(controlPanel);

        getImageLabel();
        

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        centreOnScreen();
        //setVisible(true);
        
    }

    /**
     * Adds an image label to the desktop pane.
     * 
     * REQUIRE: An image file at "./data/7186445.jpg" must exist
     * MODIFIES: this
     * EFFECTS:  Scales the image and adds it to the desktop as a label
     */
    private void getImageLabel() {
        ImageIcon cutie = new ImageIcon("./data/7186445.jpg");
        Image image = cutie.getImage();
        Image scimg = image.getScaledInstance(800, 800,  Image.SCALE_SMOOTH);

        cutie = new ImageIcon(scimg);
        JLabel imageLabel = new JLabel(cutie);
        
        imageLabel.setVisible(true);
        imageLabel.setSize(800,800);
        
        
        desktop.add(imageLabel);
        
    }

    // MODIFIES: this
    // EFFECTS: instantiates dishs with ArrayList
    // this method is called by the BistroAppUI constructor
    private void initializeFields() {
        name = "";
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

    // starts the application
    public static void main(String[] args) {
        new BistroAppUI();
    }


    /**
     * Represents the action to be taken when the user places an order.
     * 
     * MODIFIES: this
     * EFFECTS:  Prompts the user for their name, creates a new order, and adds it to the desktop
     */
    private class PlaceOrder extends AbstractAction {

        PlaceOrder() {
            super("Place a order");

        }

        @Override
        public void actionPerformed(ActionEvent e) {
            name = JOptionPane.showInputDialog(null,
                    "What's your name?",
                    "Enter your name",
                    JOptionPane.QUESTION_MESSAGE);
            try {
                if (name != null) {
                    Order od = new Order(name);
                    OrderUI ui = new OrderUI(od, BistroAppUI.this);
                    //desktop.add(new OrderUI(od, BistroAppUI.this));
                    desktop.add(ui);
                    ui.toFront();

                }
            } catch (IOException y) {
                JOptionPane.showMessageDialog(null, y.getMessage(), "System Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
