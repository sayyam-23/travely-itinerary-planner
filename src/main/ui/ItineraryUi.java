package ui;

import java.util.Scanner;
import model.Itinerary;
import model.TravelItem;
import persistence.JsonWriter;
import persistence.JsonReader;
import java.io.IOException;

public class ItineraryUi {

    private static Itinerary itinerary = new Itinerary();
    private static Scanner scanner = new Scanner(System.in);
    private static final String JSON_FILE = "./data/itinerary.json"; // File path for JSON
    private static JsonWriter jsonWriter = new JsonWriter(JSON_FILE);
    private static JsonReader jsonReader = new JsonReader(JSON_FILE);

    public ItineraryUi() {
        start();
    }

    private void start() {

        boolean exit = false;

        while (!exit) {
            printMainMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            exit = handleUserChoice(choice);
        }
    }

    private boolean handleUserChoice(int choice) {
        switch (choice) {
            case 1:
                addTravelItem();
                break;
            case 2:
                removeTravelItem();
                break;
            case 3:
                viewItinerary();
                break;
            case 4:
                clearItinerary();
                return true;
            case 5:
                saveItinerary();
                break;
            case 6:
                loadItinerary();
                break;
            case 7:
                System.out.println("Exiting the application.");
                return true;
            default:
                System.out.println("Invalid choice. Please select again.");
                break;
        }
        return false;
    }

    private static void printMainMenu() {

        System.out.println("\nWelcome to the Travel Itinerary Application");
        System.out.println("1. Add Travel Item");
        System.out.println("2. Remove Travel Item");
        System.out.println("3. View Itinerary");
        System.out.println("4. Clear Itinerary");
        System.out.println("5. Save Itinerary");
        System.out.println("6. Load Itinerary");
        System.out.println("7. Exit");
        System.out.print("Please enter your choice: ");
    }

    private static void addTravelItem() {
        System.out.println("\nAdd a New Travel Item:");

        System.out.print("Enter the name: ");
        String name = scanner.nextLine();

        System.out.print("Enter the location: ");
        String location = scanner.nextLine();

        System.out.print("Enter the rating (0.0 to 5.0): ");
        double rating = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Enter the price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Enter the phone number: ");
        int phoneNumber = scanner.nextInt();

        System.out.print("Is the place open now? (true/false): ");
        boolean isOpen = scanner.nextBoolean();
        scanner.nextLine();

        System.out.print("Enter a brief description: ");
        String description = scanner.nextLine();

        TravelItem newItem = new TravelItem(name, phoneNumber, isOpen, location, rating, price, description);
        itinerary.addTravelItem(newItem);

        System.out.println("\nTravel Item added successfully.");
    }

    private static void removeTravelItem() {
        System.out.println("\nRemove a Travel Item:");

        if (itinerary.size() == 0) {
            System.out.println("No travel items in the itinerary.");
            return;
        }

        System.out.println("Enter the index of the travel item to remove:");
        for (int i = 0; i < itinerary.size(); i++) {
            System.out.println((i + 1) + ". " + itinerary.getTravelItems().get(i).getName() + " - "
                    + itinerary.getTravelItems().get(i).getDescription());
        }

        int index = scanner.nextInt() - 1;
        scanner.nextLine();

        if (index >= 0 && index < itinerary.size()) {
            TravelItem removedItem = itinerary.getTravelItems().get(index);
            itinerary.removeTravelItem(removedItem);
            System.out.println("\nTravel Item removed successfully.");
        } else {
            System.out.println("Invalid index.");
        }
    }

    private static void viewItinerary() {
        System.out.println("\nCurrent Itinerary:");

        if (itinerary.size() == 0) {
            System.out.println("No travel items in the itinerary.");
            return;
        }

        for (int i = 0; i < itinerary.size(); i++) {
            TravelItem item = itinerary.getTravelItems().get(i);
            System.out.println((i + 1) + ". " + item.getName() + " - " + item.getDescription() + ", Rating: "
                    + item.getRating() + ", Price: " + item.getPrice() + " Address" + item.getAddress());
        }
    }

    private static void clearItinerary() {
        System.out.println("\nAre you sure you want to clear the entire itinerary? (yes/no)");
        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("yes")) {
            itinerary.clearItinerary();
            System.out.println("Itinerary cleared successfully.");
        } else {
            System.out.println("Clear operation cancelled.");
        }
    }

    private static void saveItinerary() {
        try {
            jsonWriter.save(itinerary);
            System.out.println("Itinerary saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving itinerary: " + e.getMessage());
        }
    }

    // Load the itinerary from a JSON file
    private static void loadItinerary() {
        try {
            itinerary = jsonReader.load();
            System.out.println("Itinerary loaded successfully.");
        } catch (IOException e) {
            System.out.println("Error loading itinerary: " + e.getMessage());
        }
    }
}
