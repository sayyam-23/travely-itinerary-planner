package ui;

import persistence.JsonReader;
import persistence.JsonWriter;
import model.Itinerary;

import java.util.Scanner;

public class Main {
    private static final String JSON_FILE = "./data/itinerary.json"; // File path for saving/loading
    private static JsonWriter jsonWriter;
    private static JsonReader jsonReader;
    private static Itinerary itinerary;

    public static void main(String[] args) throws Exception {
        jsonWriter = new JsonWriter(JSON_FILE);
        jsonReader = new JsonReader(JSON_FILE);
        Scanner scanner = new Scanner(System.in);

        // Load itinerary if the user chooses to do so
        System.out.println("Do you want to load a saved itinerary? (yes/no)");
        String loadOption = scanner.nextLine();
        if (loadOption.equalsIgnoreCase("yes")) {
            try {
                itinerary = jsonReader.load();
                System.out.println("Itinerary loaded successfully.");
            } catch (Exception e) {
                System.out.println("Error loading itinerary. Starting with a new itinerary.");
                itinerary = new Itinerary();
            }
        } else {
            itinerary = new Itinerary(); // Start with a new itinerary if not loading
        }

        // Launch the UI to interact with the itinerary
        new ItineraryUi(itinerary);

        // Save itinerary if the user chooses to do so
        System.out.println("Do you want to save your itinerary before exiting? (yes/no)");
        String saveOption = scanner.nextLine();
        if (saveOption.equalsIgnoreCase("yes")) {
            try {
                jsonWriter.save(itinerary);
                System.out.println("Itinerary saved successfully.");
            } catch (Exception e) {
                System.out.println("Error saving itinerary.");
            }
        }

        System.out.println("Goodbye!");
    }
}
