package model;

import persistence.JsonReader;
import persistence.JsonWriter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;  // Add this import for handling IOExceptions

import static org.junit.jupiter.api.Assertions.*;

public class JsonRoundTripTest {
    private Itinerary itinerary;
    private TravelItem item1;

    @BeforeEach
    public void setup() {
        itinerary = new Itinerary();
        item1 = new TravelItem("Taj Mahal", 9156222, true, "Agra, India", 4.8, 500, "7 Wonders");
        itinerary.addTravelItem(item1);
    }

    @Test
    public void testRoundTrip() {
        try {
            // Write the itinerary to a JSON file
            JsonWriter writer = new JsonWriter("./data/testItinerary.json");
            writer.write(itinerary);

            // Read the itinerary back from the JSON file
            JsonReader reader = new JsonReader("./data/testItinerary.json");
            Itinerary loadedItinerary = reader.read();

            // Verify that the loaded itinerary matches the original one
            assertEquals(1, loadedItinerary.size());
            assertEquals("Taj Mahal", loadedItinerary.getTravelItems().get(0).getName());

        } catch (IOException e) {
            fail("IOException should not have been thrown.");
        }
    }
}



