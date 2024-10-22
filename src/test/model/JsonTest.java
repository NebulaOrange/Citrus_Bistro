package model;


import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonTest {
    protected void checkThingy(String name,  Dish dish) {
        assertEquals(name, dish.getName());
        
    }
}
