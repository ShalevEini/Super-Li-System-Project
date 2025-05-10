package PresentationLayer.Screens;

import DomainLayer.FacadeBL;
import General.LicenseType;
import General.Pair;
import PresentationLayer.FacadeModel;
import PresentationLayer.ShipmentsPL.ItemModel;
import PresentationLayer.ShipmentsPL.SiteModel;
import PresentationLayer.ShipmentsPL.TransportDocumentModel;
import PresentationLayer.ShipmentsPL.TransportModel;
import PresentationLayer.WorkersModels.ShipmentManagerModel;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class ShipmentManagerScreen implements Screen {

    private final ShipmentManagerModel manager;
    private final FacadeModel system = FacadeModel.getInstance();

    public ShipmentManagerScreen(ShipmentManagerModel manager) {
        this.manager = manager;
    }

    @Override
    public void show() {
        Scanner reader = new Scanner(System.in);
        while (true) {
            displayOptions();
            String selection = reader.nextLine().trim();
            if (!processSelection(selection, reader)) break;
        }
    }

    private void displayOptions() {
        System.out.println("\n*** Shipment Manager Menu ***");
        System.out.println("1. View Shipments");
        System.out.println("2. Create Shipment");
        System.out.println("3. Add Truck");
        System.out.println("4. Remove Truck");
        System.out.println("5. Exit");
        System.out.print("Your choice: ");
    }

    private boolean processSelection(String selection, Scanner reader) {
        return switch (selection) {
            case "1" -> { viewShipments(); yield true; }
            case "2" -> { createNewShipment(reader); yield true; }
            case "3" -> { addTruck(reader); yield true; }
            case "4" -> { removeTruck(reader); yield true; }
            case "5" -> false;
            default -> {
                System.out.println("[!] Invalid input, try again.");
                yield true;
            }
        };
    }

    private void viewShipments() {
        try {
            List<TransportModel> shipmentRecords = system.getAllShipmentsForManagerView();             if (shipmentRecords.isEmpty()) {
                System.out.println("No shipments recorded.");
                return;
            }
            for (TransportModel record : shipmentRecords) {
                displayShipment(record);
            }
        } catch (Exception e) {
            System.out.println("Error retrieving shipments: " + e.getMessage());
        }
    }

    private void displayShipment(TransportModel shipment) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n--- Shipment Details ---\n");
        sb.append("Date: ").append(shipment.getDateTime()).append("\n");
        sb.append("Truck: ").append(shipment.getTruck()).append("\n");
        sb.append("Driver: ").append(shipment.getDriver()).append("\n");
        sb.append("Source: ").append(shipment.getSource().getAddress()).append("\n");
        sb.append("Weight: ").append(shipment.getShipmentWeight()).append(" kg\n");
        sb.append("Destinations:\n");
        for (TransportDocumentModel doc : shipment.getDestinations()) {
            sb.append("  - ").append(doc.getDestination().getAddress()).append("\n");
        }
        System.out.println(sb);
    }

    private void createNewShipment(Scanner reader) {
        System.out.println("\n[Create Shipment]");

        LocalDateTime dateTime = askDateTime(reader);
        if (dateTime == null) return;

        String plate = askTruck(reader, dateTime);
        if (plate == null) return;

        Pair<Integer, String> driver = askDriver(reader);
        if (driver == null) return;

        if (!system.canDriveTruck(driver.getFirst(), plate)) {
            System.out.println("Driver not licensed for selected truck.");
            return;
        }

        SiteModel sourceSite = askSourceSite(reader);
        if (sourceSite == null) {
            System.out.println("[INFO] Source site selection cancelled or failed. Shipment creation aborted.");
            return;
        }

        List<TransportDocumentModel> destinations = askDestinations(reader, sourceSite);
        // VITAL CHECK HERE:
        if (destinations == null || destinations.isEmpty()) {
            System.out.println("[INFO] No valid destinations with items were specified. Shipment creation aborted.");
            return; // Exit if no destinations were successfully added
        }

        TransportModel shipment = new TransportModel(dateTime, plate, driver.getSecond(), sourceSite, destinations);
        boolean success = system.addShipment(shipment); // system is FacadeModel

        System.out.println(success ? "Shipment added successfully!" : "Failed to add shipment.");
    }

    private LocalDateTime askDateTime(Scanner reader) {
        try {
            System.out.print("Provide shipment date (yyyy-MM-dd): ");
            LocalDate date = LocalDate.parse(reader.nextLine().trim());

            System.out.print("Provide shipment time (HH:mm): ");
            LocalTime time = LocalTime.parse(reader.nextLine().trim());

            return LocalDateTime.of(date, time);
        } catch (Exception e) {
            System.out.println("Invalid date or time format.");
            return null;
        }
    }

    private String askTruck(Scanner reader, LocalDateTime dateTime) {
        System.out.print("Enter truck plate number: ");
        String input = reader.nextLine().trim();
        if (!input.isEmpty() && system.isTruckAvailable(input, dateTime)) {
            return input;
        }
        System.out.println("Truck unavailable or invalid input.");
        return null;
    }

    private Pair<Integer, String> askDriver(Scanner reader) {
        System.out.print("Insert driver ID: ");
        try {
            int id = Integer.parseInt(reader.nextLine().trim());
            String name = system.getDriverName(id);
            return new Pair<>(id, name);
        } catch (Exception e) {
            System.out.println("Error fetching driver.");
            return null;
        }
    }

    private SiteModel askSourceSite(Scanner reader) {
        List<String> locations = system.getAllSites();
        if (locations == null || locations.isEmpty()) {
            System.out.println("No available sites found.");
            return null;
        }
        for (int i = 0; i < locations.size(); i++) {
            System.out.println(i + " - " + locations.get(i));
        }
        System.out.print("Pick a source address by number: ");
        int index = Integer.parseInt(reader.nextLine().trim());
        return (index >= 0 && index < locations.size()) ? system.getSiteByAddress(locations.get(index)) : null;
    }

    private List<TransportDocumentModel> askDestinations(Scanner reader, SiteModel origin) {
        List<String> availableDestinationAddresses = new ArrayList<>(system.getAllSites());
        if (origin != null) { // Ensure origin is not null before trying to get its address
            availableDestinationAddresses.remove(origin.getAddress());
        }

        List<TransportDocumentModel> chosenDestinations = new ArrayList<>();

        // Loop to allow adding multiple destinations to the shipment
        while (!availableDestinationAddresses.isEmpty()) {
            System.out.println("\n--- Add Destination ---");
            System.out.println("Available destination sites:");
            for (int i = 0; i < availableDestinationAddresses.size(); i++) {
                System.out.println(i + " - " + availableDestinationAddresses.get(i));
            }
            System.out.print("Select destination number (e.g., 0, 1,...) or type 'done' to finish adding destinations: ");
            String inputChoice = reader.nextLine().trim();

            if (inputChoice.equalsIgnoreCase("done")) {
                break; // User is done adding destinations
            }

            int chosenIndex;
            try {
                chosenIndex = Integer.parseInt(inputChoice);
                if (chosenIndex < 0 || chosenIndex >= availableDestinationAddresses.size()) {
                    System.out.println("[ERROR] Invalid selection. Index out of range. Please try again.");
                    continue; // Restart this iteration of the while loop to re-select a destination
                }
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Invalid input. Please enter a number for the destination or 'done'.");
                continue; // Restart this iteration of the while loop
            }

            // If we reach here, chosenIndex is valid for the current availableDestinationAddresses list
            String selectedAddress = availableDestinationAddresses.get(chosenIndex);
            SiteModel selectedSiteModel = system.getSiteByAddress(selectedAddress);

            if (selectedSiteModel == null) { // Should not happen if getAllSites and getSiteByAddress are consistent
                System.out.println("[ERROR] Could not retrieve site details for " + selectedAddress + ". Please try another.");
                availableDestinationAddresses.remove(chosenIndex); // Remove problematic site from choices
                continue;
            }

            System.out.println("--- Adding Items for Destination: " + selectedSiteModel.getAddress() + " ---");
            Map<ItemModel, Integer> items = gatherItems(reader); // Your existing gatherItems method

            if (items == null || items.isEmpty()) {
                System.out.println("[INFO] No items were added for " + selectedSiteModel.getAddress() + ". This destination will not be included in the shipment.");
            } else {
                chosenDestinations.add(new TransportDocumentModel(items, selectedSiteModel));
                System.out.println("[INFO] Destination " + selectedSiteModel.getAddress() + " and its items are staged for the shipment.");
                availableDestinationAddresses.remove(chosenIndex); // Remove the successfully added destination from further choices
            }

            if (availableDestinationAddresses.isEmpty()) {
                System.out.println("[INFO] No more destination sites available to choose from.");
                break; // Exit if no more sites left to pick
            }
            // Implicitly loops back to ask for the next destination or 'done'
        }

        if (chosenDestinations.isEmpty()) {
            System.out.println("[INFO] No destinations were added to the shipment.");
            return null; // Or return an empty list, consistent with how createNewShipment handles it
        }
        return chosenDestinations;
    }

    private Map<ItemModel, Integer> gatherItems(Scanner reader) {
        Map<ItemModel, Integer> itemsMap = new HashMap<>();
        while (true) {
            System.out.print("Item name (leave empty to stop): ");
            String itemName = reader.nextLine().trim();
            if (itemName.isEmpty()) break;

            System.out.print("Item weight (kg): ");
            double weight = Double.parseDouble(reader.nextLine().trim());

            System.out.print("Quantity: ");
            int quantity = Integer.parseInt(reader.nextLine().trim());

            itemsMap.put(new ItemModel(itemName, weight), quantity);
        }
        return itemsMap;
    }

    private void addTruck(Scanner reader) {
        System.out.println("\n[Register Truck]");
        System.out.print("Truck Plate Number: ");
        String plate = reader.nextLine().trim();

        System.out.print("Truck Model: ");
        String model = reader.nextLine().trim();

        System.out.print("Truck Max Weight: ");
        double capacity = Double.parseDouble(reader.nextLine().trim());

        System.out.print("Truck License Types (separate by space): ");
        String[] types = reader.nextLine().split(" ");

        List<LicenseType> licenses = new ArrayList<>();
        for (String t : types) {
            try {
                licenses.add(LicenseType.valueOf(t.toUpperCase()));
            } catch (Exception ignored) {}
        }

        system.addTruck(plate, model, capacity, licenses);
        System.out.println("Truck successfully registered.");
    }

    private void removeTruck(Scanner reader) {
        System.out.print("Enter truck plate to delete: ");
        String plate = reader.nextLine().trim();
        system.removeTruck(plate);
        System.out.println("Truck removed.");
    }
}