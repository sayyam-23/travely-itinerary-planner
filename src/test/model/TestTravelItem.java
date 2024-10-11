package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

public class TestTravelItem {
    private TravelItem travelItem;

    @BeforeEach
    public void setup() {
        travelItem = new TravelItem("Taj Mahal", 915622226, true,
                "Dharmapuri, Forest Colony, Tajganj, Agra, Uttar Pradesh 282001, India",
                4.8, 500, "It is one of the 7 wonders of the world");
    }

    @Test
    void testConstructor() {
        assertEquals("Taj Mahal", travelItem.getName());
        assertEquals(915622226, travelItem.getPhoneNumber());
        assertEquals(true, travelItem.getTickets());
        assertEquals("Dharmapuri, Forest Colony, Tajganj, Agra, Uttar Pradesh 282001, India", travelItem.getAddress());
        assertEquals(4.8, travelItem.getRating());
        assertEquals(500, travelItem.getPrice());
        assertEquals("It is one of the 7 wonders of the world", travelItem.getDescription());

    }

    @Test
    public void testGetName() {
        assertEquals("Taj Mahal", travelItem.getName());
    }

    @Test
    public void testSetName() {
        travelItem.setName("New Name");
        assertEquals("New Name", travelItem.getName());
    }

    @Test
    public void testGetPhoneNumber() {
        assertEquals(915622226, travelItem.getPhoneNumber());
    }

    @Test
    public void testSetPhoneNumber() {
        travelItem.setPhoneNumber(123456789);
        assertEquals(123456789, travelItem.getPhoneNumber());
    }

    @Test
    public void testGetTickets() {
        assertTrue(travelItem.getTickets());
    }

    @Test
    public void testSetTickets() {
        travelItem.setTickets(false);
        assertFalse(travelItem.getTickets());
    }

    @Test
    public void testGetAddress() {
        assertEquals("Dharmapuri, Forest Colony, Tajganj, Agra, Uttar Pradesh 282001, India", travelItem.getAddress());
    }

    @Test
    public void testSetAddress() {
        travelItem.setAddress("New Address");
        assertEquals("New Address", travelItem.getAddress());
    }

    @Test
    public void testGetRating() {
        assertEquals(4.8, travelItem.getRating());
    }

    @Test
    public void testSetRating() {
        travelItem.setRating(5.0);
        assertEquals(5.0, travelItem.getRating());
    }

    @Test
    public void testGetPrice() {
        assertEquals(500, travelItem.getPrice());
    }

    @Test
    public void testSetPrice() {
        travelItem.setPrice(600);
        assertEquals(600, travelItem.getPrice());
    }

    @Test
    public void testGetReviews() {
        assertEquals(new ArrayList<>(), travelItem.getReviews());
    }

    @Test
    public void testAddReview() {
        travelItem.addReview("Amazing place!");
        assertTrue(travelItem.getReviews().contains("Amazing place!"));
    }

    @Test
    public void testSetReview() {
        ArrayList<String> reviews = new ArrayList<String>();
        travelItem.setReviews(reviews);
        assertEquals(reviews, travelItem.getReviews());
    }

    @Test
    public void testSetDescription() {
        travelItem.setDescription("New Description");
        assertEquals("New Description", travelItem.getDescription());
    }

    @Test
    public void testGetDescription() {
        assertEquals("It is one of the 7 wonders of the world", travelItem.getDescription());
    }

    @Test
    public void testSetFavorite() {
        travelItem.setFavorite(true);
        assertTrue(travelItem.isFavorite());
    }

    @Test
    public void testIsFavorite() {
        assertFalse(travelItem.isFavorite());
    }
}
