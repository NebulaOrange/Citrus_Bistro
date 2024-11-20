// Referenced from the AlarmSystem and SimpleDrawingPlayer
// https://github.students.cs.ubc.ca/CPSC210/AlarmSystem.git



package ui;

import java.awt.Component;
import java.awt.Container;
import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JTextField;

import model.Dish;
import model.Order;

public class OrderUI extends JInternalFrame{
    private static final int WIDTH = 200;
	private static final int HEIGHT = 100;
	private static final int LOC = 100;
	private static int orderCount = 0;
	private Order od;
	private JTextField orderStatus;
	private String name;

    public OrderUI(Order od, Component parent) {
        super(od.getName(), false, false, false, false);
		this.od = od;
		name = od.getName();
		orderStatus = new JTextField(name + " ");
		orderStatus.setEditable(false);
		orderStatus.setAlignmentX(CENTER_ALIGNMENT);

        JButton openClose = new JButton(new OpenCloseAction());
		openClose.setAlignmentX(CENTER_ALIGNMENT);
		Container cp = getContentPane();
		cp.setLayout(new BoxLayout(cp, BoxLayout.Y_AXIS));
		cp.add(orderStatus);
		cp.add(openClose);
		setSize(WIDTH, HEIGHT);
		setPosition(parent);
		orderCount++;
		setVisible(true);
    }

    private void setPosition(Component parent) {
		setLocation(LOC * orderCount, parent.getHeight() / 2 + LOC * orderCount / 5);
	}
	
    private class OpenCloseAction extends AbstractAction {
        Dish dish = new Dish("chickenBurger");
		OpenCloseAction() {
			super("Toggle");
		}
		
		@Override
		public void actionPerformed(ActionEvent e) {
			od.addDish(dish);
		}
	}
}
