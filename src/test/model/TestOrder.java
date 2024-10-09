package model;

import org.junit.jupiter.api.Test;
import static org.junit.Assert.assertEquals;
import org.junit.jupiter.api.BeforeEach;

public class TestOrder {
    private Order testOrder;
    private Dish humburger;
    private Dish chickenBurger;
    private Dish fishBurger;
    private Dish chickenWarp;

    @BeforeEach
    void runBefore(){
        testOrder = new Order("Orange");
        humburger = new Dish("hamburger");
    }

    @Test
    void testConstructor() {

        assertEquals(0, testOrder.getFinalPrice(),0.001);
        assertEquals("Orange", testOrder.getName());
        
    }

    @Test
    void testaddSingleOrder(){
        
        testOrder.addOrder(humburger);
        
        assertEquals(7.77, testOrder.getFinalPrice(),0.001);
        
    }

    @Test
    void testaddMultipleOrder(){
        chickenBurger = new Dish("chickenBurger");
        fishBurger = new Dish("fishBurger");
        chickenWarp = new Dish("chickenWarp");

        testOrder.addOrder(humburger);
        testOrder.addOrder(chickenBurger);
        testOrder.addOrder(fishBurger);
        testOrder.addOrder(chickenWarp);

        assertEquals(20.08, testOrder.getFinalPrice(),0.001);
        
    }
}
