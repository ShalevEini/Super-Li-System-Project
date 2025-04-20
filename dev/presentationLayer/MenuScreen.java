package presentationLayer;

import Utils.DeliveryMethod;

import java.util.Date;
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
            System.out.println("3. Exit");

            String input = scanner.nextLine();
            Role role = null;

            switch (input) {
                case "1" -> role = Role.OrderManager;
                case "2" -> role = Role.SupplierManager;
                case "3" -> {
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
        }
    }

    public void SupplierScreen() {
        Scanner scanner = new Scanner(System.in);
        boolean backToMainMenu = false;

        while (!backToMainMenu) {
            System.out.println("=== Supplier Menu ===");
            System.out.println("1. Add Supplier");
            System.out.println("2. Remove Supplier");
            System.out.println("3. View Supplier Details");
            System.out.println("4. Back to Main Menu");

            String action = scanner.nextLine();

            switch (action) {
                case "1" -> {
                    System.out.println("Enter ID:");
                    int id = Integer.parseInt(scanner.nextLine());
                    System.out.println("Enter name:");
                    String name = scanner.nextLine();
                    System.out.println("Enter bank account:");
                    String bank = scanner.nextLine();
                    DeliveryMethod method = DeliveryMethod.DIRECT_TO_BRANCH; // or ask user
                    controller.addSupplier(id, name, bank, method);
                    System.out.println("Supplier added.");
                }
                case "2" -> {
                    System.out.println("Enter supplier ID to remove:");
                    int id = Integer.parseInt(scanner.nextLine());
                    controller.removeSupplier(id);
                    System.out.println("Supplier removed.");
                }
                case "3" -> {
                    System.out.println("Enter supplier ID:");
                    int id = Integer.parseInt(scanner.nextLine());
                    var supplier = controller.getSupplier(id);
                    System.out.println("Supplier: " + supplier.getName() + ", Bank: " + supplier.getBankAccount());
                }
                case "4" -> {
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
            System.out.println("5. Update Order Total Cost");
            System.out.println("6. Back to Main Menu");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> {
                    System.out.println("Enter Order ID:");
                    int orderId = Integer.parseInt(scanner.nextLine());
                    System.out.println("Enter Supplier ID:");
                    int supplierId = Integer.parseInt(scanner.nextLine());
                    System.out.println("Enter Supplier Name:");
                    String name = scanner.nextLine();
                    System.out.println("Enter Contact Name:");
                    String contactName = scanner.nextLine();
                    System.out.println("Enter Contact Email:");
                    String email = scanner.nextLine();
                    System.out.println("Enter Contact Phone:");
                    String phone = scanner.nextLine();
                    DeliveryMethod method = DeliveryMethod.DIRECT_TO_BRANCH;
                    controller.createOrder(orderId, supplierId, name, contactName, phone, email, new java.util.Date(), method);
                    System.out.println("Order created.");
                }
                case "2" -> {
                    System.out.println("Enter Order ID:");
                    int orderId = Integer.parseInt(scanner.nextLine());
                    System.out.println("Enter Supplier ID:");
                    int supplierId = Integer.parseInt(scanner.nextLine());
                    System.out.println("Enter Item Catalog Number:");
                    int catalog = Integer.parseInt(scanner.nextLine());
                    System.out.println("Enter Quantity:");
                    int quantity = Integer.parseInt(scanner.nextLine());

                    var item = controller.getItem(supplierId, catalog);
                    controller.addItemToOrder(orderId, supplierId, catalog, quantity);
                    System.out.println("Item added.");
                }
                case "3" -> {
                    System.out.println("Enter Order ID:");
                    int orderId = Integer.parseInt(scanner.nextLine());
                    var order = controller.getOrder(orderId);
                    System.out.println("Order #" + order.getOrderId() + " - Total: " + order.getTotalCost());
                }
                case "4" -> {
                    System.out.println("Enter Order ID:");
                    int orderId = Integer.parseInt(scanner.nextLine());
                    controller.markOrderAsDelivered(orderId, new java.util.Date());
                    System.out.println("Marked as delivered.");
                }
                case "5" -> {
                    System.out.println("Enter Order ID:");
                    int orderId = Integer.parseInt(scanner.nextLine());
                    var order = controller.updateTotalCost(orderId);
                    System.out.println("Updated total: " + order.getTotalCost());
                }
                case "6" -> {
                    System.out.println("Returning to main menu...");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }



    public void loadExampleData() {
        /*SupplierPL supplier = controller.addSupplier(1, "Osem", "12345678", DeliveryMethod.DIRECT_TO_BRANCH);
        ItemPL item = controller.addItem(101, 9001, 1, 10.0);
        item.addQuantityDiscount(10, 0.10);

        OrderPL order = controller.createOrder(
                1001,
                supplier.getId(),
                supplier.getName(),
                "Daniel Ofer",
                "050-0000000",
                "daniel@osem.co.il",
                new Date(),
                DeliveryMethod.DIRECT_TO_BRANCH
        );

        controller.addItemToOrder(order.getOrderId(), supplier.getId(), item.getSupplierCatalogNumber(), 12);
        controller.updateTotalCost(order.getOrderId());
        controller.markOrderAsDelivered(order.getOrderId(), new Date());

        System.out.println("Example data loaded.");*/
    }

}
