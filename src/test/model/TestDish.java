package model;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.BeforeEach;

public class TestDish {
    private Dish testDish;
    private Dish testDishwithfish;

    @BeforeEach
    void runBefore(){
        testDish = new Dish("hamburger");
        testDishwithfish = new Dish("fishBurger");
    }

    @Test
    void testConstructor() {

        assertEquals(0, testDish.getPrice(),0.001);
        assertEquals("hamburger", testDish.getName());

        assertEquals(0, testDishwithfish.getPrice(),0.001);
        assertEquals("fishBurger", testDishwithfish.getName());
   
    }

    @Test
    void updatePriceTest(){
        testDish.updatePrice();
        assertEquals(7.77, testDish.getPrice(), 0.001);

        testDishwithfish.updatePrice();
        assertEquals(3.77, testDishwithfish.getPrice(), 0.001);
        
    }


}
