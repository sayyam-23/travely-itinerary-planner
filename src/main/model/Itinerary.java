package model;

import java.util.ArrayList;

public class Itinerary {
    private ArrayList<TravelItem> travelItems;

    // Constructor
    public Itinerary()  {
        this.travelItems = new ArrayList<>();
    }

    
     //MODIFIES: this
     //EFFECTS: Adds a new TravelItem to the travel list.
     
    public void addTravelItem(TravelItem item) {
        this.travelItems.add(item);
    }

    
     // REQUIRES: The travel item exists in the list.
     // MODIFIES: this
     // EFFECTS: Removes the specified TravelItem from the list.
    public void removeTravelItem(TravelItem item) {
        this.travelItems.remove(item);
    }

    
     //EFFECTS: Displays all travel items in the list.
    
    public void displayTravelItems() {
        for (TravelItem item : travelItems) {
            System.out.println("Name: " + item.getName());
            System.out.println("Address: " + item.getAddress());
            System.out.println("Rating: " + item.getRating());
            System.out.println("Price: $" + item.getPrice());
            System.out.println("Favorite: " + (item.isFavorite() ? "Yes" : "No"));
            System.out.println("Description: " + item.getDescription());
            System.out.println("------------");
        }
    }
}

