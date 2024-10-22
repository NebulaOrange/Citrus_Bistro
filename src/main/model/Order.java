package model;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


// Represents an order with customer name, their foods so far and the total cost. 
public class Order implements Writable{
    private String name;
    private double dishPrice;
    private double finalPrice;
    private ArrayList<Dish> dishes;

    /*
     * MODIFIES: this
     * EFFECTS: constructs an empty collection of dishes
     */
    public Order(String name) {
        this.name = name;
        dishPrice = 0;
        finalPrice = 0;
        dishes = new ArrayList<>();

    }

    /*
     * EFFECTS: add a dish to the order list
     */

    public void addDish(Dish dish) {
        dish.updatePrice();
        dish.getPrice();

        this.dishPrice = dish.getPrice();
        this.finalPrice = this.finalPrice + this.dishPrice;
        dishes.add(dish);

    }

    /*
     * EFFECTS: delete the recent dish from the order list
     */

    public void deleteOrder(Dish dish) {
        dish.updatePrice();
        dish.getPrice();

        this.dishPrice = dish.getPrice();
        this.finalPrice = this.finalPrice - this.dishPrice;

        dishes.remove(dish);

    }

    /*
     * EFFECTS: returns the name
     */

    public String getName() {
        return name;
    }

    /*
     * EFFECTS: returns the final price
     */

    public double getFinalPrice() {
        return finalPrice;
    }


    /*
     * EFFECTS: returns the list of dishes
     */

    public ArrayList<Dish> getDishes() {
        return dishes;
    }


    // EFFECTS: returns number of dishes in this order
    public int numDishes() {
        return dishes.size();
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("Dish", dishesToJson());
        return json;
    }

    // EFFECTS: returns things in this workroom as a JSON array
    private JSONArray dishesToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Dish ds : dishes) {
            jsonArray.put(ds.toJson());
        }

        return jsonArray;
    }
}
