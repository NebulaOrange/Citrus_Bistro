package model;

import org.junit.jupiter.api.Test;
import static org.junit.Assert.assertEquals;
import org.junit.jupiter.api.BeforeEach;

public class TestOrder {
    private Order testOrder;

    @BeforeEach
    void runBefore(){
        testOrder = new Order("Orange");
    }

    @Test
    void testConstructor() {

        assertEquals(0, testOrder.getFinalPrice(),0.001);
        assertEquals("Orange", testOrder.getName());
        
    }

    @Test
    void testaddSingleOrder(){
        Dish humburger = new Dish();
        testOrder.addOrder(humburger);

        assertEquals(7.77, testOrder.getFinalPrice(),0.001);
        
    }

    @Test
    void testaddMultipleOrder(){
        Dish humburger = new Dish();
        Dish chickenBurger = new Dish();
        Dish fishBurger = new Dish();
        Dish chickenWarp = new Dish();

        testOrder.addOrder(humburger);
        testOrder.addOrder(chickenBurger);
        testOrder.addOrder(fishBurger);
        testOrder.addOrder(chickenWarp);

        assertEquals(20.08, testOrder.getFinalPrice(),0.001);
        
    }
}
