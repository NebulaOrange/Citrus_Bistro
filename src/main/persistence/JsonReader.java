// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.JSONArray;
import org.json.JSONObject;

import model.*;

// Represents a Reader that reads JSON representation of order from file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads Order from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Order read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseOrder(jsonObject);

    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses order from JSON object and returns it
    private Order parseOrder(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        Order od = new Order(name);
        addDishes(od, jsonObject);
        return od;
    }

    // MODIFIES: od
    // EFFECTS: parses dishes from JSON object and adds them to order
    private void addDishes(Order od, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("Dish");
        for (Object json : jsonArray) {
            JSONObject nextThingy = (JSONObject) json;
            addDish(od, nextThingy);
        }
    }

    // MODIFIES: od
    // EFFECTS: parses dish from JSON object and adds it to Order
    private void addDish(Order od, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        Dish dish = new Dish(name);
        od.addDish(dish);
    }

}
