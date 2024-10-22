// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

package model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import org.junit.jupiter.api.Test;

import persistence.JsonReader;
import java.util.List;

public class JsonReaderTest extends JsonTest{
    
    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            Order od = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyOrder() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyOrder.json");
        try {
            Order od = reader.read();
            //assertEquals("My work room", od.getName());
            assertEquals(0, od.numDishes());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralOrder() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralOrder.json");
        try {
            Order od = reader.read();
            //assertEquals("My work room", dh.getName());
            List<Dish> dishes = od.getDishes();
            assertEquals(2, dishes.size());
            checkDish("chickenBurger", dishes.get(0));
            checkDish("fishBurger", dishes.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}
