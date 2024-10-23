package ui;

import java.io.IOException;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import model.Dish;
import model.Order;

import persistence.JsonReader;
import persistence.JsonWriter;



//Bistro main application
public class BistroApp {
    private static final String JSON_STORE = "./data/order.json";
    private Order order;
    private Scanner input;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: runs the bistro application
    public BistroApp() throws FileNotFoundException {
        runApp();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);

    }

    // MODIFIES: this
    // EFFECTS: processes user input

    private void runApp() {
        boolean keepOrdering = true;
        String command = null;
        order = new Order("Orange");// todo

        initial();

        while (keepOrdering) {
            displayMenu();
            command = input.next();

            if (command.equals("7")) {
                keepOrdering = false;
            } else {
                readCommand(command);
            }

        }
        System.out.println("Wish you have a good night.");
    }

    // MODIFIES: this
    private void initial() {
        input = new Scanner(System.in);
    }

    // EFFECTS: displays menu of options to user
    private void displayMenu() {
        System.out.println("Welcome to our bistro, here are your opitions:");
        System.out.println("\t1 -> order");
        System.out.println("\t2 -> delete order");
        System.out.println("\t3 -> view order");
        System.out.println("\t4 -> check receipt");
        System.out.println("\t5 -> save order to file");
        System.out.println("\t6 -> load order from file");
        System.out.println("\t7 -> quit");
    }

    // MODIFIES: this
    // EFFECTS: take in user command and execute
    private void readCommand(String command) {
        if (command.contentEquals("1")) {
            makeOrder();
        } else if (command.contentEquals("2")) {
            deleteOrder();
        } else if (command.contentEquals("3")) {
            viewMyOrder();
        } else if (command.contentEquals("4")) {
            receipt();
        } else if (command.contentEquals("5")) {
            saveOrder();
        } else if (command.contentEquals("6")) {
            loadOrder();
        } else {
            System.out.println("Not a valid opition");
        }
    }

    // EFFECTS: showing the order that make so far
    private void viewMyOrder() {
        System.out.println("Your order are:");
        ArrayList<Dish> orders = new ArrayList<>();
        int orderSize;

        orders = order.getDishes();
        orderSize = orders.size();
        if (orderSize == 1) {
            System.out.print(orders.get(0).getName() + " ");
        } else {
            for (int i = 0; i < orderSize; i++) {
                System.out.print(orders.get(i).getName() + " ");
            }
        }

        System.out.println("");

    }

    // MODIFIES: this
    // EFFECTS: delete the most recent order
    private void deleteOrder() {
        viewMyOrder();
        ArrayList<Dish> orders = new ArrayList<>();
        int orderSize;

        orders = order.getDishes();
        orderSize = orders.size();

        System.out.println("");
        System.out.println("\t1 -> delete the recent order");
        String command = input.next();

        if (command.contentEquals("1")) {
            if (orderSize == 1) {
                order.deleteOrder(orders.get(0));
            } else {
                for (int i = 0; i < orderSize; i++) {
                    if (i == orderSize - 1) {
                        order.deleteOrder(orders.get(i));
                    }
                }
            }

        } else {
            System.out.println("Not a valid opition");
        }
    }

    // MODIFIES: this
    // EFFECTS: making the order
    private void makeOrder() {

        System.out.println("Here are your menu:");
        System.out.println("\tcB -> chickenBurger");
        System.out.println("\tfB -> fishBurger");
        System.out.println("\tcW -> chickenWarp");
        System.out.println("\thB -> hamburger");

        String command = input.next();

        if (command.equals("cB")) {

            Dish chickenB = new Dish("chickenBurger");
            order.addDish(chickenB);

        } else if (command.contentEquals("fB")) {

            Dish fishB = new Dish("fishBurger");
            order.addDish(fishB);

        } else if (command.contentEquals("cW")) {

            Dish chickenW = new Dish("chickenBurger");
            order.addDish(chickenW);

        } else if (command.contentEquals("hB")) {

            Dish hamB = new Dish("hamburger");
            order.addDish(hamB);

        } else {
            System.out.println("\ttry again!");
        }
    }

    // EFFECTS: print out the receipt with the order so far
    // and bill payment
    private void receipt() {
        viewMyOrder();

        System.out.println("");
        System.out.println("Total fee are: " + order.getFinalPrice() + "$");
        System.out.println("");
    }

    // EFFECTS: saves the order to file
    private void saveOrder() {
        try {
            jsonWriter.open();
            jsonWriter.write(order);
            jsonWriter.close();
            System.out.println("Saved " + order.getName() + " to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads order from file
    private void loadOrder() {
        try {
            order = jsonReader.read();
            System.out.println("Loaded " + order.getName() + " from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

}
