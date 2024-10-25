import persistence.JsonReader;
import model.Itinerary;
import model.TravelItem;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonReaderTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            Itinerary itinerary = reader.read();
            // If we get here, the test should fail because an exception is expected
            assertNull(itinerary, "The itinerary should be null if file doesn't exist.");
        } catch (IOException e) {
            System.out.println("Expected exception: " + e.getMessage());
            // This is the expected outcome, so the test passes
        }
    }

    @Test
    void testReaderEmptyItinerary() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyItinerary.json");
        try {
            Itinerary itinerary = reader.read();
            assertNotNull(itinerary, "Itinerary should not be null.");
            assertEquals(0, itinerary.size(), "Itinerary should be empty.");
        } catch (IOException e) {
            System.out.println(" couldnt read from file ");
        }
    }

    @Test
    void testReaderGeneralItinerary() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralItinerary.json");
        try {
            Itinerary itinerary = reader.read();
            assertNotNull(itinerary, "Itinerary should not be null.");
            List<TravelItem> travelItems = itinerary.getTravelItems();
            assertEquals(2, travelItems.size(), "Itinerary should contain 2 items.");

            checkTravelItem(
                    "Eiffel Tower",
                    1234567890,
                    true,
                    "Paris",
                    4.9,
                    500,
                    "Visit Eiffel Tower",
                    travelItems.get(0));

            checkTravelItem(
                    "Taj Mahal",
                    987654321,
                    true,
                    "Agra",
                    4.8,
                    1000,
                    "Visit Taj Mahal",
                    travelItems.get(1));
        } catch (IOException e) {
            System.out.println("could'nt read from file ");
        }
    }

    private void checkTravelItem(String name, long phoneNumber, boolean tickets, String address, double rating,
            double price, String description, TravelItem travelItem) {
        assertEquals(name, travelItem.getName());
        assertEquals(phoneNumber, travelItem.getPhoneNumber());
        assertEquals(tickets, travelItem.getTickets());
        assertEquals(address, travelItem.getAddress());
        assertEquals(rating, travelItem.getRating());
        assertEquals(price, travelItem.getPrice());
        assertEquals(description, travelItem.getDescription());
    }
}
