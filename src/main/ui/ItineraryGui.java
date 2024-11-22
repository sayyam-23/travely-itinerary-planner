package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import model.Itinerary;
import model.TravelItem;
import persistence.JsonReader;
import persistence.JsonWriter;
import java.util.stream.Collectors;

public class ItineraryGui extends JFrame {
    private Itinerary itinerary;
    private DefaultListModel<String> travelItemsModel;
    private JList<String> travelItemsList;

    private static final String FILE_PATH = "./data/itinerary.json";

    public ItineraryGui() {
        super("Travel Itinerary");
        itinerary = new Itinerary();
        travelItemsModel = new DefaultListModel<>();
        travelItemsList = new JList<>(travelItemsModel);

        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(800, 600);
        setLayout(new BorderLayout());

        // Add Menu Bar
        setJMenuBar(createMenuBar());

        // Add Panels
        add(createMainPanel(), BorderLayout.CENTER);
        add(createControlPanel(), BorderLayout.SOUTH);

        // Exit Confirmation
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                confirmExit();
            }
        });

        // Show Splash Screen
        showSplashScreen();

        setVisible(true);
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // File Menu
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

        // Actions Menu
        JMenu actionsMenu = new JMenu("Actions");
        JMenuItem addTravelItemMenuItem = new JMenuItem("Add Travel Item");
        JMenuItem filterMenuItem = new JMenuItem("Filter Travel Items");
        JMenuItem searchMenuItem = new JMenuItem("Search Travel Items");

        addTravelItemMenuItem.addActionListener(e -> addTravelItem());
        filterMenuItem.addActionListener(e -> filterByRating());
        searchMenuItem.addActionListener(e -> searchTravelItem());

        actionsMenu.add(addTravelItemMenuItem);
        actionsMenu.add(filterMenuItem);
        actionsMenu.add(searchMenuItem);

        // Help Menu
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutMenuItem = new JMenuItem("About");
        aboutMenuItem.addActionListener(e -> showAboutDialog());

        helpMenu.add(aboutMenuItem);

        menuBar.add(fileMenu);
        menuBar.add(actionsMenu);
        menuBar.add(helpMenu);

        return menuBar;
    }

    private JPanel createMainPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JScrollPane(travelItemsList), BorderLayout.CENTER);
        travelItemsList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                displayTravelItemImage(travelItemsList.getSelectedValue());
            }
        });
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
            String name = nameField.getText();
            String address = addressField.getText();
            double rating = Double.parseDouble(ratingField.getText());
            double price = Double.parseDouble(priceField.getText());
            boolean tickets = ticketsBox.isSelected();

            TravelItem item = new TravelItem(name, 0, tickets, address, rating, price, "No description");
            itinerary.addTravelItem(item);
            travelItemsModel.addElement(name + " - " + address);
        }
    }

    private void saveItinerary() {
        JsonWriter writer = new JsonWriter(FILE_PATH);
        writer.write(itinerary);
        JOptionPane.showMessageDialog(this, "Itinerary saved!");
    }

    private void loadItinerary() {
        JsonReader reader = new JsonReader(FILE_PATH);
        try {
            itinerary = reader.read();
            travelItemsModel.clear();
            for (TravelItem item : itinerary.getTravelItems()) {
                travelItemsModel.addElement(item.getName() + " - " + item.getAddress());
            }
            JOptionPane.showMessageDialog(this, "Itinerary loaded!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Failed to load itinerary.");
        }
    }

    private void filterByRating() {
        String input = JOptionPane.showInputDialog(this, "Enter minimum rating (0-5):");
        if (input != null) {
            double minRating = Double.parseDouble(input);
            travelItemsModel.clear();
            itinerary.getTravelItems().stream()
                    .filter(item -> item.getRating() >= minRating)
                    .forEach(item -> travelItemsModel.addElement(item.getName() + " - " + item.getAddress()));
        }
    }

    private void searchTravelItem() {
        String query = JOptionPane.showInputDialog(this, "Enter name or address:");
        if (query != null) {
            travelItemsModel.clear();
            itinerary.getTravelItems().stream()
                    .filter(item -> item.getName().contains(query) || item.getAddress().contains(query))
                    .forEach(item -> travelItemsModel.addElement(item.getName() + " - " + item.getAddress()));
        }
    }

    private void showAboutDialog() {
        JOptionPane.showMessageDialog(this, "Travel Itinerary Application\nVersion 1.0", 
                "About", JOptionPane.INFORMATION_MESSAGE);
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

    private void showSplashScreen() {
        JWindow splash = new JWindow();
        JLabel splashLabel = new JLabel(new ImageIcon("path_to_splash_image.jpg"));
        splash.getContentPane().add(splashLabel);
        splash.setSize(500, 300);
        splash.setLocationRelativeTo(null);
        splash.setVisible(true);

        Timer timer = new Timer(3000, e -> splash.dispose());
        timer.setRepeats(false);
        timer.start();
    }

    private void displayTravelItemImage(String selectedValue) {
        if (selectedValue != null) {
            JLabel imageLabel = new JLabel(new ImageIcon("path_to_image.jpg"));
            JOptionPane.showMessageDialog(this, imageLabel, "Travel Item Image", JOptionPane.PLAIN_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new ItineraryGui();
    }
}
