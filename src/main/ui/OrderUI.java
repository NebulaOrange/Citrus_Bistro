// Referenced from the AlarmSystem and SimpleDrawingPlayer
// https://github.students.cs.ubc.ca/CPSC210/AlarmSystem.git

package ui;

import java.awt.event.ActionEvent;
import java.awt.*;

import javax.swing.AbstractAction;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JTextField;

import model.Dish;
import model.Order;

public class OrderUI extends JInternalFrame {
    private static final int WIDTH = 500;
    private static final int HEIGHT = 300;
    private static final int LOC = 100;
    private static int orderCount = 0;
    private Order od;
    private JTextField orderStatus;
    private String name;
    private Dish dish;
    private Dish dish1;
    private Dish dish2;
    private Dish dish3;

    public OrderUI(Order od, Component parent) {
        super(od.getName() + "'s order", true, false, false, false);
        dish = new Dish("chickenBurger");
        dish1 = new Dish("fishBurger");
        dish2 = new Dish("chickenWrap");
        dish3 = new Dish("hamburger");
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
        orderStatus = new JTextField();
        orderStatus.setEditable(true);
        orderStatus.setAlignmentX(CENTER_ALIGNMENT);
    }

    private void getCp() {
        JButton orderButtom = new JButton(new orderNow(dish));
        JButton orderButtom1 = new JButton(new orderNow(dish1));
        JButton orderButtom2 = new JButton(new orderNow(dish2));
        JButton orderButtom3 = new JButton(new orderNow(dish3));
       
        Container cp = getContentPane();
        
        cp.add(orderStatus,BorderLayout.CENTER);
        cp.add(orderButtom, BorderLayout.PAGE_START);
        cp.add(orderButtom1, BorderLayout.LINE_START);
        cp.add(orderButtom2, BorderLayout.LINE_END);
        cp.add(orderButtom3, BorderLayout.PAGE_END);
    }

    private void setPosition(Component parent) {
        setLocation(LOC * orderCount, parent.getHeight() / 2 + LOC * orderCount / 5);
    }

    private class orderNow extends AbstractAction {
        Dish dish = new Dish("Hambuerger");

        orderNow(Dish dish) {
            super(dish.getName());
            this.dish = dish;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            od.addDish(dish);
            orderStatus.setText(orderStatus.getText() + " \n"  + dish.getName());
        }
    }
}
