

import model.Itinerary;
import model.TravelItem;
import persistence.JsonWriter;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;


public class JsonWriterTest {
    private Itinerary itinerary;

    @BeforeEach
    public void setup() {
        itinerary = new Itinerary();
        TravelItem item1 = new TravelItem("Taj Mahal", 9156222, true,
                "Agra, India", 4.8, 500, "One of the 7 wonders of the world");
        itinerary.addTravelItem(item1);
    }

    @Test
    public void testWriteItinerary() {
        JsonWriter writer = new JsonWriter("./data/testItinerary.json");
        writer.write(itinerary);

        File file = new File("./data/testItinerary.json");
        assertTrue(file.exists());
    }
}

