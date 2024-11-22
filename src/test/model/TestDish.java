package model;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.BeforeEach;

public class TestDish {
    private Dish testDish;
    private Dish testDishWithfish;
    private Dish testDishWithChicken;
    private Dish testDishWithChickens;
    private Dish testDishWithNothing;
    

    @BeforeEach
    void runBefore() {
        testDish = new Dish("Hamburger");
        testDishWithfish = new Dish("FishBurger");
        testDishWithChicken = new Dish("ChickenBurger");
        testDishWithChickens = new Dish("ChickenWrap");
        testDishWithNothing = new Dish("Nothing");
        
    }

    @Test
    void testConstructor() {

        assertEquals(0, testDish.getPrice(),0.001);
        assertEquals("Hamburger", testDish.getName());

        assertEquals(0, testDishWithfish.getPrice(),0.001);
        assertEquals("FishBurger", testDishWithfish.getName());

        assertEquals(0, testDishWithNothing.getPrice(),0.001);
        assertEquals("Nothing", testDishWithNothing.getName());
   
    }

    @Test
    void updatePriceTest() {
        testDish.updatePrice();
        assertEquals(7.77, testDish.getPrice(), 0.001);

        testDishWithfish.updatePrice();
        assertEquals(3.77, testDishWithfish.getPrice(), 0.001);

        testDishWithChicken.updatePrice();
        assertEquals(2.77, testDishWithChicken.getPrice(), 0.001);

        testDishWithChickens.updatePrice();
        assertEquals(5.77, testDishWithChickens.getPrice(), 0.001);
        
        testDishWithNothing.updatePrice();
        assertEquals(0, testDishWithNothing.getPrice(), 0.001);
        
    }


}
