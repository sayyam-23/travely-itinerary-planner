package persistence;

import model.Itinerary;
import model.TravelItem;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.FileWriter;
import java.io.IOException;

public class JsonWriter {
    private String destination;

    public JsonWriter(String destination) {
        this.destination = destination;
    }

    // EFFECTS: writes the JSON representation of the itinerary to the file
    public void write(Itinerary itinerary) {
        JSONObject json = new JSONObject();
        JSONArray travelItems = new JSONArray();

        // Loop through each travel item and convert it to JSON
        for (TravelItem item : itinerary.getTravelItems()) {
            JSONObject jsonItem = new JSONObject();
            jsonItem.put("name", item.getName());
            jsonItem.put("phoneNumber", item.getPhoneNumber());
            jsonItem.put("tickets", item.getTickets());
            jsonItem.put("address", item.getAddress());
            jsonItem.put("rating", item.getRating());
            jsonItem.put("price", item.getPrice());
            jsonItem.put("description", item.getDescription());
            jsonItem.put("favorite", item.isFavorite());

            travelItems.put(jsonItem);
        }

        json.put("travelItems", travelItems);

        // Write to file
        try (FileWriter file = new FileWriter(destination)) {
            file.write(json.toString(4));  // Pretty print JSON
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}