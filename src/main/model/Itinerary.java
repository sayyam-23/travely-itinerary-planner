package model;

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
        if (item != null) {
            travelItems.add(item);
        }
    }

    // REQUIRES: item must not be null.
    // MODIFIES: this
    // EFFECTS: Removes the specified travel item from the itinerary
    public void removeTravelItem(TravelItem item) {
        if (item != null) {
            travelItems.remove(item);
        }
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
}
