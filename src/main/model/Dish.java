package model;

//Represents an menu with available food, food price.
public class Dish {

    // private String name;//Order's name
    private String dishName;// item's name
    private final String chickenBurger = "chickenBurger";// available item on the menu
    private final String fishBurger = "fishBurger";// available item on the menu
    private final String chickenWarp = "chickenWarp";// available item on the menu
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
        //dishName = dish.getName();
        if (dishName == chickenBurger) {
            price = 2.77;
        } else if (dishName == fishBurger) {
            price = 3.77;
        } else if (dishName == chickenWarp) {
            price = 5.77;
        } else if (dishName == hamburger) {
            price = 7.77;
        } else {
            price = 0;
        }
    }

    /*
     * EFFECTS: returns the price
     */
    public double getPrice() {
        return price;// stub
    }

    /*
     * EFFECTS: returns the name
     */
    public String getName() {
        return dishName;// stub
    }
}
