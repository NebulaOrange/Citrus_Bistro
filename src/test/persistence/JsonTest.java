// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo


package persistence;


import static org.junit.jupiter.api.Assertions.assertEquals;

import model.Dish;

public class JsonTest {
    protected void checkDish(String name, Dish dish) {
        assertEquals(name, dish.getName());
    }
}
