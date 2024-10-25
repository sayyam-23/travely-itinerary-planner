package persistence;

import model.Itinerary;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class JsonReader {
    private String source;

    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads the JSON file and converts it back into an Itinerary object
    public Itinerary read() throws IOException {
        String content = new String(Files.readAllBytes(Paths.get(source)));
        JSONObject jsonObject = new JSONObject(content);
        return Itinerary.fromJson(jsonObject);
    }
}



