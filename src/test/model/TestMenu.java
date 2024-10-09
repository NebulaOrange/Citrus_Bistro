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
        testMenu.updatePrice("ham");
        assertEquals(2.77, testMenu.getPrice(), 0.001);

        testMenu.updatePrice("fish");
        assertEquals(5.77, testMenu.getPrice(), 0.001);
        
    }


}
