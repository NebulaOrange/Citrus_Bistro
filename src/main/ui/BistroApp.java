package ui;

import java.util.ArrayList;
import java.util.Scanner;

import model.Dish;
import model.Order;

//Bistro main application
public class BistroApp {
    private Order order;
    private Scanner input;

    // EFFECTS: runs the bistro application
    public BistroApp() {
        runApp(); 
    
    }

    // MODIFIES: this
    // EFFECTS: processes user input

    private void runApp() {
        boolean keepOrdering = true;
        String command = null;
        order = new Order("Orange");//todo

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
        System.out.println("\t3 -> check receipt");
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
            receipt();
        } else {
            System.out.println("Not a valid opition");
        }
    }

    private void deleteOrder() {
        System.out.println("Your order are:");

        ArrayList<Dish> orders = new ArrayList<>();
        int orderSize; 

        orders = order.getDishes();
        orderSize = orders.size();
        if (orderSize == 1) {
            System.out.print(orders.get(0).getName() + " ");
        } else {
            for (int i = 0; i < orderSize; i++) {
                System.out.print(orders.get(i).getName() + " and ");
            }
        }

        System.out.println("");
        System.out.println("\t1 -> delete the recent order");
        String command = input.next();

         if (command.contentEquals("1")) {
            if (orderSize == 1) {
                order.deleteOrder(orders.get(0));
            } else {
                for (int i = 0; i < orderSize; i++) {
                    if (i == orderSize - 1){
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
            order.addOrder(chickenB);

        } else if (command.contentEquals("fB")) {
            
            Dish fishB = new Dish("fishBurger");
            order.addOrder(fishB);

        } else if (command.contentEquals("cW")) {
            
            Dish chickenW = new Dish("chickenBurger");
            order.addOrder(chickenW);

        } else if (command.contentEquals("hB")) {

            Dish hamB = new Dish("hamburger");
            order.addOrder(hamB);

        } else {
            System.out.println("\ttry again!");
        }
    }

    //EFFECTS: print out the receipt with the order so far
    //and bill payment
    private void receipt() {
        System.out.println("Your order are:");

        ArrayList<Dish> orders = new ArrayList<>();
        int orderSize; 

        orders = order.getDishes();
        orderSize = orders.size();
        if (orderSize == 1) {
            System.out.print(orders.get(0).getName() + " ");
        } else {
            for (int i = 0; i < orderSize; i++) {
                System.out.print(orders.get(i).getName() + "  ");
            }
        }
        
        System.out.println("");
        System.out.println("Total fee are: " + order.getFinalPrice() + "$");
        System.out.println("");
    }
}
