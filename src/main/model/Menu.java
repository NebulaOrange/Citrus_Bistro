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
     * MODIFIES: this.
     */
    public Menu(){
        itemName = "";
        price = 0;

    }

    /*
     * MODIFIES: this.
     */
    public void updatePrice(String dish){
        
        //todo
    }

    /*
     * EFFECTS: returns the price
     */
    public double getPrice(){
        return 0;//stub
    }

    /*
     * EFFECTS: returns the name
     */
    public String getName(){
        return "";//stub
    }
}
