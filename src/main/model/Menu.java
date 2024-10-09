package model;

//Represents an menu with available food, food price and customer name.
public class Menu {

    private String name;//Order's name
    private final String chickenBurger = "chickenBurger";//available item on the menu
    private final String fishBurger = "fishBurger";//available item on the menu
    private final String chickenWarp = "chickenWarp";//available item on the menu
    private final String hamburger = "hamburger";//available item on the menu
    double price;// the price of the item 

    public Menu(String name){
        this.name = name;
        

    }

}
