package persistence;

import org.json.JSONObject;
import java.io.FileWriter;
import java.io.IOException;

public class JsonWriter {
    private String filePath;

    public JsonWriter(String filePath) {
        this.filePath = filePath;
    }

    public void saveToFile(Itinerary itinerary) throws IOException {
        JSONObject json = itinerary.toJson();  // Create a JSON object from the itinerary
        try (FileWriter file = new FileWriter(filePath)) {
            file.write(json.toString());
            file.flush();
        }
    }
}