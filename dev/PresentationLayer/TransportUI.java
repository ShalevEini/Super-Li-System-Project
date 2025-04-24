package PresentationLayer;

import DomainLayer.DriverBL;
import DomainLayer.SiteBL;
import DomainLayer.TransportBL;
import DomainLayer.TruckBL;
import Service.TransportSL; // The crucial dependency for all operations

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Provides a console-based user interface for interacting with the TransportService.
 * Handles user input, displays menus and results, and calls service layer methods.
 */
public class TransportUI {

    private TransportSL service; // Holds the reference to the service layer
    private Scanner scanner;          // Used for reading user input from the console
    // Defines the specific format expected for date/time input
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    /**
     * Constructor: Initializes the UI with a TransportService instance.
     * @param service The TransportService to use for operations.
     */
    public TransportUI(TransportSL service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Starts the main interaction loop of the console UI.
     * Displays the menu, reads user choice, handles the choice, and repeats until exit.
     */
    public void start() {
        int choice;
        do {
            printMenu(); // Display available options
            choice = readIntInput("Enter your choice: "); // Get user's selection

            // ** Central Error Handling **
            // This try-catch block handles errors coming from the Service layer
            // (e.g., validation errors, resource not found, business rule violations)
            try {
                handleChoice(choice); // Execute the action based on user choice
            } catch (Exception e) {
                // Display a user-friendly error message from the caught exception
                System.err.println("Operation Failed: " + e.getMessage());
                // For debugging, uncomment the next line to see the full error stack trace:
                // e.printStackTrace();
            }
        } while (choice != 0); // Continue until the user chooses option 0 (Exit)

        System.out.println("Exiting Transport Management System.");
        scanner.close(); // Release the scanner resource
    }

    /**
     * Prints the main menu options to the console.
     */
    private void printMenu() {
        System.out.println("\n--- Transport Management Menu ---");
        System.out.println("1. Create New Transport");
        System.out.println("2. Add Destination to Transport");
        System.out.println("3. Add Item to Transport Document");
        System.out.println("4. View All Transports");
        System.out.println("5. View All Trucks");
        System.out.println("6. View All Sites");
        System.out.println("7. View All Drivers (Sample)");
        System.out.println("8. Change Transport Truck");
        System.out.println("9. Change Transport Driver");
        System.out.println("10. Update Transport Status");
        System.out.println("11. Add New Truck");
        System.out.println("12. Add New Site");
        System.out.println("13. Add New Driver (Sample)");
        // Add other necessary options here
        System.out.println("0. Exit");
        System.out.println("---------------------------------");
    }

    /**
     * Calls the appropriate action method based on the user's menu choice.
     * @param choice The integer choice made by the user.
     * @throws Exception Can throw exceptions propagated from the service layer methods.
     */
    private void handleChoice(int choice) throws Exception {
        switch (choice) {
            case 1: createTransport(); break;
            case 2: addDestination(); break;
            case 3: addItem(); break;
            case 4: viewAllTransports(); break;
            case 5: viewAllTrucks(); break;
            case 6: viewAllSites(); break;
            case 7: viewAllDrivers(); break;
            case 8: changeTransportTruck(); break;
            case 9: changeTransportDriver(); break;
            case 10: updateTransportStatus(); break;
            case 11: addNewTruck(); break;
            case 12: addNewSite(); break;
            case 13: addNewDriver(); break;
            case 0: break; // Exit choice is handled in the start() loop
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    // --- Helper Methods for Reading and Validating User Input ---

    /**
     * Reads a line of text input from the console.
     * @param prompt The message to display to the user.
     * @return The string entered by the user.
     */
    private String readStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    /**
     * Reads an integer input from the console.
     * Includes error handling for non-integer input and prompts until valid input is given.
     * @param prompt The message to display to the user.
     * @return The valid integer entered by the user.
     */
    private int readIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    /**
     * Reads a double (decimal) input from the console.
     * Includes error handling for non-numeric input and prompts until valid input is given.
     * @param prompt The message to display to the user.
     * @return The valid double entered by the user.
     */
    private double readDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number (e.g., 12.5 or 50).");
            }
        }
    }

    /**
     * Reads date and time input from the console in "YYYY-MM-DD HH:MM" format.
     * Includes error handling for incorrect format and prompts until valid input is given.
     * @param prompt The message to display to the user.
     * @return The valid LocalDateTime object parsed from the user's input.
     */
    private LocalDateTime readDateTimeInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt + " (YYYY-MM-DD HH:MM): ");
                String dateTimeStr = scanner.nextLine();
                // Parse the input using the predefined formatter
                return LocalDateTime.parse(dateTimeStr, formatter);
            } catch (DateTimeParseException e) {
                // Inform the user if the format is wrong
                System.out.println("Invalid date/time format. Please use YYYY-MM-DD HH:MM (e.g., 2025-10-21 14:30).");
            }
        }
    }


    // --- UI Action Methods (Implementing Menu Functionality) ---
    // Each method interacts with the user to get data, then calls the service layer.

    /** Handles Menu Option 1: Create New Transport */
    private void createTransport() throws Exception {
        System.out.println("\n--- Create New Transport ---");
        LocalDateTime departure = readDateTimeInput("Enter departure time");
        String truckPlate = readStringInput("Enter truck license plate: ");
        String driverName = readStringInput("Enter driver name: ");
        String sourceAddress = readStringInput("Enter source site address: ");


        // Call the service method - this might throw an exception (e.g., truck not found, bad license)
        TransportSL newTransport = service(departure, truckPlate, driverName, sourceAddress);//Add site choice| Service factory to create a new transport
        System.out.println("Successfully created Transport ID: " + newTransport.getTransportID());
    }

    /** Handles Menu Option 2: Add Destination to Transport */
    private void addDestination() throws Exception {
        System.out.println("\n--- Add Destination to Transport ---");
        int transportId = readIntInput("Enter Transport ID: ");
        String destAddress = readStringInput("Enter destination site address: ");

        // Call the service method - might throw if transport or site not found
        if (service.addDestinationToTransport(transportId, destAddress)) {
            System.out.println("Destination added successfully.");
        }
        // No 'else' needed because service throws Exception on failure
    }

    /** Handles Menu Option 3: Add Item to Transport Document */
    private void addItem() throws Exception {
        System.out.println("\n--- Add Item to Transport Document ---");
        int transportId = readIntInput("Enter Transport ID: ");
        String destAddress = readStringInput("Enter destination site address for the item: ");
        String itemName = readStringInput("Enter item name: ");
        int quantity = readIntInput("Enter quantity: ");
        double itemWeight = readDoubleInput("Enter weight PER ITEM (e.g., weight of one box): "); // Important clarification

        // Call the service method - might throw if transport/site/doc not found, or weight exceeded
        if (service.addItemToTransportDocument(transportId, destAddress, itemName, quantity, itemWeight)) {
            System.out.println("Item added successfully.");
            // Note: Weight check happens inside the service method
        }
    }

    /** Handles Menu Option 4: View All Transports */
    private void viewAllTransports() {
        System.out.println("\n--- All Transports ---");
        List<Transport> transports = service.getAllTransports(); // Get data from service
        if (transports.isEmpty()) {
            System.out.println("No transports found.");
        } else {
            // Print each object using its .toString() method defined in DomainLayer.Transport
            transports.forEach(System.out::println);
        }
        System.out.println("----------------------");
    }

    /** Handles Menu Option 5: View All Trucks */
    private void viewAllTrucks() {
        System.out.println("\n--- All Trucks ---");
        List<Truck> trucks = service.getAllTrucks();
        if (trucks.isEmpty()) {
            System.out.println("No trucks found.");
        } else {
            trucks.forEach(System.out::println); // Uses DomainLayer.Truck.toString()
        }
        System.out.println("------------------");
    }

    /** Handles Menu Option 6: View All Sites */
    private void viewAllSites() {
        System.out.println("\n--- All Sites ---");
        List<Site> sites = service.getAllSites();
        if (sites.isEmpty()) {
            System.out.println("No sites found.");
        } else {
            sites.forEach(System.out::println); // Uses DomainLayer.Site.toString()
        }
        System.out.println("-----------------");
    }

    /** Handles Menu Option 7: View All Drivers (Sample Data) */
    private void viewAllDrivers() {
        System.out.println("\n--- All Drivers (Sample Data) ---");
        // This implementation assumes drivers are mainly managed conceptually
        // or via the sample data initialization in the service.
        // A more robust implementation might have service.getAllDrivers().
        service.getDriver("Israel Israeli").ifPresent(System.out::println);
        service.getDriver("Yaffa Yoffi").ifPresent(System.out::println);
        service.getDriver("Avi Avraham").ifPresent(System.out::println);
        // Add code here if you allow adding drivers via menu option 13 and want to list them
        System.out.println("---------------------------------");
    }

    /** Handles Menu Option 8: Change Transport Truck */
    private void changeTransportTruck() throws Exception {
        System.out.println("\n--- Change Transport Truck ---");
        int transportId = readIntInput("Enter Transport ID to modify: ");
        String newTruckPlate = readStringInput("Enter NEW truck license plate: ");

        // Call service - might throw if transport/truck not found, license mismatch, or weight issue after change
        if (service.changeTransportTruck(transportId, newTruckPlate)) {
            System.out.println("Transport truck changed successfully.");
            System.out.println("Note: Overall weight might have changed. Verify transport details.");
        }
    }

    /** Handles Menu Option 9: Change Transport Driver */
    private void changeTransportDriver() throws Exception {
        System.out.println("\n--- Change Transport Driver ---");
        int transportId = readIntInput("Enter Transport ID to modify: ");
        String newDriverName = readStringInput("Enter NEW driver name: ");

        // Call service - might throw if transport/driver not found or license mismatch
        if (service.changeTransportDriver(transportId, newDriverName)) {
            System.out.println("Transport driver changed successfully.");
        }
    }

    /** Handles Menu Option 10: Update Transport Status */
    private void updateTransportStatus() throws Exception {
        System.out.println("\n--- Update Transport Status ---");
        int transportId = readIntInput("Enter Transport ID: ");
        // Provide guidance on expected input
        String newStatus = readStringInput("Enter new status (e.g., Planned, In Progress, Completed, Cancelled): ");

        // Call service - might throw if transport not found or status transition is invalid (if implemented)
        if (service.updateTransportStatus(transportId, newStatus)) {
            System.out.println("Transport status updated successfully.");
        }
    }

    /** Handles Menu Option 11: Add New Truck */
    private void addNewTruck() { // Doesn't need 'throws Exception' as service.addTruck handles its own errors internally for now
        System.out.println("\n--- Add New Truck ---");
        String plate = readStringInput("Enter license plate: ");
        String model = readStringInput("Enter model: ");
        double netWeight = readDoubleInput("Enter net weight (kg): ");
        double maxWeight = readDoubleInput("Enter max allowed weight (kg): ");
        String licenseType = readStringInput("Enter required license type (e.g., B, C): ");

        // Call service - service prints success/error messages
        service.addTruck(plate, model, netWeight, maxWeight, licenseType);
    }

    /** Handles Menu Option 12: Add New Site */
    private void addNewSite() { // Doesn't need 'throws Exception'
        System.out.println("\n--- Add New Site ---");
        String address = readStringInput("Enter site address: ");
        String contact = readStringInput("Enter contact person: ");
        String phone = readStringInput("Enter phone number: ");

        // Call service - service prints success/error messages
        service.addSite(address, contact, phone);
    }

    /** Handles Menu Option 13: Add New Driver (Sample Data) */
    private void addNewDriver() { // Doesn't need 'throws Exception'
        System.out.println("\n--- Add New Driver (Sample Data Only) ---");
        String name = readStringInput("Enter driver name: ");
        String licenseType = readStringInput("Enter license type (e.g., B, C): ");

        // Call service - service prints success/error messages
        service.addDriver(name, licenseType);
    }
}