package model;

import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;

public class Itinerary {
    private ArrayList<TravelItem> travelItems;

    // Constructor
    public Itinerary() {
        this.travelItems = new ArrayList<>();
    }

    // REQUIRES: item must not be null.
    // MODIFIES: this
    // EFFECTS: Adds the specified travel item to the itinerary.
    public void addTravelItem(TravelItem item) {
        travelItems.add(item);
    }

    // REQUIRES: item must not be null.
    // MODIFIES: this
    // EFFECTS: Removes the specified travel item from the itinerary
    public void removeTravelItem(TravelItem item) {
        travelItems.remove(item);
    }

    // REQUIRES: item must not be null.
    // EFFECTS: Returns true if the itinerary contains the specified travel item,
    // false otherwise.
    public boolean containsTravelItem(TravelItem item) {
        return item != null && travelItems.contains(item);
    }

    // EFFECTS: Returns an ArrayList of TravelItem objects contained in the
    // itinerary.
    public ArrayList<TravelItem> getTravelItems() {
        return travelItems;
    }

    // EFFECTS: Returns the number of TravelItem objects in the itinerary.
    public int size() {
        return travelItems.size();
    }

    public void clearItinerary() {
        travelItems.clear();

    }
    
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        JSONArray jsonArray = new JSONArray();

        // Loop through each TravelItem and convert to JSON
        for (TravelItem item : travelItems) {
            jsonArray.put(item.toJson());
        }

        json.put("travelItems", jsonArray); // Add the array of travelItems to the JSONObject
        return json;
    }

    // MODIFIES: this
    // EFFECTS: Loads an Itinerary object from a JSONObject.
    public static Itinerary fromJson(JSONObject json) {
        Itinerary itinerary = new Itinerary();
        JSONArray jsonArray = json.getJSONArray("travelItems");

        // Loop through each JSONObject in the array and convert back to TravelItem
        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject jsonItem = jsonArray.getJSONObject(i);
            TravelItem item = TravelItem.fromJson(jsonItem); // Assuming TravelItem has a fromJson method
            itinerary.addTravelItem(item);
        }

        return itinerary;
    }
}

