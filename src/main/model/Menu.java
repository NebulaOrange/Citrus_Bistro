package model;

//Represents an menu with available food, food price.
public class Menu {

    //private String name;//Order's name
    private String itemName;//item's name
    private final String chickenBurger = "chickenBurger";//available item on the menu
    private final String fishBurger = "fishBurger";//available item on the menu
    private final String chickenWarp = "chickenWarp";//available item on the menu
    private final String hamburger = "hamburger";//available item on the menu
    double price;// the price of the item 

    /*
     * MODIFIES: initial items name sets to "", initial price sets to 0.
     */
    public Menu(){
        itemName = "";
        price = 0;

    }

    /*
     * EFFECTS: returns a string representation of menu
     */
    public String toString(){
        return "";
        //todo
    }
}
