package PresentationLayer.Screens;

import PresentationLayer.FacadeModel;
import PresentationLayer.WorkersModels.SystemManagerModel;
import PresentationLayer.WorkersModels.WorkerModel;
import PresentationLayer.WorkersModels.DriverModel;
import General.Role;
import General.LicenseType;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;


public class SystemManagerScreen implements Screen {
    private final SystemManagerModel systemManagerModel;
    private final FacadeModel facadeModel = FacadeModel.getInstance();


    public SystemManagerScreen(SystemManagerModel systemManagerModel) {
        this.systemManagerModel = systemManagerModel;
    }

    @Override
    public void show() {
        Scanner scanner = new Scanner(System.in);
        boolean keepRunning = true;

        while (keepRunning) {
            displayMenu();
            String userInput = scanner.nextLine().trim();

            switch (userInput) {
                case "1":
                    displayAllWorkers();
                    break;
                case "2":
                    handleRegisterWorker(scanner, Role.DRIVER);
                    break;
                case "3":
                    handleRegisterWorker(scanner, Role.SHIPMENT_MANAGER);
                    break;
                case "4":
                    handleRemoveWorker(scanner, Role.DRIVER);
                    break;
                case "5":
                    handleRemoveWorker(scanner, Role.SHIPMENT_MANAGER);
                    break;
                case "6":
                    System.out.println("[INFO] Returning to the previous menu...");
                    keepRunning = false;
                    break;
                default:
                    System.out.println("[WARN] Invalid selection. Please choose a number from 1 to 6.");
            }
            if (keepRunning) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
    }


    private void displayMenu() {
        System.out.println("\n*** System Manager Control Panel ***");
        System.out.println("1. List All Employees");
        System.out.println("2. Add New Driver");
        System.out.println("3. Add New Shipment Manager");
        System.out.println("4. Remove Driver by ID");
        System.out.println("5. Remove Shipment Manager by ID");
        System.out.println("6. Logout / Exit");
        System.out.print("Enter your choice: ");
    }


    private void displayAllWorkers() {
        System.out.println("\n--- Employee Roster ---");
        try {

            List<WorkerModel> employeeList = new ArrayList<>();

            if (employeeList == null || employeeList.isEmpty()) {
                System.out.println("[INFO] No employees are currently registered in the system.");
                return;
            }

            System.out.println("Registered Employees:");
            for (WorkerModel employee : employeeList) {
                System.out.println("====================");
                System.out.println("  ID: " + employee.getId());
                System.out.println("  Name: " + employee.getName());
                System.out.println("  Role: " + employee.getRole());
                System.out.println("  Phone: " + employee.getPhoneNumber());
                System.out.println("  Address: " + employee.getAddress());
                if (employee instanceof DriverModel) {
                    DriverModel driver = (DriverModel) employee;
                    System.out.println("  Licenses: " + driver.getLicenses());
                }
            }
            System.out.println("====================");

        } catch (Exception e) {
            System.out.println("[ERROR] Failed to retrieve employee list: " + e.getMessage());
        }
    }


    private void handleRegisterWorker(Scanner scanner, Role role) {
        String roleDescription = role == Role.DRIVER ? "Driver" : "Shipment Manager";
        System.out.printf("\n--- Register New %s ---\n", roleDescription);

        try {
            int employeeId = readIntInput(scanner, "Enter " + roleDescription + " ID (integer): ");
            if (employeeId <= 0) {
                System.out.println("[ERROR] Employee ID must be a positive integer.");
                return;
            }

            String name = readStringInput(scanner, "Enter " + roleDescription + " name: ");

            String phoneNumber = readStringInput(scanner, "Enter " + roleDescription + " phone number (10 digits starting with 05): ");
            if (!phoneNumber.matches("05\\d{8}")) {
                System.out.println("[ERROR] Invalid phone number format. Required: 05XXXXXXXX (10 digits).");
                return;
            }

            String address = readStringInput(scanner, "Enter " + roleDescription + " address: ");

            List<LicenseType> licenses = null;

            if (role == Role.DRIVER) {
                System.out.print("Enter driver license types (comma-separated, e.g., A,B,C): ");
                String licenseInput = scanner.nextLine().trim();
                licenses = processLicenseInput(licenseInput);

                if (licenses.isEmpty()) {
                    System.out.println("[ERROR] Registration failed: A Driver must possess at least one valid license type.");
                    return;
                }
                System.out.println("[INFO] Parsed Licenses: " + licenses);
            }

            facadeModel.workerSignUp(employeeId, name, phoneNumber, address, role, licenses);

        } catch (InputMismatchException e) {
            System.out.println("[ERROR] Invalid input type provided. Please enter the correct format (e.g., numbers for ID).");
            if(scanner.hasNextLine()) scanner.nextLine();
        } catch (Exception e) {
            System.out.println("[ERROR] An unexpected problem occurred during registration: " + e.getMessage());
        }
    }


    private void handleRemoveWorker(Scanner scanner, Role role) {
        String roleDescription = role == Role.DRIVER ? "Driver" : "Shipment Manager";
        System.out.printf("\n--- Remove %s by ID ---\n", roleDescription);

        try {
            int employeeId = readIntInput(scanner, "Enter " + roleDescription + " ID to remove: ");
            if (employeeId <= 0) {
                System.out.println("[ERROR] Employee ID must be a positive integer.");
                return;
            }

            facadeModel.removeWorker(employeeId, role);

        } catch (InputMismatchException e) {
            System.out.println("[ERROR] Invalid ID format. Please enter an integer.");
            if(scanner.hasNextLine()) scanner.nextLine();
        } catch (Exception e) {
            System.out.println("[ERROR] An unexpected problem occurred during removal: " + e.getMessage());
        }
    }


    private List<LicenseType> processLicenseInput(String licenseTypesInput) {
        List<LicenseType> validLicenses = new ArrayList<>();
        if (licenseTypesInput == null || licenseTypesInput.trim().isEmpty()) {
            System.out.println("[WARN] No license types were entered.");
            return validLicenses;
        }

        String[] potentialLicenses = licenseTypesInput.split(",");
        for (String typeStr : potentialLicenses) {
            String formattedType = typeStr.trim().toUpperCase();
            if (!formattedType.isEmpty()) {
                try {
                    LicenseType license = LicenseType.valueOf(formattedType);
                    if (!validLicenses.contains(license)) {
                        validLicenses.add(license);
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println("[WARN] Invalid license type ignored: '" + typeStr.trim() + "'");
                }
            }
        }
        return validLicenses;
    }


    private String readStringInput(Scanner scanner, String prompt) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            } else {
                System.out.println("[ERROR] Input cannot be empty. Please try again.");
            }
        }
    }


    private int readIntInput(Scanner scanner, String prompt) throws InputMismatchException {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Invalid input. Please enter a whole number.");
            }
        }
    }
}
