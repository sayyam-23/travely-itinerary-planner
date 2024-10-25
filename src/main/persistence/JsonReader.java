package persistence;

import org.json.JSONObject;
import java.nio.file.Files;
import java.nio.file.Paths;

public class JsonReader {
    private String filePath;

    public JsonReader(String filePath) {
        this.filePath = filePath;
    }

    public Itinerary loadFromFile() throws IOException {
        String content = new String(Files.readAllBytes(Paths.get(filePath)));
        JSONObject json = new JSONObject(content);
        return Itinerary.fromJson(json);  // Convert the JSON back to a TravelItinerary object
    }
}
