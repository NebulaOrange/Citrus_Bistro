package model;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.BeforeEach;

public class TestMenu {
    private Menu testMenu;

    @BeforeEach
    void runBefore(){
        testMenu = new Menu();
    }

    @Test
    void testConstructor() {

        assertEquals(0, testMenu.getPrice(),0.001);
        assertEquals("", testMenu.getName());
   
    }

    @Test
    void updatePriceTest(){
        testMenu.updatePrice("hamburger");
        assertEquals(7.77, testMenu.getPrice(), 0.001);

        testMenu.updatePrice("fishBurger");
        assertEquals(3.77, testMenu.getPrice(), 0.001);
        
    }


}
