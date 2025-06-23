package PresentationLayer.Suppliers;

import BuisnessLayer.Suppliers.Agreement;
import BuisnessLayer.Suppliers.ItemBL;
import BuisnessLayer.Suppliers.OrderBL;
import BuisnessLayer.Suppliers.SupplierBL;
import General.GlobalContext;
import ServiceLayer.Suppliers.ItemSL;
import ServiceLayer.Suppliers.OrderSL;
import ServiceLayer.Suppliers.Response;
import ServiceLayer.Suppliers.SupplierSL;
import Utils.Suppliers.Day;
import Utils.Suppliers.DeliveryMethod;
import Utils.Suppliers.PaymentTerm;
import java.time.LocalDate;

import java.util.*;

public class SupplierMenu {
    private final BackendController controller = new BackendController();

    public void start() {
        Scanner scanner = new Scanner(System.in);
        boolean stop = false;
//
//        System.out.println("Do you want to clear ALL database data? (yes/no)");
//        String e = scanner.nextLine();
//        if (e.equalsIgnoreCase("yes")) {
//            var r = controller.clearDatabase();
//            if (r.getErrorMessage() == null)
//                System.out.println("Database cleared.");
//            else
//                System.out.println("Failed to clear DB: " + r.getErrorMessage());
//        }


//        System.out.println("Do you want to load example data? (yes/no)");
//        String load = scanner.nextLine();
//        if (load.equalsIgnoreCase("yes")) {
//            loadExampleData();
//        }
//
//        System.out.println("Do you want to create periodic orders for tomorrow? (yes/no)");
//        String s = scanner.nextLine();
//        if (s.equalsIgnoreCase("yes")) {
//            var resp = controller.createPeriodicOrdersIfNeeded();
//            if (resp.getErrorMessage() != null)
//                System.out.println(resp.getErrorMessage());
//            else
//                System.out.println("Periodic orders created: " + resp.getData());
//        }
        while (!stop) {
            System.out.println("Welcome! Choose role:");
            System.out.println("1. Order Manager");
            System.out.println("2. Supplier Manager");
            System.out.println("3. Item Manager");
            if(GlobalContext.isLogin){
                System.out.println("4. Exit");

            }

            String input = scanner.nextLine();
            Role role = null;

            switch (input) {
                case "1" -> role = Role.OrderManager;
                case "2" -> role = Role.SupplierManager;
                case "3" -> role = Role.ItemManager;
                case "4" -> {
                    if(GlobalContext.isLogin){
                        System.out.println("Exiting system. Goodbye!");
                        stop = true;
                    }
                    break;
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
            System.out.println("2. View Supplier");
            System.out.println("3. Add Agreement");
            System.out.println("4. Add Item To Agreement");
            System.out.println("5. Add Item To Agreement");
            System.out.println("6. Back to Main Menu");
            System.out.println("7. show all the supplier");

            String action = scanner.nextLine();

            switch (action) {
                case "1" -> {
                    int id = readInt("Enter ID:", scanner);
                    String name = readString("Enter name:", scanner);
                    String bank = readString("Enter bank account:", scanner);
                    DeliveryMethod method = DeliveryMethod.DIRECT_TO_BRANCH;
                    String phone = readString("Enter phone:", scanner);
                    String email = readString("Enter email account:", scanner);
                    var response = controller.addSupplier(id, name, bank, method,phone,email);
                    printResponse(response, "Supplier added.");
                }
                case "2" -> {
                    int id = readInt("Enter supplier ID:", scanner);
                    var response = controller.getSupplier(id);
                    if (response.getErrorMessage() != null) {
                        System.out.println(response.getErrorMessage());
                    } else {
                        System.out.println(response.getData().SupplierDetails());
                    }
                }
                case "3" -> {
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

                case "4" -> {
                    int supplierId = readInt("Enter Supplier ID:", scanner);
                    int agreementId = readInt("Enter Agreement ID:", scanner);
                    int catalog = readInt("Enter Item Catalog Number:", scanner);
                    var response = controller.addItemToAgreement(supplierId, agreementId, catalog);
                    printResponse(response, "Item added to agreement.");
                }
                case "5" -> {
                    int id = readInt("Enter supplier ID:", scanner);
                    var response = controller.getSupplier(id);
                    if (response.getErrorMessage() != null) {
                        System.out.println(response.getErrorMessage());
                    } else {
                        System.out.println(response.getData().toString());
                    }
                }
                case "6" -> {
                    System.out.println("Returning to main menu...");
                    backToMainMenu = true;
                }
                case "7" -> {
                    Map<Integer, SupplierBL> supplierPLS=controller.getAllTheSupplier();
                    System.out.println("the suppliers");
                    for(Map.Entry<Integer,SupplierBL> entry:supplierPLS.entrySet()){
                        SupplierSL supplierSL=new SupplierSL(entry.getValue());
                        SupplierPL supplierPL=new SupplierPL(supplierSL);
                        System.out.println(supplierPL.toString());
                    }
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
            System.out.println("6. show all the orders");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> {
                    int orderId = readInt("Enter Order ID:", scanner);
                    int supplierId = readInt("Enter Supplier ID:", scanner);
                    DeliveryMethod method = DeliveryMethod.DIRECT_TO_BRANCH;
                    String input = scanner.nextLine();
                    LocalDate date;
                    try {
                        date = LocalDate.parse(input); // ממיר את המחרוזת לתאריך
                        var response = controller.createOrder(orderId, supplierId,  date, method);
                        printResponse(response, "Order created.");
                    } catch (Exception e) {
                        System.out.println("פורמט תאריך שגוי! נסה שוב עם פורמט כמו: 2025-06-18");
                    }


                }
                case "2" -> {
                    int orderId = readInt("Enter Order ID:", scanner);
                    int supplierId = readInt("Enter Supplier ID:", scanner);
                    int catalog = readInt("Enter Item Catalog Number:", scanner);
                    int quantity = readInt("Enter Quantity:", scanner);
                    String input = scanner.nextLine();
                    LocalDate date;
                    try {
                         date = LocalDate.parse(input); // ממיר את המחרוזת לתאריך
                        var response = controller.addItemToOrder(orderId, supplierId, catalog, quantity,date);
                        printResponse(response, "Item added to order.");
                    } catch (Exception e) {
                        System.out.println("פורמט תאריך שגוי! נסה שוב עם פורמט כמו: 2025-06-18");
                    }


                }
                case "3" -> {
                    int orderId = readInt("Enter Order ID:", scanner);
                    int supplier = readInt("Enter supplier ID:", scanner);
                    String input = scanner.nextLine();
                    LocalDate date;
                    try {
                        date = LocalDate.parse(input); // ממיר את המחרוזת לתאריך
                        var response = controller.getOrder(orderId,supplier,date);

                        if (response.getErrorMessage() != null) {
                            System.out.println(response.getErrorMessage());
                        } else {
                            System.out.println(response.getData());
                        }
                    } catch (Exception e) {
                        System.out.println("פורמט תאריך שגוי! נסה שוב עם פורמט כמו: 2025-06-18");
                    }


                }

                case "4" -> {
                    int orderId = readInt("Enter Order ID:", scanner);
                    int supplierId = readInt("Enter Order ID:", scanner);

                    var response = controller.markOrderAsDelivered(orderId, LocalDate.now(),supplierId);
                    printResponse(response, "Order marked as delivered.");
                }

                case "5" -> {
                    System.out.println("Returning to main menu...");
                    return;
                }
                case "6" -> {
                    Collection<OrderBL> orderPLS=controller.getAllTheOrder();
                    System.out.println("orders");
                    for(OrderBL orderBL:orderPLS){
                        OrderSL orderSL=new OrderSL(orderBL);
                        OrderPL orderPL=new OrderPL(orderSL);
                        System.out.println(orderPL.toString());
                    }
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
            System.out.println("6. show items");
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
                    int supplierId   = readInt("Enter Supplier ID:", scanner);
                    int catalogNumber = readInt("Enter Supplier Catalog Number:", scanner);

                    var response = controller.getItem(supplierId, catalogNumber);
                    if (response.getErrorMessage() != null) {
                        System.out.println(response.getErrorMessage());
                    } else {
                        System.out.println(response.getData());      // ItemPL.toString()
                    }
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
                case "6" -> {
                    Map<Integer, List<ItemBL>> orderPLS=controller.getAllTheItem();
                    for(Map.Entry<Integer, List<ItemBL>> entry:orderPLS.entrySet()){
                        System.out.println("the supplier: "+entry.getKey());
                        for (ItemBL itemBL: entry.getValue()){
                            ItemSL itemSL=new ItemSL(itemBL);
                            ItemPL itemPL=new ItemPL(itemSL);
                            System.out.println(itemPL.toString());
                        }
                    }
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }



    private <T> void printResponse(Response<T> response, String successMessage) {
        if (response.getErrorMessage() != null) {
            System.out.println(response.getErrorMessage());
        } else if (response.getErrorMessage()==null) {
            System.out.println(successMessage);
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
        // Supplier 1
        var s1 = controller.addSupplier(1, "Osem", "10", DeliveryMethod.DIRECT_TO_BRANCH,"1","1");

        if (s1.getErrorMessage() != null)
            return;

        // Supplier 2
        var s2 = controller.addSupplier(2, "Tnuva", "20", DeliveryMethod.VIA_COMPANY_LOGISTICS,"1","1");
        if (s2.getErrorMessage() != null)
            return;

        // Items
        var i1 = controller.addItem("Pasta", 9001, 1, 10.0);
        var i2 = controller.addItem("Milk", 9002, 2, 5.5);
        var i3 = controller.addItem("Cheese", 9003, 2, 12.0);
        var i4 = controller.addItem("Cheese", 9004, 1, 13.0);



        if (i1.getErrorMessage() != null || i2.getErrorMessage() != null || i3.getErrorMessage() != null) return;


        // Agreements
        var a1 = new Agreement(1, 1, PaymentTerm.NET_30, List.of(Day.MONDAY, Day.WEDNESDAY));
        var a2 = new Agreement(2, 2, PaymentTerm.UPON_DELIVERY, List.of(Day.SUNDAY, Day.MONDAY));

        controller.addAgreement(a1);
        controller.addAgreement(a2);

        // Assign items to agreements (optional, if needed in your logic)
        controller.addItemToAgreement(1, 1, 9001);
        controller.addItemToAgreement(2, 2, 9002);
        controller.addItemToAgreement(2, 2, 9003);

        // Order
        var order = controller.createOrder(
                1, 1,

                LocalDate.now(), DeliveryMethod.DIRECT_TO_BRANCH
        );
        if (order.getErrorMessage() != null)
            return;

//        var added = controller.addItemToOrder(1, 1, 9001, 12,new Date()); // add pasta with discount
//        if (added.getErrorMessage() != null)
//            return;


        System.out.println("Example data loaded successfully");

    }

}
