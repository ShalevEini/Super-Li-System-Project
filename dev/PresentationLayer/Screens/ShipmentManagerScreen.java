package PresentationLayer.Screens;

import DomainLayer.FacadeBL;
import DomainLayer.ShipmentsBL.SiteBL;
import General.Pair;
import PresentationLayer.FacadeModel;
import PresentationLayer.ShipmentsPL.SiteModel;
import PresentationLayer.ShipmentsPL.TransportDocumentModel;
import PresentationLayer.ShipmentsPL.TransportModel;
import PresentationLayer.WorkersModels.ShipmentManagerModel;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ShipmentManagerScreen implements Screen {
    private final ShipmentManagerModel shipmentManagerModel;
    private final FacadeModel facadeModel = FacadeModel.getInstance();

    public ShipmentManagerScreen(ShipmentManagerModel shipmentManagerModel) {
        this.shipmentManagerModel = shipmentManagerModel;
    }

    @Override
    public void show() {
        Scanner scanner = new Scanner(System.in);
        while (true){
            System.out.println("------ SHIPMENT MANAGER SCREEN ------");
            System.out.println("1. View all shipments");
            System.out.println("2. Add shipment");
            System.out.println("3. Add Truck");
            System.out.println("4. Delete truck");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    viewAllShipments();
                    break;
                case "2":
                    addShipment(scanner);
                    break;
                case "3":
                    addTruck(scanner);
                    break;
                case "4":
                    deleteTruck(scanner);
                    break;
                case "5":
                    return;
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }
    }

    private void viewAllShipments() {
        try {
            List<TransportModel> shipments = facadeModel.getShipmentsByDriver(shipmentManagerModel.getId());
            if (shipments.isEmpty()) {
                System.out.println("No shipments found for this shipment manager.");
                return;
            }
            System.out.println("Shipments:");
            for (TransportModel shipment : shipments) {
                System.out.println("------------------------------------");
                System.out.println("Shipment Date: " + shipment.getDateTime());
                System.out.println("Truck License Plate: " + shipment.getTruck());
                System.out.println("Driver Name: " + shipment.getDriver());
                System.out.println("Source Address: " + shipment.getSource().getAddress());
                System.out.println("Destinations:");
                for (TransportDocumentModel destination : shipment.getDestinations()) {
                    System.out.println("- " + destination.getDestination().getAddress());
                }
                System.out.println("Total Weight: " + shipment.getShipmentWeight() + " kg");
            }
            System.out.println("------------------------------------");
        } catch (Exception e) {
            System.out.println("Error viewing shipments: " + e.getMessage());
        }
    }


    private void addShipment(Scanner scanner) {
        System.out.println("---- ADD SHIPMENT ----");

        LocalDateTime dateTime = getCorrectDateTimeForShipment(scanner);
        if (dateTime == null) return;


        String licensePlate = getCorrectTruckLicensePlate(scanner, dateTime);
        if (licensePlate == "null") return;

        Pair<Integer, String> driverNameAndID = getCorrectDriverNameAndID(scanner);
        if(driverNameAndID==null ) return;

        int driverId = driverNameAndID.getFirst();
        String driverName = driverNameAndID.getSecond();

        if(validDriver(scanner, driverId, licensePlate)) return;

        SiteModel source = getCorrectSource(scanner);
        if(source == null) return;

        List<TransportDocumentModel> destinations = getCorrectDestinations(scanner, source);

        TransportModel shipment = new TransportModel(dateTime, licensePlate, driverName, source, destinations);
    }

    private LocalDateTime getCorrectDateTimeForShipment(Scanner scanner) {
        for (int i=0; i<5; i++){
            LocalDateTime dateTime = getCorrectDateTime(scanner);
            if (dateTime != null || !dateTime.isAfter(LocalDateTime.now())) {
                return dateTime;
            } else {
                System.out.println("Invalid date/time. try again");
            }
        }
        System.out.println("Too many invalid attempts");
        return null;
    }

    private LocalDateTime getCorrectDateTime(Scanner scanner) {
        LocalTime time = null;
        for (int i=0; i<5; i++){
            System.out.println("Enter shipment time (HH:MM):");
            String timeInput = scanner.nextLine();
            try {
                time = LocalTime.parse(timeInput, DateTimeFormatter.ofPattern("HH:mm"));
                break;
            } catch (Exception e) {
                System.out.println("Invalid time format. Please try again.");
            }
        }
        if(time == null){
            System.out.println("Too many invalid attempts");
            return null;
        }

        LocalDate date = null;
        for (int i=0; i<5; i++){
            System.out.println("Enter shipment date (YYYY-MM-DD):");
            String dateInput = scanner.nextLine();
            try {
                date = LocalDate.parse(dateInput, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                break;
            } catch (Exception e) {
                System.out.println("Invalid date format. Please try again.");
            }
        }
        if (date == null){
            System.out.println("Too many invalid attempts");
            return null;
        }
        return LocalDateTime.of(date, time);
    }

    private String getCorrectTruckLicensePlate(Scanner scanner, LocalDateTime shipmentDateTime) {
        System.out.print("Enter truck license plate (numbers only): ");
        for (int i=0; i < 5; i++) {
            String licensePlate = scanner.nextLine().trim();
            if (licensePlate.isEmpty() || !licensePlate.matches("\\d+")) {
                System.out.println("Invalid input. License plate must be numbers only and not empty.");
                continue;
            } else if (facadeModel.isTruckAvailable(licensePlate, shipmentDateTime)) {
                return licensePlate;
            }
            System.out.println("Truck not available, try again.");
        }
        System.out.println("Too many invalid attempts.");
        return null;
    }

    private Pair<Integer,String> getCorrectDriverNameAndID(Scanner scanner) {
        System.out.print("Enter driver ID: ");
        for (int i = 0; i < 5; i++) {
            int driverID;
            String input = scanner.nextLine().trim();
            try {
                driverID = Integer.parseInt(input);
                return new Pair<>(driverID, facadeModel.getDriverName(driverID));
            } catch (NumberFormatException e) {
                System.out.println("DriverID must be a number. Try again.");
            } catch (IllegalArgumentException e) {
                System.out.println("Driver not found. Try again.");
            }
        }
        System.out.println("Too many invalid attempts.");
        return null;
    }

    private boolean validDriver(Scanner scanner, int driverID, String licensePlate) {
        for (int i=0; i<5; i++){
            if (facadeModel.canDriveTruck(driverID, licensePlate)) {
                return true;
            }
            Pair<Integer, String> driverNameAndID = getCorrectDriverNameAndID(scanner);
            if (driverNameAndID == null) {
                return false;
            }
            driverID = driverNameAndID.getFirst();
        }
        System.out.println("Too many invalid attempts.");
        return false;
    }

    private SiteModel getCorrectSource(Scanner scanner) {
        System.out.print("Enter source address: ");
        for (int i=0; i<5; i++) {
            SiteModel source = getSite(scanner);
        }
    }

    private SiteModel getSite(Scanner scanner) {
        while (true) {
            List<String> sources = facadeModel.getAllSites();
            if (sources.isEmpty() || sources == null) {

                    System.out.println("No sources available.");
                    return null;
            }
            int index = 0;
            System.out.println("Available sources:");
            for (String source : sources) {
                System.out.println((index++) + ". " + source);
            }
            System.out.print("Enter the index of the source: ");
            String input = readToInt(scanner);
            }
        }
    }

    private int readToInt(Scanner scanner){
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private void addTruck() {
        System.out.println("Adding a new truck...");
        // Implement the logic to add a new truck
    }

    private void deleteTruck() {
        System.out.println("Deleting a truck...");
        // Implement the logic to delete a truck
    }

}
