package presentationLayer;

import BuisnessLayer.Agreement;
import ServiceLayer.Response;
import Utils.Day;
import Utils.DeliveryMethod;
import Utils.PaymentTerm;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class MenuScreen {
    private final BackendController controller = new BackendController();

    public void start() {
        Scanner scanner = new Scanner(System.in);
        boolean stop = false;

        System.out.println("Do you want to load example data? (yes/no)");
        String load = scanner.nextLine();
        if (load.equalsIgnoreCase("yes")) {
            loadExampleData();
        }

        while (!stop) {
            System.out.println("Welcome! Choose role:");
            System.out.println("1. Order Manager");
            System.out.println("2. Supplier Manager");
            System.out.println("3. Item Manager");
            System.out.println("4. Exit");

            String input = scanner.nextLine();
            Role role = null;

            switch (input) {
                case "1" -> role = Role.OrderManager;
                case "2" -> role = Role.SupplierManager;
                case "3" -> role = Role.ItemManager;
                case "4" -> {
                    System.out.println("Exiting system. Goodbye!");
                    stop = true;
                }
                default -> System.out.println("Invalid choice, please try again.");
            }

            if (role != null) {
                routeToRoleScreen(role);
            }
        }
    }

    public void routeToRoleScreen(Role role) {
        switch (role) {
            case OrderManager -> OrderScreen();
            case SupplierManager -> SupplierScreen();
            case ItemManager -> ItemScreen();
        }
    }

    public void SupplierScreen() {
        Scanner scanner = new Scanner(System.in);
        boolean backToMainMenu = false;

        while (!backToMainMenu) {
            System.out.println("=== Supplier Menu ===");
            System.out.println("1. Add Supplier");
            System.out.println("2. Remove Supplier");
            System.out.println("3. View Supplier");
            System.out.println("4. Add Agreement");
            System.out.println("5. Back to Main Menu");

            String action = scanner.nextLine();

            switch (action) {
                case "1" -> {
                    int id = readInt("Enter ID:", scanner);
                    String name = readString("Enter name:", scanner);
                    String bank = readString("Enter bank account:", scanner);
                    DeliveryMethod method = DeliveryMethod.DIRECT_TO_BRANCH;
                    var response = controller.addSupplier(id, name, bank, method);
                    printResponse(response, "Supplier added.");
                }
                case "2" -> {
                    int id = readInt("Enter supplier ID to remove:", scanner);
                    var response = controller.removeSupplier(id);
                    printResponse(response, "Supplier removed.");
                }
                case "3" -> {
                    int id = readInt("Enter supplier ID:", scanner);
                    var response = controller.getSupplier(id);
                    if (response.getErrorMessage() != null) {
                        System.out.println(response.getErrorMessage());
                    } else {
                        System.out.println(response.getData());
                    }
                }
                case "4" -> {
                    int agreementId = readInt("Enter Agreement ID:", scanner);
                    int supplierId = readInt("Enter Supplier ID:", scanner);

                    var supplierCheck = controller.getSupplier(supplierId);
                    if (supplierCheck.getErrorMessage() != null) {
                        System.out.println("Supplier with ID " + supplierId + " does not exist.");
                        break;
                    }

                    System.out.println("Choose Payment Term:");
                    for (PaymentTerm pt : PaymentTerm.values()) {
                        System.out.println("- " + pt.name());
                    }
                    String ptInput = readString("Enter payment term exactly as shown above:", scanner);
                    PaymentTerm paymentTerm;
                    try {
                        paymentTerm = PaymentTerm.valueOf(ptInput.toUpperCase());
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid payment term.");
                        break;
                    }

                    System.out.println("Enter delivery days separated by comma (e.g., SUNDAY,WEDNESDAY), or type NONE for no specific days:");
                    String daysInput = scanner.nextLine().trim();
                    List<Day> deliveryDays = new ArrayList<>();
                    if (!daysInput.equalsIgnoreCase("NONE")) {
                        for (String d : daysInput.split(",")) {
                            try {
                                deliveryDays.add(Day.valueOf(d.trim().toUpperCase()));
                            } catch (IllegalArgumentException e) {
                                System.out.println("Invalid day: " + d);
                            }
                        }

                        if (deliveryDays.isEmpty()) {
                            System.out.println("No valid delivery days provided.");
                            break;
                        }
                    }

                    Agreement agreement = new Agreement(agreementId, supplierId, paymentTerm, deliveryDays);
                    var response = controller.addAgreement(agreement);
                    printResponse(response, "Agreement added successfully.");
                }
                case "5" -> {
                    System.out.println("Returning to main menu...");
                    backToMainMenu = true;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }



    public void OrderScreen() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("=== Order Menu ===");
            System.out.println("1. Create Order");
            System.out.println("2. Add Item to Order");
            System.out.println("3. View Order");
            System.out.println("4. Mark Order as Delivered");
            System.out.println("5. Back to Main Menu");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> {
                    int orderId = readInt("Enter Order ID:", scanner);
                    int supplierId = readInt("Enter Supplier ID:", scanner);
                    String name = readString("Enter Supplier Name:", scanner);
                    String contactName = readString("Enter Contact Name:", scanner);
                    String email = readString("Enter Contact Email:", scanner);
                    String phone = readString("Enter Contact Phone:", scanner);
                    DeliveryMethod method = DeliveryMethod.DIRECT_TO_BRANCH;
                    var response = controller.createOrder(orderId, supplierId, name, contactName, phone, email, new Date(), method);
                    printResponse(response, "Order created.");
                }
                case "2" -> {
                    int orderId = readInt("Enter Order ID:", scanner);
                    int supplierId = readInt("Enter Supplier ID:", scanner);
                    int catalog = readInt("Enter Item Catalog Number:", scanner);
                    int quantity = readInt("Enter Quantity:", scanner);
                    var response = controller.addItemToOrder(orderId, supplierId, catalog, quantity);
                    printResponse(response, "Item added to order.");
                }
                case "3" -> {
                    int orderId = readInt("Enter Order ID:", scanner);
                    var response = controller.getOrder(orderId);

                    if (response.getErrorMessage() != null) {
                        System.out.println(response.getErrorMessage());
                    } else {
                        System.out.println(response.getData());
                    }
                }

                case "4" -> {
                    int orderId = readInt("Enter Order ID:", scanner);
                    var response = controller.markOrderAsDelivered(orderId, new Date());
                    printResponse(response, "Order marked as delivered.");
                }
                case "5" -> {
                    System.out.println("Returning to main menu...");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    public void ItemScreen() {
        Scanner scanner = new Scanner(System.in);
        boolean backToMainMenu = false;

        while (!backToMainMenu) {
            System.out.println("=== Item Menu ===");
            System.out.println("1. Add Item");
            System.out.println("2. Get Item");
            System.out.println("3. Remove Item");
            System.out.println("4. Add Discount to Item");
            System.out.println("5. Back to Main Menu");

            String action = scanner.nextLine();

            switch (action) {
                case "1" -> {
                    String name = readString("Enter Item Name:", scanner);
                    int supplierId = readInt("Enter Supplier ID:", scanner);
                    int catalogNumber = readInt("Enter Supplier Catalog Number:", scanner);
                    double price = readDouble("Enter Price:", scanner);

                    var response = controller.addItem(name, catalogNumber, supplierId, price);
                    printResponse(response, "Item added.");
                }
                case "2" -> {
                    int supplierId = readInt("Enter Supplier ID:", scanner);
                    int catalogNumber = readInt("Enter Supplier Catalog Number:", scanner);

                    var response = controller.getItem(supplierId, catalogNumber);
                    printResponse(response, response.getData().toString());
                }
                case "3" -> {
                    int supplierId = readInt("Enter Supplier ID:", scanner);
                    int catalogNumber = readInt("Enter Supplier Catalog Number:", scanner);

                    var response = controller.removeItem(supplierId, catalogNumber);
                    printResponse(response, "Item removed.");
                }
                case "4" -> {
                    int supplierId = readInt("Enter Supplier ID:", scanner);
                    int catalogNumber = readInt("Enter Supplier Catalog Number:", scanner);
                    int quantity = readInt("Enter Quantity for Discount:", scanner);
                    double discount = readDouble("Enter Discount (e.g., 0.1 for 10%):", scanner);

                    var response = controller.addDiscountToItem(supplierId, catalogNumber, quantity, discount);
                    printResponse(response, "Discount added to item.");
                }
                case "5" -> {
                    System.out.println("Returning to main menu...");
                    backToMainMenu = true;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }



    private <T> void printResponse(Response<T> response, String successMessage) {
        if (response.getErrorMessage() != null) {
            System.out.println(response.getErrorMessage());
        } else if (response.getData() != null && !successMessage.endsWith(":")) {
            System.out.println(successMessage);
        } else if (response.getData() != null) {
            System.out.println(successMessage + response.getData());
        } else {
            System.out.println(successMessage);
        }
    }

    private int readInt(String prompt, Scanner scanner) {
        while (true) {
            System.out.println(prompt);
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, please enter a valid number.");
            }
        }
    }

    private double readDouble(String prompt, Scanner scanner) {
        while (true) {
            System.out.println(prompt);
            String input = scanner.nextLine();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, please enter a valid decimal number.");
            }
        }
    }

    private String readString(String prompt, Scanner scanner) {
        System.out.println(prompt);
        return scanner.nextLine();
    }

    public void loadExampleData() {
        var supplierResponse = controller.addSupplier(1, "Osem", "12345678", DeliveryMethod.DIRECT_TO_BRANCH);
        if (supplierResponse.getErrorMessage() != null) {
            System.out.println(supplierResponse.getErrorMessage());
            return;
        }
        var supplier = supplierResponse.getData();

        var itemResponse = controller.addItem("Pasta", 9001, supplier.getId(), 10.0);
        if (itemResponse.getErrorMessage() != null) {
            System.out.println(itemResponse.getErrorMessage());
            return;
        }
        var item = itemResponse.getData();
        item.addQuantityDiscount(10, 0.10);

        var orderResponse = controller.createOrder(
                1001, supplier.getId(), supplier.getName(),
                "Daniel Ofer", "050-0000000", "daniel@osem.co.il", new Date(), DeliveryMethod.DIRECT_TO_BRANCH
        );
        if (orderResponse.getErrorMessage() != null) {
            System.out.println(orderResponse.getErrorMessage());
            return;
        }
        var order = orderResponse.getData();

        var addItemResponse = controller.addItemToOrder(order.getOrderId(), supplier.getId(), item.getSupplierCatalogNumber(), 12);
        if (addItemResponse.getErrorMessage() != null) {
            System.out.println(addItemResponse.getErrorMessage());
            return;
        }

        controller.updateTotalCost(order.getOrderId());

        System.out.println("Example data loaded successfully.");
    }
}
