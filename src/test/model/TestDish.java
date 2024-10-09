package model;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.BeforeEach;

public class TestDish {
    private Dish testDish;

    @BeforeEach
    void runBefore(){
        testDish = new Dish();
    }

    @Test
    void testConstructor() {

        assertEquals(0, testDish.getPrice(),0.001);
        assertEquals("", testDish.getName());
   
    }

    @Test
    void updatePriceTest(){
        testDish.updatePrice("hamburger");
        assertEquals(7.77, testDish.getPrice(), 0.001);

        testDish.updatePrice("fishBurger");
        assertEquals(3.77, testDish.getPrice(), 0.001);
        
    }


}
