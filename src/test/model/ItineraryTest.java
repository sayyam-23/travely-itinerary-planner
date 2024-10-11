package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

public class ItineraryTest {
    private Itinerary travelList;
    private TravelItem item1;
    private TravelItem item2;

    @BeforeEach

    public void runBefore() {
        // Create a new TravelList before each test
        travelList = new Itinerary();

        item1 = new TravelItem("Taj Mahal", 9156222, true,
                "Dharmapuri, Forest Colony, Tajganj, Agra, Uttar Pradesh 282001, India", 4.8, 500,
                "It is one of the 7 wonders of the world");

        item2 = new TravelItem("Eiffel Tower", 3314411, true,
                "Champ de Mars, 5 Avenue Anatole France, 75007 Paris, France",
                4.7, 1000, "The Eiffel Tower is a wrought-iron lattice tower in Paris, France.");

    }

    @Test

    public void testAddTravelItem() {
        travelList.addTravelItem(item1);
        assertEquals(1, travelList.size());
        assertTrue(travelList.containsTravelItem(item1));
    }

    @Test
    public void testRemoveTravelItem() {
        travelList.addTravelItem(item1);
        assertEquals(1, travelList.size());

        travelList.removeTravelItem(item1);
        assertEquals(0, travelList.size());
        assertFalse(travelList.containsTravelItem(item1));
    }

    @Test
    public void testContainsTravelItem() {
        travelList.addTravelItem(item1);
        assertTrue(travelList.containsTravelItem(item1));
        assertFalse(travelList.containsTravelItem(item2));
    }

    @Test
    public void testContainsNullTravelItem() {
        travelList.addTravelItem(item1);
        assertFalse(travelList.containsTravelItem(null)); 
    }

    @Test
    public void testGetTravelItems() {
        travelList.addTravelItem(item1);
        travelList.addTravelItem(item2);

        ArrayList<TravelItem> travelItems = travelList.getTravelItems();
        assertEquals(2, travelItems.size());
        assertTrue(travelItems.contains(item1));
        assertTrue(travelItems.contains(item2));
    }

    @Test
    public void testSize() {
        assertEquals(0, travelList.size());

        travelList.addTravelItem(item1);
        assertEquals(1, travelList.size());

        travelList.addTravelItem(item2);
        assertEquals(2, travelList.size());

        travelList.removeTravelItem(item1);
        assertEquals(1, travelList.size());
    }

    @Test
    public void testClearItinerary() {
        travelList.addTravelItem(item1);
        travelList.addTravelItem(item2);
        travelList.clearItinerary();
        assertEquals(0, travelList.size());
        assertTrue(travelList.getTravelItems().isEmpty());
    }
}
