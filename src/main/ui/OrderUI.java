// Referenced from the AlarmSystem and SimpleDrawingPlayer
// https://github.students.cs.ubc.ca/CPSC210/AlarmSystem.git
// https://docs.oracle.com/javase/tutorial/uiswing/examples/components/ScrollDemoProject/src/components/ScrollDemo.java

package ui;

import java.awt.event.ActionEvent;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.awt.*;

import javax.swing.AbstractAction;

import javax.swing.JButton;
import javax.swing.JInternalFrame;

import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.JPanel;

import model.Dish;
import model.Order;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.util.List;
import java.util.ArrayList;

/**
 * Represents the UI for managing orders in the BistroApp.
 *
 * MODIFIES: The graphical user interface (GUI) components and order data
 * EFFECTS: Creates and displays an internal frame for managing orders,
 * including buttons to view, save, load, and modify orders.
 */
public class OrderUI extends JInternalFrame {
    private static final int WIDTH = 700;
    private static final int HEIGHT = 400;
    private static final int LOC = 100;
    private static final String JSON_STORE = "./data/order.json";
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private Order od;
    private JTextArea orderStatus;
    private String name;
    private Dish dish;
    private Dish dish1;
    private Dish dish2;
    private Dish dish3;
    private List<Dish> dishs;

    /**
     * Constructs an OrderUI instance for a given order and attaches it to a parent
     * component.
     *
     * REQUIRES: od != null && parent != null
     * MODIFIES: this
     * EFFECTS: Initializes the order UI with buttons and a scrollable text area
     * for managing the specified order.
     *
     * @param od     The order associated with this UI
     * @param parent The parent component to which this UI is attached
     * @throws FileNotFoundException If the JSON store file cannot be accessed
     */
    public OrderUI(Order od, Component parent) throws FileNotFoundException {
        super(od.getName() + "'s order", true, true, false, false);
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);

        dish = new Dish("ChickenBurger");
        dish1 = new Dish("FishBurger");
        dish2 = new Dish("ChickenWrap");
        dish3 = new Dish("Hamburger");
        dishs = new ArrayList<>();
        this.od = od;
        name = od.getName();

        orderStatus();

        getCp();

        setSize(WIDTH, HEIGHT);
        setPosition(parent);
        setVisible(true);
    }

    /**
     * Initializes the text area for displaying order status.
     *
     * MODIFIES: this
     * EFFECTS: Creates a non-editable text area for order status updates.
     */
    private void orderStatus() {
        orderStatus = new JTextArea();
        orderStatus.setEditable(false);
    }

    /**
     * Configures and adds buttons for order operations to the UI.
     *
     * MODIFIES:  this
     * EFFECTS: Adds buttons for placing orders and a scrollable panel
     *          to the content pane of this frame.
     */
    private void getCp() {
        JButton orderButtom = new JButton(new OrderNow(dish));
        JButton orderButtom1 = new JButton(new OrderNow(dish1));
        JButton orderButtom2 = new JButton(new OrderNow(dish2));
        JButton orderButtom3 = new JButton(new OrderNow(dish3));

        Container cp = getContentPane();

        cp.add(orderButtom, BorderLayout.PAGE_START);
        cp.add(orderButtom1, BorderLayout.LINE_START);
        cp.add(orderButtom2, BorderLayout.LINE_END);
        cp.add(orderButtom3, BorderLayout.PAGE_END);

        JScrollPane scrollPane = getScrollPane();

        cp.add(scrollPane, BorderLayout.CENTER);
    }

    /**
     * Creates and configures a scrollable pane for order-related operations.
     *
     * MODIFIES:  this
     * EFFECTS: Creates a scroll pane containing buttons for viewing, saving, loading,
     *          and removing orders, as well as a text area for displaying order information.
     *
     * @return A JScrollPane containing the UI components
     */
    private JScrollPane getScrollPane() {
        JPanel panel = new JPanel(new BorderLayout());
        JButton removeRecentOrder = new JButton(new RemoveRecentOrder());
        JButton viewOrder = new JButton(new ViewOrder());
        JButton saveOrder = new JButton(new SaveOrder());
        JButton loadOrder = new JButton(new LoadOrder());
        panel.add(new JTextArea());
        panel.add(new JPanel(new BorderLayout(10, 20)) {
            {
                add(orderStatus);
                add(removeRecentOrder, BorderLayout.EAST);
                add(viewOrder, BorderLayout.SOUTH);
                add(saveOrder, BorderLayout.WEST);
                add(loadOrder, BorderLayout.NORTH);

            }
        }, BorderLayout.PAGE_START);
        JScrollPane scrollPane = new JScrollPane(panel);
        return scrollPane;
    }

    /**
     * Action to save the current order to a JSON file.
     *
     * MODIFIES:  JSON_STORE
     * EFFECTS: Writes the current order to the specified JSON file.
     */
    private class SaveOrder extends AbstractAction {

        SaveOrder() {
            super("Save the order");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                jsonWriter.open();
                jsonWriter.write(od);
                jsonWriter.close();
            } catch (FileNotFoundException y) {
                System.out.println("Unable to write to file: " + JSON_STORE);
            }

        }
    }

    /**
     * Action to load an order from a JSON file.
     *
     * MODIFIES: this, od
     * EFFECTS: Loads an order from the specified JSON file and updates the UI with its contents.
     */
    private class LoadOrder extends AbstractAction {

        LoadOrder() {
            super("Load the order");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            orderStatus.setText("");
            try {
                od = jsonReader.read();
                if (od.getName().equals(name)) {
                    String nexts = "";

                    for (Dish next : od.getDishes()) {
                        nexts = next.getName();
                        orderStatus.setText(orderStatus.getText() + " \n" + nexts);
                    }

                }

            } catch (IOException y) {
                System.out.println("Unable to read from file: " + JSON_STORE);
            }

        }
    }

    /**
     * Action to view the receipt of the current order.
     *
     * MODIFIES:  orderStatus
     * EFFECTS: Appends the final price of the current order to the order status text area.
     */
    private class ViewOrder extends AbstractAction {

        ViewOrder() {
            super("View the receipt");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            String fn = String.format("%.2f", od.getFinalPrice());

            orderStatus.setText(orderStatus.getText() + " \n" + fn);

        }
    }

    /**
     * Action to remove the most recently added dish from the current order.
     *
     * MODIFIES: this
     * EFFECTS: Removes the most recent dish from the order and updates the order status text area.
     */
    private class RemoveRecentOrder extends AbstractAction {

        RemoveRecentOrder() {
            super("remove the recent order");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            int orderSize;
            String nexts = "";
            orderStatus.setText("");
            dishs = od.getDishes();
            orderSize = dishs.size();

            if (orderSize >= 1) {
                od.deleteOrder(dishs.get(orderSize - 1));

                for (Dish next : od.getDishes()) {
                    nexts = next.getName();

                    orderStatus.setText(orderStatus.getText() + " \n" + nexts);

                }

            }

        }
    }

    // private class removeRecentOrder extends AbstractAction {

    // removeRecentOrder() {
    // super("remove the whole order");
    // }

    // @Override
    // public void actionPerformed(ActionEvent e) {
    // String nexts = "";
    // if (dishs.size() >= 1) {

    // dishs.remove(0);

    // for (Dish next : dishs) {
    // nexts = next.getName();

    // }
    // orderStatus.setText(orderStatus.getText() + " \n" + nexts);

    // }

    // }
    // }


    /**
     * Positions this order UI relative to the parent component.
     *
     * REQUIRE: parent != null
     * MODIFIES:  this
     * EFFECTS: Sets the location of the UI within the parent component.
     *
     * @param parent The parent component to which this UI is attached
     */
    private void setPosition(Component parent) {
        setLocation(LOC / 2, parent.getHeight() / 2 - LOC);
    }


    /**
     * Action to add a specified dish to the current order.
     *
     * MODIFIES: od, orderStatus
     * EFFECTS: Adds the specified dish to the order and updates the order status text area.
     */
    private class OrderNow extends AbstractAction {
        Dish dish = new Dish("Hambuerger");

        OrderNow(Dish dish) {
            super(dish.getName());
            this.dish = new Dish(dish.getName());
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            String nexts = "";
            od.addDish(new Dish(dish.getName()));

            for (Dish next : od.getDishes()) {
                nexts = next.getName();
            }

            orderStatus.setText(orderStatus.getText() + " \n" + nexts);

        }
    }
}
