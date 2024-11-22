// Referenced from the AlarmSystem and SimpleDrawingPlayer
// https://github.students.cs.ubc.ca/CPSC210/AlarmSystem.git

package ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.JPanel;

/**
 * Represents the menu information panel displaying available items.
 * 
 * MODIFIES: The graphical user interface (GUI) components
 * EFFECTS: Draws a list of menu items on a JPanel with background color
 */
public class MenuInfoUI extends JPanel {
    private static final int WIDTH = 100;
    private static final int HEIGHT = 300;
    private static final int TEXT_INDENT = 30;
    private final String chickenBurger = "chickenBurger 2.77$";// available item on the menu
    private final String fishBurger = "fishBurger 3.77$";// available item on the menu
    private final String chickenWrap = "chickenWrap 5.77$";// available item on the menu
    private final String hamburger = "hamburger 7.77$";// available item on the menu

    private Color fillColor;

    /**
     * Constructs a MenuInfoUI panel with default settings.
     * 
     * MODIFIES: this
     * EFFECTS: Sets the preferred size of the panel and initializes the background
     * color
     */
    public MenuInfoUI() {

        fillColor = Color.white;
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
    }

    /**
     * Paints the menu information on the panel.
     * 
     * REQUIRE: The Graphics object must be non-null
     * MODIFIES: g
     * EFFECTS: Fills the panel background with the specified color and draws menu
     * items
     */
    @Override
    public void paint(Graphics g) {
        super.paint(g);
        g.setColor(fillColor);
        g.fillRect(0, 0, getWidth(), getHeight());
        g.setColor(Color.BLACK);

        drawing(g);
    }

    /**
     * Draws all the menu items on the panel.
     * 
     * REQUIRE: The Graphics object must be non-null
     * MODIFIES: g
     * EFFECTS: Calls `draw` to render each menu item at the specified vertical
     * positions
     */
    private void drawing(Graphics g) {
        draw(g, chickenBurger, 20);
        draw(g, fishBurger, 40);
        draw(g, chickenWrap, 60);
        draw(g, hamburger, 80);
    }

    /**
     * Draws a single string on the panel at the specified vertical position.
     * 
     * REQUIRE: The Graphics object must be non-null, and `s` must not be null
     * MODIFIES: g
     * EFFECTS: Renders the string `s` on the panel at the specified vertical gap
     * 
     * @param g   The Graphics object used for rendering
     * @param s   The string to be drawn
     * @param gap The vertical position of the string
     */
    private void draw(Graphics g, String s, int gap) {

        g.drawChars(s.toCharArray(),
                0,
                s.length(),
                TEXT_INDENT,
                gap);

    }

}
