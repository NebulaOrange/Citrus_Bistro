// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo


package model;


import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonTest {
    protected void checkDish(String name, Dish dish) {
        assertEquals(name, dish.getName());
    }
}
