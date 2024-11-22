package model;

import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.Objects;

/**
 * Represents an item in the travel wishlist, which can be a location,
 * a restaurant, tourist spot, etc.
 * Each TravelItem contains details such as the name, phone number, availability
 * of tickets,
 * address, rating, price, reviews, and a description. Additionally, a
 * TravelItem can
 * be marked as a "favorite" by the user.
 */
public class TravelItem {
    private String name;
    private long phoneNumber;
    private boolean tickets;
    private String address;
    private double rating;
    private double price;
    private ArrayList<String> reviews;
    private String description;
    private boolean favorite;

    public TravelItem(String name, long phoneNumber, boolean tickets, String address,
            double rating, double price, String description) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.tickets = tickets;
        this.address = address;
        this.rating = rating;
        this.price = price;
        this.reviews = new ArrayList<>();
        this.description = description;
        this.favorite = false;
    }

    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("phoneNumber", phoneNumber);
        json.put("tickets", tickets);
        json.put("address", address);
        json.put("rating", rating);
        json.put("price", price);
        json.put("description", description);
        json.put("favorite", favorite);
        return json;
    }

    public static TravelItem fromJson(JSONObject json) {
    String name = json.getString("name");
    long phoneNumber = json.getLong("phoneNumber");
    boolean tickets = json.getBoolean("tickets");
    String address = json.getString("address");
    double rating = json.getDouble("rating");
    double price = json.getDouble("price");
    String description = json.getString("description");
    boolean favorite = json.getBoolean("favorite"); // Handle favorite field

    TravelItem item = new TravelItem(name, phoneNumber, tickets, address, rating, price, description);
    item.setFavorite(favorite); // Set favorite

    // Handle reviews
    if (json.has("reviews")) {
        JSONArray reviewArray = json.getJSONArray("reviews");
        for (int i = 0; i < reviewArray.length(); i++) {
            item.addReview(reviewArray.getString(i));
        }
    }

    return item;
}


    // EFFECTS : return the name of the location

    public String getName() {
        return name;
    }

    // REQUIRES: name must not be null or empty.
    // MODIFIES: this
    // EFFECTS: Sets the name of the location.
    public void setName(String name) {
        this.name = name;
    }

    // EFFECTS : returns the phone number of the selected location

    public long getPhoneNumber() {
        return phoneNumber;
    }

    // REQUIRES: phoneNumber must be a valid integer.
    // MODIFIES: this
    // EFFECTS: Sets the phone number of the location.
    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    // EFFECTS : returns if the tickets are required for the address or not

    public boolean getTickets() {
        return tickets;
    }
    // MODIFIES: this
    // EFFECTS: Sets whether tickets are required for the location.

    public void setTickets(boolean tickets) {
        this.tickets = tickets;
    }
    // EFFECTS : returns the address location

    public String getAddress() {
        return address;
    }

    // REQUIRES: address must not be null or empty.
    // MODIFIES: this
    // EFFECTS: Sets the address of the location.

    public void setAddress(String address) {
        this.address = address;
    }
    // EFFECTS : returns the rating of the location

    public double getRating() {
        return rating;
    }
    // REQUIRES: rating must be between 0 and 5.
    // MODIFIES: this
    // EFFECTS: Sets the rating of the location.

    public void setRating(double rating) {
        this.rating = rating;
    }
    // EFFECTS : returns the price of the location

    public double getPrice() {
        return price;
    }
    // REQUIRES: price must be > 0
    // MODIFIES: this
    // EFFECTS: Sets the price of the location.

    public void setPrice(double price) {
        this.price = price;
    }
    // EFFECTS : returns the list of reviews for the specific location

    public ArrayList<String> getReviews() {
        return reviews;
    }

    // MODIFIES: this
    // EFFECTS: Sets the list of reviews for the location.
    public void setReviews(ArrayList<String> reviews) {
        this.reviews = reviews;
    }
    // EFFECTS : lets you add reviews about your experience of that location

    public void addReview(String review) {
        this.reviews.add(review);
    }
    // EFFECTS : returns the description of the place

    public String getDescription() {
        return description;
    }
    // REQUIRES: description must not be null.
    // MODIFIES: this
    // EFFECTS: Sets the description of the location.

    public void setDescription(String description) {
        this.description = description;
    }
    // EFFECTS : gives the favourite status to the travelitem

    public boolean isFavorite() {
        return favorite;
    }

    // MODIFIES: this
    // EFFECTS : Sets whether the travel item is marked as a favorite.

    public void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }
    @Override
public boolean equals(Object obj) {
    if (this == obj) {
        return true;
    }
    if (obj == null || getClass() != obj.getClass()) {
        return false;
    }
    TravelItem that = (TravelItem) obj;
    return phoneNumber == that.phoneNumber &&
           tickets == that.tickets &&
           Double.compare(that.rating, rating) == 0 &&
           Double.compare(that.price, price) == 0 &&
           favorite == that.favorite &&
           name.equals(that.name) &&
           address.equals(that.address) &&
           description.equals(that.description) &&
           reviews.equals(that.reviews);
}

@Override
public int hashCode() {
    return Objects.hash(name, phoneNumber, tickets, address, rating, price, reviews, description, favorite);
}

}
