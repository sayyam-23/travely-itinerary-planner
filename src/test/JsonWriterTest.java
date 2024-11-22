import model.Itinerary;
import model.TravelItem;
import persistence.JsonWriter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.File;

public class JsonWriterTest {
    private Itinerary itinerary;
    private static final String TEST_FILE_PATH = "./data/testItinerary.json";

    @BeforeEach
    public void setup() {
        itinerary = new Itinerary();
        TravelItem item1 = new TravelItem("Taj Mahal", 9156222, true,
                "Agra, India", 4.8, 500, "One of the 7 wonders of the world");
        itinerary.addTravelItem(item1);
    }

    @Test
    public void testWriteItinerary() {
        JsonWriter writer = new JsonWriter(TEST_FILE_PATH);

        try {
            writer.write(itinerary);

            File file = new File(TEST_FILE_PATH);
            assertTrue(file.exists(), "File should exist after writing.");
        } catch (RuntimeException e) {
            fail("Writing failed: " + e.getMessage());
        }
    }
}
