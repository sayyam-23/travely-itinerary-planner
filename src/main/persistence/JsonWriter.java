package persistence;

import model.Itinerary;
import org.json.JSONObject;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class JsonWriter {
    private String destination;

    public JsonWriter(String destination) {
        this.destination = destination;
    }

    // EFFECTS: writes the JSON representation of the itinerary to the file
    public void write(Itinerary itinerary) {
        try {
            File file = new File(destination);

            // Ensure parent directories exist
            file.getParentFile().mkdirs();

            try (FileWriter writer = new FileWriter(file)) {
                JSONObject json = itinerary.toJson();
                writer.write(json.toString(4)); // Pretty print JSON
            }
        } catch (IOException e) {
            throw new RuntimeException("Unable to write to file: " + destination, e);
        }
    }
}
