package model;



import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import model.Itinerary;
import model.TravelItem;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class TestItinerary {

    private Itinerary itinerary;
    private TravelItem item1;
    private TravelItem item2;

    @BeforeEach
    public void setUp() {
        itinerary = new Itinerary();

        item1 = new TravelItem(
                "Taj Mahal",
                915622222,
                true,
                "Dharmapuri, Forest Colony, Tajganj, Agra, Uttar Pradesh 282001, India",
                4.8,
                500,
                "It is one of the seven wonders of the world."
        );

        item2 = new TravelItem(
                "Eiffel Tower",
                331441122,
                false,
                "Champ de Mars, 5 Avenue Anatole France, 75007 Paris, France",
                4.9,
                1200,
                "The Eiffel Tower is a global cultural icon of France."
        );
    }

    @Test
    public void testAddTravelItem() {
        itinerary.addTravelItem(item1);
        assertEquals(1, itinerary.size());
        assertTrue(itinerary.containsTravelItem(item1));

        itinerary.addTravelItem(item2);
        assertEquals(2, itinerary.size());
        assertTrue(itinerary.containsTravelItem(item2));
    }

    @Test
    public void testRemoveTravelItem() {
        itinerary.addTravelItem(item1);
        itinerary.addTravelItem(item2);

        itinerary.removeTravelItem(item1);
        assertEquals(1, itinerary.size());
        assertFalse(itinerary.containsTravelItem(item1));
        assertTrue(itinerary.containsTravelItem(item2));

        itinerary.removeTravelItem(item2);
        assertEquals(0, itinerary.size());
        assertFalse(itinerary.containsTravelItem(item2));
    }

    @Test
    public void testContainsTravelItem() {
        assertFalse(itinerary.containsTravelItem(item1));
        itinerary.addTravelItem(item1);
        assertTrue(itinerary.containsTravelItem(item1));
    }

    @Test
    public void testClearItinerary() {
        itinerary.addTravelItem(item1);
        itinerary.addTravelItem(item2);

        itinerary.clearItinerary();
        assertEquals(0, itinerary.size());
        assertTrue(itinerary.getTravelItems().isEmpty());
    }

    @Test
    public void testGetTravelItems() {
        itinerary.addTravelItem(item1);
        itinerary.addTravelItem(item2);

        ArrayList<TravelItem> travelItems = itinerary.getTravelItems();
        assertEquals(2, travelItems.size());
        assertTrue(travelItems.contains(item1));
        assertTrue(travelItems.contains(item2));
    }

    @Test
    public void testSize() {
        assertEquals(0, itinerary.size());
        itinerary.addTravelItem(item1);
        assertEquals(1, itinerary.size());
        itinerary.addTravelItem(item2);
        assertEquals(2, itinerary.size());
        itinerary.removeTravelItem(item1);
        assertEquals(1, itinerary.size());
    }

    @Test
    public void testJsonSerializationAndDeserialization() {
        itinerary.addTravelItem(item1);
        itinerary.addTravelItem(item2);
    
        // Serialize to JSON
        String json = itinerary.toJson().toString();
        System.out.println("Serialized JSON: " + json);
    
        // Deserialize from JSON
        Itinerary deserializedItinerary = Itinerary.fromJson(new org.json.JSONObject(json));
    
        // Assertions
        assertEquals(itinerary.size(), deserializedItinerary.size(), "Size mismatch between original and deserialized itinerary.");
        assertTrue(deserializedItinerary.containsTravelItem(item1), "Deserialized itinerary should contain item1.");
        assertTrue(deserializedItinerary.containsTravelItem(item2), "Deserialized itinerary should contain item2.");
    }
}    