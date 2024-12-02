package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import model.EventLog;
import model.Itinerary;
import model.TravelItem;
import persistence.JsonReader;
import persistence.JsonWriter;

public class ItineraryGui extends JFrame {
    private Itinerary itinerary;
    private DefaultListModel<String> travelItemsModel;
    private JList<String> travelItemsList;

    private CardLayout cardLayout; // To manage screen transitions
    private JPanel mainPanel; // Container for all screens
    private JLabel statusBar;

    private static final String FILE_PATH = "./data/itinerary.json";
    private static final String WELCOME_PAGE = "WelcomePage";
    private static final String MAIN_APP = "MainApp";

// EFFECTS: Initializes the GUI, sets up components (e.g., main panel, screens),
//          and configures event handling for window closing.
    public ItineraryGui() {
        super("Travel Itinerary");
        itinerary = new Itinerary();
        travelItemsModel = new DefaultListModel<>();
        travelItemsList = new JList<>(travelItemsModel);
    
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE); // Prevent default close behavior
        setSize(800, 600);
    

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                handleExit(); // Handle exit logic
            }
        });
    
       
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
    
       
        mainPanel.add(createWelcomePage(), WELCOME_PAGE);
        mainPanel.add(createMainAppPanel(), MAIN_APP);
    
        add(mainPanel);
        setVisible(true);
    }
    
// EFFECTS: Creates and returns the welcome screen panel with a logo, a welcome message, 
//          and a "Start" button. Clicking the "Start" button transitions to the main app screen
    private JPanel createWelcomePage() {
        JPanel welcomePanel = new JPanel(new BorderLayout());
        welcomePanel.setBackground(Color.WHITE);

        // Logo
        JLabel logoLabel = new JLabel(new ImageIcon("ProjectStarter/src/main/ui/images/TRAVELLY.jpg")); // Replace with your welcome image path
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);

        
        JLabel welcomeLabel = new JLabel("Welcome to Travel Itinerary");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 32));
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        welcomeLabel.setForeground(Color.decode("#2E8B57")); // Dark green

        // Start Button
        JButton startButton = new JButton("Start");
        startButton.setFont(new Font("Arial", Font.BOLD, 20));
        startButton.setBackground(Color.decode("#87CEEB")); // Light blue
        startButton.setForeground(Color.WHITE);
        startButton.addActionListener(e -> showMainApp());

        // Add components to the welcome panel
        welcomePanel.add(logoLabel, BorderLayout.CENTER);
        welcomePanel.add(welcomeLabel, BorderLayout.NORTH);
        welcomePanel.add(startButton, BorderLayout.SOUTH);

        return welcomePanel;
    }

    private JPanel createMainAppPanel() {
        JPanel appPanel = new JPanel(new BorderLayout());

        // Add Header Panel
        appPanel.add(createHeaderPanel(), BorderLayout.NORTH);

        // Add Menu Bar
        setJMenuBar(createMenuBar());

        // Add Main and Control Panels
        appPanel.add(createMainPanel(), BorderLayout.CENTER);
        appPanel.add(createControlPanel(), BorderLayout.SOUTH);

        // Add Status Bar
        statusBar = new JLabel("Welcome to Travel Itinerary!");
        appPanel.add(statusBar, BorderLayout.SOUTH);

        return appPanel;
    }

    private void showMainApp() {
        cardLayout.show(mainPanel, MAIN_APP); // Switch to the main app
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenuItem saveMenuItem = new JMenuItem("Save");
        JMenuItem loadMenuItem = new JMenuItem("Load");
        JMenuItem exitMenuItem = new JMenuItem("Exit");

        saveMenuItem.addActionListener(e -> saveItinerary());
        loadMenuItem.addActionListener(e -> loadItinerary());
        exitMenuItem.addActionListener(e -> confirmExit());

        fileMenu.add(saveMenuItem);
        fileMenu.add(loadMenuItem);
        fileMenu.addSeparator();
        fileMenu.add(exitMenuItem);

        JMenu actionsMenu = new JMenu("Actions");
        JMenuItem addTravelItemMenuItem = new JMenuItem("Add Travel Item");
        JMenuItem addReviewMenuItem = new JMenuItem("Add Review");
        JMenuItem filterMenuItem = new JMenuItem("Filter Travel Items");
        JMenuItem searchMenuItem = new JMenuItem("Search Travel Items");

        addTravelItemMenuItem.addActionListener(e -> addTravelItem());
        addReviewMenuItem.addActionListener(e -> addReview());
        filterMenuItem.addActionListener(e -> filterByRating());
        searchMenuItem.addActionListener(e -> searchTravelItem());

        actionsMenu.add(addTravelItemMenuItem);
        actionsMenu.add(addReviewMenuItem);
        actionsMenu.add(filterMenuItem);
        actionsMenu.add(searchMenuItem);

        menuBar.add(fileMenu);
        menuBar.add(actionsMenu);

        return menuBar;
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Color.decode("#87CEEB"));

        JLabel titleLabel = new JLabel("Travel Itinerary");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        headerPanel.add(titleLabel, BorderLayout.CENTER);

        return headerPanel;
    }

    private JPanel createMainPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JScrollPane(travelItemsList), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createControlPanel() {
        JPanel panel = new JPanel();
        JButton addButton = new JButton("Add");
        JButton saveButton = new JButton("Save");
        JButton loadButton = new JButton("Load");

        addButton.addActionListener(e -> addTravelItem());
        saveButton.addActionListener(e -> saveItinerary());
        loadButton.addActionListener(e -> loadItinerary());

        panel.add(addButton);
        panel.add(saveButton);
        panel.add(loadButton);
        return panel;
    }

// REQUIRES: Name, address, rating (0-5), and price fields must contain valid inputs.
// MODIFIES: this.itinerary, this.travelItemsModel
// EFFECTS: Prompts the user to enter travel item details via a form dialog.
//          If inputs are valid, creates a new TravelItem, adds it to the itinerary, 
//          updates the GUI list model, and logs the event.
    private void addTravelItem() {
        JPanel form = new JPanel(new GridLayout(0, 2));
        JTextField nameField = new JTextField();
        JTextField addressField = new JTextField();
        JTextField ratingField = new JTextField();
        JTextField priceField = new JTextField();
        JCheckBox ticketsBox = new JCheckBox();

        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(new JLabel("Address:"));
        form.add(addressField);
        form.add(new JLabel("Rating (0-5):"));
        form.add(ratingField);
        form.add(new JLabel("Price:"));
        form.add(priceField);
        form.add(new JLabel("Tickets Required:"));
        form.add(ticketsBox);

        int result = JOptionPane.showConfirmDialog(this, form, "Add Travel Item",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            try {
                String name = nameField.getText();
                String address = addressField.getText();
                double rating = Double.parseDouble(ratingField.getText());
                double price = Double.parseDouble(priceField.getText());
                boolean tickets = ticketsBox.isSelected();

                TravelItem item = new TravelItem(name, 0, tickets, address, rating, price, "No description");
                itinerary.addTravelItem(item);
                travelItemsModel.addElement(itemToDisplayString(item));
                statusBar.setText("Added: " + name);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid input for rating or price.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void addReview() {
        String selectedValue = travelItemsList.getSelectedValue();
        if (selectedValue != null) {
            TravelItem selectedItem = itinerary.getTravelItems().stream()
                    .filter(item -> itemToDisplayString(item).equals(selectedValue))
                    .findFirst()
                    .orElse(null);

            if (selectedItem != null) {
                String review = JOptionPane.showInputDialog(this, "Enter your review:");
                if (review != null && !review.isEmpty()) {
                    selectedItem.addReview(review);
                    statusBar.setText("Review added!");
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "No item selected.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

// MODIFIES: this.itinerary, this.travelItemsModel
// EFFECTS: Loads the itinerary from the JSON file at FILE_PATH. Updates the list
//          of travel items displayed in the GUI. If loading fails, shows an error dialog
    private void loadItinerary() {
        JsonReader reader = new JsonReader(FILE_PATH);
        try {
            itinerary = reader.read();
            travelItemsModel.clear();
            for (TravelItem item : itinerary.getTravelItems()) {
                travelItemsModel.addElement(itemToDisplayString(item));
            }
            statusBar.setText("Itinerary loaded!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Failed to load itinerary.");
        }
    }

    private String itemToDisplayString(TravelItem item) {
        return item.getName() + " | " + item.getAddress() + " | Rating: " + item.getRating() + " | $" + item.getPrice();
    }

    // REQUIRES: A valid numeric input (0-5) for the minimum rating.
// MODIFIES: this.travelItemsModel
// EFFECTS: Filters the travel items in the list to only show those with a rating
//          greater than or equal to the specified minimum. Updates the GUI list.
    private void filterByRating() {
        String input = JOptionPane.showInputDialog(this, "Enter minimum rating (0-5):");
        if (input != null) {
            try {
                double minRating = Double.parseDouble(input);
                travelItemsModel.clear();
                itinerary.getTravelItems().stream()
                        .filter(item -> item.getRating() >= minRating)
                        .forEach(item -> travelItemsModel.addElement(itemToDisplayString(item)));
                statusBar.setText("Filtered by rating: " + minRating);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid rating value.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // REQUIRES: A non-empty search query for name or address.
// MODIFIES: this.travelItemsModel
// EFFECTS: Filters the travel items in the list to only show those whose name
//          or address contains the search query. Updates the GUI list.
    private void searchTravelItem() {
        String query = JOptionPane.showInputDialog(this, "Enter name or address:");
        if (query != null) {
            travelItemsModel.clear();
            itinerary.getTravelItems().stream()
                    .filter(item -> item.getName().contains(query) || item.getAddress().contains(query))
                    .forEach(item -> travelItemsModel.addElement(itemToDisplayString(item)));
            statusBar.setText("Search completed for: " + query);
        }
    }

    // MODIFIES: FILE_PATH (overwrites saved JSON file)
// EFFECTS: Writes the current state of the itinerary to the JSON file.
//          Updates the status bar with a confirmation message

    private void saveItinerary() {
        JsonWriter writer = new JsonWriter(FILE_PATH);
        writer.write(itinerary);
        statusBar.setText("Itinerary saved!");
    }

    private void confirmExit() {
        int choice = JOptionPane.showConfirmDialog(this, "Do you want to save before exiting?",
                "Exit Confirmation", JOptionPane.YES_NO_CANCEL_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            saveItinerary();
            System.exit(0);
        } else if (choice == JOptionPane.NO_OPTION) {
            System.exit(0);
        }
    }

    private void printLog() {
    EventLog log = EventLog.getInstance();
    for (model.Event event : log) {
        System.out.println(event.toString());
    }
}

    private void handleExit() {
        int choice = JOptionPane.showConfirmDialog(this,
                "Do you want to save before exiting?", "Exit Confirmation",
                JOptionPane.YES_NO_CANCEL_OPTION);
    
        if (choice == JOptionPane.YES_OPTION) {
            saveItinerary(); // Save the itinerary if the user chooses
            printLog();      // Print all logged events
            System.exit(0);  // Exit the application
        } else if (choice == JOptionPane.NO_OPTION) {
            printLog();      // Just print logs and exit
            System.exit(0);
        }
        // Cancel does nothing
    }

    public static void main(String[] args) {
        new ItineraryGui();
    }
}
