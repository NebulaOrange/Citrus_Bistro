package model;

import persistence.Writable;
import org.json.JSONObject;

//Represents an menu with available food, food price.
public class Dish implements Writable {

    // private String name;//Order's name
    private String dishName;// item's name
    private final String chickenBurger = "chickenBurger";// available item on the menu
    private final String fishBurger = "fishBurger";// available item on the menu
    private final String chickenWrap = "chickenWrap";// available item on the menu
    private final String hamburger = "hamburger";// available item on the menu
    double price;// the price of the item

    /*
     * MODIFIES: this.
     */
    public Dish(String name) {
        dishName = name;
        price = 0;

    }

    /*
     * MODIFIES: this.
     */
    public void updatePrice() {

        if (dishName.equals(chickenBurger)) {
            price = 2.77;
        } else if (dishName.equals(fishBurger)) {
            price = 3.77;
        } else if (dishName.equals(chickenWrap)) {
            price = 5.77;
        } else if (dishName.equals(hamburger)) {
            price = 7.77;
        } else {
            price = 0;
        }
    }

    /*
     * EFFECTS: returns the price
     */
    public double getPrice() {
        return price;
    }

    /*
     * EFFECTS: returns the name
     */
    public String getName() {
        return dishName;
    }

    // EFFECTS: returns this as JSON object
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", dishName);
        return json;
    }
}
