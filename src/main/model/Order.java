package model;

import java.util.ArrayList;

public class Order {
    private String name;
    private double finalPrice;
    private ArrayList<Dish> order;

    
    /* 
     * MODIFIES: this
     * EFFECTS: constructs an empty collection of dishes
     */ 
    public Order(String name){
        this.name = name;
        finalPrice = 0;
        order = new ArrayList<>();

    }

    /* 
     * EFFECTS: add a dish to the order list
     */

    public void addOrder(Dish dish){
        //stub
    }

    /*
     * EFFECTS: returns the name
     */

    public String getName(){
        return ""; //stub
    }

    /*
     * EFFECTS: returns the price
     */

    public double getFinalPrice(){
        return 0; //stub
    }

    
}
