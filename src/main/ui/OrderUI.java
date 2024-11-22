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
    private static final int WIDTH = 750;
    private static final int HEIGHT = 400;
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
        orderStatus.setEditable(false);
    }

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

    private JScrollPane getScrollPane() {
        JPanel panel = new JPanel(new BorderLayout());
        JButton removeRecentOrder = new JButton(new RemoveRecentOrder());
        JButton viewOrder = new JButton(new ViewOrder());
        JTextArea price = new  JTextArea();
        panel.add(new JTextArea());
        panel.add(new JPanel(new BorderLayout(10, 20)) {
            {
                add(orderStatus);
                add(removeRecentOrder, BorderLayout.EAST);
                add(viewOrder, BorderLayout.SOUTH); 
                //add(orderStatus, BorderLayout.WEST);
                
            }
        }, BorderLayout.PAGE_START);
        JScrollPane scrollPane = new JScrollPane(panel);
        return scrollPane;
    }

    private class ViewOrder extends AbstractAction {

        ViewOrder() {
            super("View the receipt");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            String fn = String.format("%.2f", od.getFinalPrice());
            
            orderStatus.setText(orderStatus.getText() + " \n" + fn );

        }
    }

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
        setLocation(LOC, parent.getHeight() / 2 - LOC);
    }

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
