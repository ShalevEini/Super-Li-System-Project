//package PresentationLayer;
//
//import PresentationLayer.WorkersModels.WorkerModel;
//import PresentationLayer.WorkersModels.DriverModel;
//import PresentationLayer.WorkersModels.ShipmentManagerModel;
//import PresentationLayer.WorkersModels.SystemManagerModel;
//import PresentationLayer.Screens.DriverScreen;
//import PresentationLayer.Screens.ShipmentManagerScreen;
//
//import java.util.Scanner;
//import java.util.InputMismatchException;
//
//
//public class GUI_PL {
//
//    private final Scanner inputReader = new Scanner(System.in);
//    private final FacadeModel presentationFacade;
//
//    public GUI_PL(FacadeModel facadePL) {
//        this.presentationFacade = facadePL;
//    }
//
//    public void launchApplication() {
//        System.out.println(">>> Welcome to the Logistics Management System <<<");
//        boolean continueSession = true;
//
//        while (continueSession) {
//            Integer userId = requestNumericInput("Enter User ID (or 'exit' to quit): ");
//            if (userId == null) {
//                continueSession = false;
//                break;
//            }
//
//            System.out.print("Enter Password: ");
//            String password = inputReader.nextLine().trim();
//            if (password.equalsIgnoreCase("exit")) {
//                continueSession = false;
//                break; // Allow exiting here too
//            }
//
//            WorkerModel loggedInUser = attemptLogin(userId, password);
//
//            if (loggedInUser != null) {
//                System.out.println("\nLogin Successful. Welcome " + loggedInUser.getName() + "!");
//                navigateToUserScreen(loggedInUser);
//                System.out.println("\nReturning to Login Screen..."); // Indicate return after screen closes
//            } else {
//                System.out.println("[AUTH FAILED] Invalid ID or password. Please try again.\n");
//            }
//        }
//
//        System.out.println(">>> Exiting Logistics Management System. Goodbye! <<<");
//        inputReader.close(); // Close scanner when application exits
//    }
//
//    private void navigateToUserScreen(WorkerModel user) {
//        switch (user.getRole()) {
//            case DRIVER:
//                new DriverScreen().show();
//                break;
//            case SHIPMENT_MANAGER:
////                new ShipmentManagerScreen().show();
//                break;
//            case SYSTEM_MANAGER:
//                new SystemManagerScreen((SystemManagerModel) user).show();
//                break;
//            default:
//                System.out.println("[ERROR] Unrecognized user role detected.");
//                break;
//        }
//    }
//
//    private Integer requestNumericInput(String promptMessage) {
//        Integer value = null;
//        while (value == null) {
//            System.out.print(promptMessage);
//            String lineInput = inputReader.nextLine().trim();
//
//            if (lineInput.equalsIgnoreCase("exit")) {
//                return null;
//            }
//
//            try {
//                value = Integer.parseInt(lineInput);
//            } catch (NumberFormatException e) {
//                System.out.println("[INPUT ERROR] Please enter a valid number or 'exit'.");
//            }
//        }
//        return value;
//    }
//
//    private WorkerModel attemptLogin(int userId, String password) {
//        // Currently, password is not used in the login logic provided.
//        // Assuming facadePL.login only needs the ID as per the original code.
//        // If password validation is added in FacadePL, pass it here.
//        try {
//            return presentationFacade.login(userId, password);
//        } catch (Exception e) {
//            // Catch potential exceptions from the facade layer during login attempt
//            System.out.println("[LOGIN ERROR] An issue occurred during login: " + e.getMessage());
//            return null;
//        }
//    }
//}
