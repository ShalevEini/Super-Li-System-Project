package PresentationLayer.Screens;

import DomainLayer.ShipmentsBL.*;
import DomainLayer.WorkersBL.DriverBL;
import PresentationLayer.BackendController;
import PresentationLayer.ShipmentsPL.TransportModel;

import java.util.*;

public class TransportScreen {
    private final BackendController controller = new BackendController();
    private final Scanner scanner = new Scanner(System.in);

    public void start() {
        System.out.println("=== Welcome to Transportation Module ===");
        //controller.CreateData();

        boolean stop = false;
        while (!stop) {
            System.out.println("\nChoose an action:");
            System.out.println("1. Add Transport");
            System.out.println("2. View Transport");
            System.out.println("3. Remove Transport");
            System.out.println("4. Exit");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addTransport();
                    break;
                case "2":
                    viewTransport();
                    break;
                case "3":
                    removeTransport();
                    break;
                case "4":
                    stop = true;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void addTransport() {
        try {
            System.out.println("Enter transport ID (number):");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.println("Enter transport date (yyyy-MM-dd):");
            Date date = parseDate(scanner.nextLine());

            System.out.println("Enter departure time (e.g., 08:30):");
            String time = scanner.nextLine();

            // Shipping Area
            System.out.println("Enter shipping area name:");
            String areaName = scanner.nextLine();
            ShippingAreaBL shippingArea = new ShippingAreaBL(areaName);

            // Truck
            System.out.println("Enter truck license number:");
            String license = scanner.nextLine();
            System.out.println("Enter truck model:");
            String model = scanner.nextLine();
            System.out.println("Enter truck net weight:");
            double netWeight = Double.parseDouble(scanner.nextLine());
            System.out.println("Enter truck max weight:");
            double maxWeight = Double.parseDouble(scanner.nextLine());
            TruckBL truck = new TruckBL(license, model, netWeight, maxWeight);

            // Driver
            System.out.println("Enter driver ID:");
            String driverId = scanner.nextLine();
            System.out.println("Enter driver name:");
            String driverName = scanner.nextLine();
            System.out.println("Enter license type:");
            String licenseType = scanner.nextLine();
            DriverBL driver = new DriverBL(driverId, driverName, licenseType);

            // Source site
            System.out.println("Enter source site address:");
            String sourceAddress = scanner.nextLine();
            System.out.println("Enter source phone:");
            String sourcePhone = scanner.nextLine();
            System.out.println("Enter contact person:");
            String contact = scanner.nextLine();
            SiteBL source = new SiteBL(sourceAddress, sourcePhone, contact);

            // Destinations
            List<SiteBL> destinations = new ArrayList<>();
            System.out.println("How many destination sites?");
            int destCount = Integer.parseInt(scanner.nextLine());
            for (int i = 0; i < destCount; i++) {
                System.out.println("Destination #" + (i + 1));
                System.out.println("Address:");
                String addr = scanner.nextLine();
                System.out.println("Phone:");
                String phone = scanner.nextLine();
                System.out.println("Contact:");
                String contactPerson = scanner.nextLine();
                destinations.add(new SiteBL(addr, phone, contactPerson));
            }

            // Items
            List<ItemBL> items = new ArrayList<>();
            System.out.println("Enter document number:");
            int docNumber = Integer.parseInt(scanner.nextLine());
            System.out.println("How many items?");
            int itemCount = Integer.parseInt(scanner.nextLine());
            for (int i = 0; i < itemCount; i++) {
                System.out.println("Item #" + (i + 1));
                System.out.println("Name:");
                String itemName = scanner.nextLine();
                System.out.println("Weight:");
                double itemWeight = Double.parseDouble(scanner.nextLine());
                items.add(new ItemBL(itemName, itemWeight));
            }

            TransportDocumentBL document = new TransportDocumentBL(docNumber, items);

            TransportBL transport = new TransportBL(date, time, truck, driver, source, destinations, document, shippingArea);
            TransportModel transportModel = controller.addTransport(id, transport);

            System.out.println("\nTransport added successfully:");
            System.out.println(transportModel);

        } catch (Exception e) {
            System.out.println("Error adding transport: " + e.getMessage());
        }
    }

    private void viewTransport() {
        try {
            System.out.println("Enter transport ID:");
            int id = Integer.parseInt(scanner.nextLine());

            TransportModel model = controller.getTransport(id);
            System.out.println("\nTransport Details:");
            System.out.println(model);
        } catch (Exception e) {
            System.out.println("Error retrieving transport: " + e.getMessage());
        }
    }

    private void removeTransport() {
        try {
            System.out.println("Enter transport ID to remove:");
            int id = Integer.parseInt(scanner.nextLine());

            controller.removeTransport(id);
            System.out.println("Transport removed.");
        } catch (Exception e) {
            System.out.println("Error removing transport: " + e.getMessage());
        }
    }

    private Date parseDate(String str) throws Exception {
        return new java.text.SimpleDateFormat("yyyy-MM-dd").parse(str);
    }
    public static void main(String[] args) {
        TransportScreen screen = new TransportScreen();
        screen.start();
    }

}
