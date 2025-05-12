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

    public DriverScreen() {

    }
    public void show() {
        Scanner scanner = new Scanner(System.in);
        while(true){
            System.out.println("---DRIVER MENU---");
            System.out.println("1. View Future Shipments");
            System.out.println("2. View completed Shipments");
            System.out.println("3. Exit");
            String menuLine = "Choose an option: ";
            String answer=scanner.nextLine();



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
        System.out.println("Truck plate: " + shipment.getTruck());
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
