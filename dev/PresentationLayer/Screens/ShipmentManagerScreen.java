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
            List<TransportModel> shipmentRecords = system.getShipmentsByDriver(manager.getId());
            if (shipmentRecords.isEmpty()) {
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
        if (sourceSite == null) return;

        List<TransportDocumentModel> destinations = askDestinations(reader, sourceSite);
        if (destinations == null) return;

        TransportModel shipment = new TransportModel(dateTime, plate, driver.getSecond(), sourceSite, destinations);
        boolean success = system.addShipment(shipment);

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
        List<String> destinations = new ArrayList<>(system.getAllSites());
        destinations.remove(origin.getAddress());

        List<TransportDocumentModel> result = new ArrayList<>();
        while (!destinations.isEmpty()) {
            for (int i = 0; i < destinations.size(); i++) {
                System.out.println(i + " - " + destinations.get(i));
            }
            System.out.print("Select destination number: ");
            int idx = Integer.parseInt(reader.nextLine().trim());

            SiteModel selectedSite = system.getSiteByAddress(destinations.get(idx));
            Map<ItemModel, Integer> items = gatherItems(reader);
            result.add(new TransportDocumentModel(items, selectedSite));

            destinations.remove(idx);
            System.out.print("Add another destination? (yes/no): ");
            if (!reader.nextLine().equalsIgnoreCase("yes")) break;
        }
        return result.isEmpty() ? null : result;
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