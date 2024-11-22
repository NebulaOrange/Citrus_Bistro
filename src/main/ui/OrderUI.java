// Referenced from the AlarmSystem and SimpleDrawingPlayer
// https://github.students.cs.ubc.ca/CPSC210/AlarmSystem.git
// https://docs.oracle.com/javase/tutorial/uiswing/examples/components/ScrollDemoProject/src/components/ScrollDemo.java

package ui;

import java.awt.event.ActionEvent;
import java.awt.*;

import javax.swing.AbstractAction;

import javax.swing.JButton;
import javax.swing.JInternalFrame;

import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.JPanel;

import model.Dish;
import model.Order;
import java.util.List;
import java.util.ArrayList;

public class OrderUI extends JInternalFrame {
    private static final int WIDTH = 500;
    private static final int HEIGHT = 300;
    private static final int LOC = 100;
    private static int orderCount = 0;
    private Order od;
    private JTextArea orderStatus;
    private String name;
    private Dish dish;
    private Dish dish1;
    private Dish dish2;
    private Dish dish3;
    private List<Dish> dishs;

    public OrderUI(Order od, Component parent) {
        super(od.getName() + "'s order", true, true, false, false);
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
        orderCount++;
        setVisible(true);
    }

    private void orderStatus() {
        orderStatus = new JTextArea();
        orderStatus.setEditable(true);
        orderStatus.setAlignmentX(CENTER_ALIGNMENT);
    }

    private void getCp() {
        JButton orderButtom = new JButton(new orderNow(dish));
        JButton orderButtom1 = new JButton(new orderNow(dish1));
        JButton orderButtom2 = new JButton(new orderNow(dish2));
        JButton orderButtom3 = new JButton(new orderNow(dish3));

        Container cp = getContentPane();

        cp.add(orderButtom, BorderLayout.PAGE_START);
        cp.add(orderButtom1, BorderLayout.LINE_START);
        cp.add(orderButtom2, BorderLayout.LINE_END);
        cp.add(orderButtom3, BorderLayout.PAGE_END);

        JScrollPane scrollPane = getScrollPane();

        cp.add(scrollPane, BorderLayout.CENTER);
    }

    private JScrollPane getScrollPane() {
        JPanel panel = new JPanel(new BorderLayout());
        JButton removeRecentOrder = new JButton(new removeRecentOrder());
        panel.add(new JTextArea());
        panel.add(new JPanel(new GridLayout(1, 0)) {
            {
                add(orderStatus);
                add(removeRecentOrder);
            }
        }, BorderLayout.PAGE_START);
        JScrollPane scrollPane = new JScrollPane(panel);
        return scrollPane;
    }

    private class removeRecentOrder extends AbstractAction {

        removeRecentOrder() {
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

    //     removeRecentOrder() {
    //         super("remove the whole order");
    //     }

    //     @Override
    //     public void actionPerformed(ActionEvent e) {
    //         String nexts = "";
    //         if (dishs.size() >= 1) {

    //             dishs.remove(0);

    //             for (Dish next : dishs) {
    //                 nexts = next.getName();
                    
    //             }
    //             orderStatus.setText(orderStatus.getText() + " \n" + nexts);

                
    //         }

    //     }
    // }

    private void setPosition(Component parent) {
        setLocation(LOC * orderCount, parent.getHeight() / 2 + LOC * orderCount / 5);
    }

    private class orderNow extends AbstractAction {
        Dish dish = new Dish("Hambuerger");

        orderNow(Dish dish) {
            super(dish.getName());
            this.dish = new Dish(dish.getName());
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            String nexts = "";
            od.addDish(new Dish(dish.getName()));
            //dish.updatePrice();
            //dishs.add(dish);

            for (Dish next : od.getDishes()) {
                nexts = next.getName();
            }

            orderStatus.setText(orderStatus.getText() + " \n" + nexts);

        }
    }
}
