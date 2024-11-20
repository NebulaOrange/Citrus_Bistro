// Referenced from the AlarmSystem and SimpleDrawingPlayer
// https://github.students.cs.ubc.ca/CPSC210/AlarmSystem.git

package ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.JPanel;

public class MenuInfoUI extends JPanel {
    private static final int WIDTH = 100;
    private static final int HEIGHT = 300;
    private static final int TEXT_INDENT = 30;
    private final String chickenBurger = "chickenBurger 2.77$";// available item on the menu
    private final String fishBurger = "fishBurger 3.77$";// available item on the menu
    private final String chickenWrap = "chickenWrap 5.77$";// available item on the menu
    private final String hamburger = "hamburger 7.77$";// available item on the menu

    private Color fillColor;

    public MenuInfoUI() {

        fillColor = Color.white;
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        g.setColor(fillColor);
        g.fillRect(0, 0, getWidth(), getHeight());
        g.setColor(Color.BLACK);

        drawing(g);
    }

    private void drawing(Graphics g) {
        draw(g, chickenBurger, 20);
        draw(g, fishBurger, 40);
        draw(g, chickenWrap, 60);
        draw(g, hamburger, 80);
    }

    private void draw(Graphics g, String s, int gap) {

        g.drawChars(s.toCharArray(),
                0,
                s.length(),
                TEXT_INDENT,
                gap);

    }

}
