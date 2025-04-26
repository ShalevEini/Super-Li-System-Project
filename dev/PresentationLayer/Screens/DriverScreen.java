package PresentationLayer.Screens;

import PresentationLayer.FacadeModel;
import PresentationLayer.ShipmentsPL.ItemModel;
import PresentationLayer.ShipmentsPL.TransportDocumentModel;
import PresentationLayer.ShipmentsPL.TransportModel;
import PresentationLayer.WorkersModels.DriverModel;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DriverScreen implements Screen {
    // This class is responsible for displaying the driver screen and handling user input.

    private final DriverModel driverModel;
    private final FacadeModel facadeBL = FacadeModel.getInstance();

    public DriverScreen(DriverModel driverModel) {
        this.driverModel = driverModel;
    }
    public void show() {
        Scanner scanner = new Scanner(System.in);
        while(true){
            System.out.println("---DRIVER MENU---");
            System.out.println("1. View Future Shipments");
            System.out.println("2. View completed Shipments");
            System.out.println("3. Exit");
            String menuLine = "Choose an option: ";
            List<String> validOptions = List.of("1", "2", "3");
            String choice = getValidInputOptions(scanner, menuLine, validOptions);
            if (choice.equals("3")) break;

            boolean future = choice.equals("1");
            List<TransportModel> shipments = new ArrayList<>();
            switch (choice) {
                case "1":
                    //get shipments from facade, filter by driver id and date.isBefore.npw()
                    break;
                case "2":
                    //get shipments from facade, filter by driver id and date.isAfter.npw()
                    break;
            }
            while (true) {
                if (shipments.isEmpty()) {
                    System.out.println("No shipments found.");
                    continue;
                }
                System.out.println("\n" + (future ? "Future" : "Completed") + "Shipments:");
                for (int i = 0; i < shipments.size(); i++) {
                    TransportModel shipment = shipments.get(i);
                    System.out.println((i + 1) + ". " +
                            shipment.getDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")) +
                            " | Truck Plate: " + shipment.getTruck().getLicensePlate() +
                            " | Origin Site: " + shipment.getSource().getAddress() +
                            " | Weight: " + shipment.getShipmentWeight() + "kg");
                }

                String menuLine2 = "Choose a shipment for more info or go back ('0' or 'back'): ";
                String choice2 = getValidInputSize(scanner, menuLine2, shipments.size());
                if (choice2 == null || choice2.equals("0")) break;

                int shipmentInfo = Integer.parseInt(choice2) - 1;
                shipmentInfo(shipments.get(shipmentInfo));

            }
        }
    }

    public String getValidInputOptions(Scanner scanner, String menuLine, List<String> validOptions) {
        while (true) {
            System.out.print(menuLine);
            String input = scanner.nextLine();
            if (validOptions.contains(input)) {
                return input;
            } else {
                System.out.println("Invalid option. Please try again.");
            }
        }
    }

    public String getValidInputSize(Scanner scanner, String menuLine, int size) {
        while (true) {
            System.out.print(menuLine);
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("back")) {
                return null;
            }
            if (input.matches("\\d+") && Integer.parseInt(input) <= size) {
                return input;
            } else {
                System.out.println("Invalid option. Please try again.");
            }
        }
    }

    public void shipmentInfo(TransportModel shipment) {
        System.out.println("Shipment date-time " + shipment.getDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
        System.out.println("Truck plate: " + shipment.getTruck().getLicensePlate());
        System.out.println("Origin site: " + shipment.getSource().getAddress());
        System.out.println("Weight leaving: " + shipment.getShipmentWeight() + "kg");
        System.out.println("Destinations:");
        for (TransportDocumentModel destination : shipment.getDestinations()) {
            System.out.println("- " + destination.getDestination().getAddress());
            System.out.println("  Items:");
            for (ItemModel item : destination.getItems().keySet()) {
                int quantity = destination.getItems().get(item.getName());
                double singleWeight = item.getWeight();
                double totalWeight = singleWeight * quantity;
                System.out.printf("  - %s | Quantity: %d | Single Item Weight: %.2f | Total Weight: %.2f%n",
                        item.getName(), quantity, singleWeight, totalWeight);
            }
        }
    }


}
