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

    public Itinerary read() throws IOException {
        try {
            String content = new String(Files.readAllBytes(Paths.get(source)));
            JSONObject jsonObject = new JSONObject(content);
            return Itinerary.fromJson(jsonObject);
        } catch (IOException e) {
            throw new IOException("File not found or cannot be read: " + source, e);
        }
    }
}    


