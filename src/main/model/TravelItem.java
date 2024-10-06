package model;

import java.util.ArrayList;

/**
 * Represents an item in the travel wishlist, which can be a location,
 * a restaurant, tourist spot, etc.
 *  Each TravelItem contains details such as the name, phone number, availability of tickets, 
 * address, rating, price, reviews, and a description. Additionally, a TravelItem can 
 * be marked as a "favorite" by the user.
 */
public class TravelItem {
    private String name;
    private int phoneNumber;
    private boolean tickets;
    private String address;
    private double rating;
    private double price;
    private ArrayList<String> reviews;
    private String description;
    private boolean favorite;

    public TravelItem(String name, int phoneNumber, boolean tickets, String address, 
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public boolean getTickets() {
        return tickets;
    }

    public void setTickets(boolean tickets) {
        this.tickets = tickets;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public ArrayList<String> getReviews() {
        return reviews;
    }

    public void setReviews(ArrayList<String> reviews) {
        this.reviews = reviews;
    }

    public void addReview(String review) {
        this.reviews.add(review);
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isFavorite() {
        return favorite;
    }

    public void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }
}


