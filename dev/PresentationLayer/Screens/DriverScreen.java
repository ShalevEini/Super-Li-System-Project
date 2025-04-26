package PresentationLayer.Screens;

import DomainLayer.FacadeBL;
import PresentationLayer.ShipmentsPL.TransportModel;
import PresentationLayer.WorkersModel.DriverModel;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class DriverScreen {
    // This class is responsible for displaying the driver screen and handling user input.

    private final DriverModel driverModel;
    private final FacadeBL facadeBL = FacadeBL.getInstance();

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
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            if (choice == "3" || choice == null) break;

            boolean future = choice.equals("1");
            List<TransportModel> shipments;
            switch (choice) {
                case "1":
                    //get shipments from facade, filter by driver id and date.isBefore.npw()
                    break;
                case "2":
                    //get shipments from facade, filter by driver id and date.isAfter.npw()
                    break;
            }

            if (shipments.isEmpty()) {
                System.out.println("No shipments found.");
                continue;
            }
            System.out.println("\n"+(future?"Future":"Completed") +"Shipments:");
            for(int i = 0; i < shipments.size(); i++){
                TransportModel shipment = shipments.get(i);
                System.out.println((i+1) + ". " +
                        shipment.getDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")) +
                        " | Truck Plate: " + shipment.getTruck().getLicensePlate() +
                        " | Origin Site: " + shipment.getSource().getAddress() +
                        " | Weight: " + shipment.getShipmentWeight() + "kg");
            }

            System.out.print("Choose a shipment to view in detail or go back ('0' or 'back'): ");

        }
    }

    public void handleUserInput() {
        // Code to handle user input on the driver screen.
        System.out.println("Handling user input on Driver Screen");
    }
}
