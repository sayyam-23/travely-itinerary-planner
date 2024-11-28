package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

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
        EventLog.getInstance().logEvent(new Event("Added TravelItem: " + item.getName()));
    }

    // REQUIRES: item must not be null.
    // MODIFIES: this
    // EFFECTS: Removes the specified travel item from the itinerary
    public void removeTravelItem(TravelItem item) {
        travelItems.remove(item);
        EventLog.getInstance().logEvent(new Event("Removed TravelItem: " + item.getName()));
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
        EventLog.getInstance().logEvent(new Event("Cleared all travel items from itinerary."));
    }

    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        JSONArray jsonItems = new JSONArray();
        for (TravelItem item : travelItems) {
            jsonItems.put(item.toJson());
        }
        json.put("travelItems", jsonItems);
        return json;
    }

    public static Itinerary fromJson(JSONObject json) {
        Itinerary itinerary = new Itinerary();
        JSONArray jsonItems = json.getJSONArray("travelItems");
        for (int i = 0; i < jsonItems.length(); i++) {
            JSONObject jsonItem = jsonItems.getJSONObject(i);
            TravelItem item = TravelItem.fromJson(jsonItem);
            itinerary.addTravelItem(item);
        }
        return itinerary;
    }
}
