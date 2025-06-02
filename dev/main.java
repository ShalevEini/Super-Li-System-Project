import BuisnessLayer.Suppliers.ItemFacade;
import BuisnessLayer.Suppliers.OrderFacade;
import BuisnessLayer.Suppliers.SupplierFacade;
import presentationLayer.Inventory.InventoryMenu;
import presentationLayer.Suppliers.Role;
import presentationLayer.Suppliers.SupplierMenu;

import java.sql.SQLException;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean exitProgram = false;

        while (!exitProgram) {
            System.out.println("\n===== System Selector =====");
            System.out.println("Welcome! Choose system:");
            System.out.println("1. Suppliers Management System");
            System.out.println("2. Inventory Management System");
            System.out.println("3. Exit Program");

            String input = scanner.nextLine().trim();

            switch (input) {
                case "1" -> new SupplierMenu().start();
                case "2" -> new InventoryMenu().start();
                case "3" -> exitProgram = true;
                default  -> System.out.println("Invalid option, try again.");
            }
        }
        System.out.println("Goodbye!");
    }
}