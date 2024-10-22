// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo


package persistence;

import org.junit.jupiter.api.Test;

import model.*;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class JsonWriterTest extends JsonTest {
    @Test
    void testWriterInvalidFile() {
        try {
            Order od = new Order("My Order");
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyOrder() {
        try {
            Order od = new Order("My Order");
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyOrder.json");
            writer.open();
            writer.write(od);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyOrder.json");
            od = reader.read();
            assertEquals("My Order", od.getName());
            assertEquals(0, od.numDishes());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralOrder() {
        try {
            Order od = new Order("My Order");
            od.addDish(new Dish("chickenBurger"));
            od.addDish(new Dish("fishBurger"));
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralOrder.json");
            writer.open();
            writer.write(od);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralOrder.json");
            od = reader.read();
            assertEquals("My Order", od.getName());
            List<Dish> dishes = od.getDishes();
            assertEquals(2, dishes.size());
            checkDish("chickenBurger", dishes.get(0));
            checkDish("fishBurger",  dishes.get(1));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}
