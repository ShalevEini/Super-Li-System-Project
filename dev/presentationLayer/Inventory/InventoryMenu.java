package PresentationLayer.Inventory;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import BuisnessLayer.Inventory.DefectItem;
import General.GlobalContext;
import PresentationLayer.Inventory.*;

import PresentationLayer.Inventory.*;

import PresentationLayer.Inventory.*;
public class InventoryMenu {
    private final CategoryController categoryController;
    private final ItemController itemController;
    private final ReportController reportController;
    private final Scanner scanner;

    public InventoryMenu() {
        this.categoryController = new CategoryController();
        this.itemController = new ItemController();
        this.reportController = new ReportController();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
//        System.out.println("Do you want to load example data? (yes/no)");
//        String load = scanner.nextLine();
//        if (load.equalsIgnoreCase("yes")) {
//            loadExampleData();
//        }

        boolean exit = false;
        while (!exit) {
            System.out.println("\n===== Inventory Management System =====");
            System.out.println("1. Category Management");
            System.out.println("2. Item Management");
            System.out.println("3. Reports");
            if(GlobalContext.isLogin){
                System.out.println("4. Exit");

            }
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    categoryManagementMenu();
                    break;
                case "2":
                    itemManagementMenu();
                    break;
                case "3":
                    reportsMenu();
                    break;
                case "4":
                    if(GlobalContext.isLogin){
                        System.out.println("Exiting the system. Goodbye!");
                        exit = true;
                    }

                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void categoryManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n===== Category Management =====");
            System.out.println("1. Add Category");
            System.out.println("2. Add Subcategory");
            System.out.println("3. Set Category Discount");
            System.out.println("4. View Category");
            System.out.println("5. Add Item to Category");
            System.out.println("6. Back to Main Menu");
            System.out.println("7. show all the categories");

            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addCategory();
                    break;
                case "2":
                    addSubcategory();
                    break;
                case "3":
                    setCategoryDiscount();
                    break;
                case "4":
                    viewCategory();
                    break;
                case "5":
                    addItemToCategory();
                    break;
                case "6":
                    back = true;
                    break;
                case "7":
                    List<CategoryPL> categoryPLS=categoryController.getAllCategories();
                    for(CategoryPL categoryPL:categoryPLS){
                        System.out.println(categoryPL);
                    }
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void itemManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n===== Item Management =====");
            System.out.println("1. Add Item");
            System.out.println("2. View Item");
            System.out.println("3. Set Item Discount");
            System.out.println("4. Add Stock to Warehouse");
            System.out.println("5. Move Items to Shelf");
            System.out.println("6. Remove Items from Shelf");
            System.out.println("7. Report Defective Items");
            System.out.println("8. Check Stock Levels");
            System.out.println("9. Back to Main Menu");
            System.out.println("10. show all the items");
            System.out.println("11. show all the Defected Items");

            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addItem();
                    break;
                case "2":
                    viewItem();
                    break;
                case "3":
                    setItemDiscount();
                    break;
                case "4":
                    addStock();
                    break;
                case "5":
                    moveToShelf();
                    break;
                case "6":
                    removeFromShelf();
                    break;
                case "7":
                    reportDefectiveItem();
                    break;
                case "8":
                    checkStockLevels();
                    break;
                case "9":
                    back = true;
                    break;
                case "10":
                    showAllTheItem();
                    break;
                case "11":
                    showAllTheDefectedItem();
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void reportsMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n===== Reports =====");
            System.out.println("1. Generate Shortage Report");
            System.out.println("2. Generate Category Report");
            System.out.println("3. Generate Defective Items Report");
            System.out.println("4. Back to Main Menu");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    generateShortageReport();
                    break;
                case "2":
                    generateCategoryReport();
                    break;
                case "3":
                    generateDefectReport();
                    break;
                case "4":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    // Category Management Methods
    private void addCategory() {
        System.out.print("Enter category name: ");
        String name = scanner.nextLine();

        categoryController.addCategory(name);
        System.out.println("Category '" + name + "' added successfully.");
    }

    private void addSubcategory() {
        System.out.print("Enter parent category name: ");
        String parentName = scanner.nextLine();

        if (!categoryController.categoryExists(parentName)) {
            System.out.println("Parent category does not exist.");
            return;
        }

        System.out.print("Enter subcategory name: ");
        String subName = scanner.nextLine();

        categoryController.addSubcategory(parentName, subName);
        System.out.println("Subcategory '" + subName + "' added to '" + parentName + "' successfully.");
    }

    private void setCategoryDiscount() {
        System.out.print("Enter category name: ");
        String name = scanner.nextLine();

        if (!categoryController.categoryExists(name)) {
            System.out.println("Category does not exist.");
            return;
        }

        float discount = readFloat("Enter discount (0.0 - 1.0): ");
        categoryController.setCategoryDiscount(name, discount);
        System.out.println("Discount for category '" + name + "' set to " + (discount * 100) + "%");
    }

    private void viewCategory() {
        System.out.print("Enter category name: ");
        String name = scanner.nextLine();

        CategoryPL category = categoryController.getCategory(name);
        if (category == null) {
            System.out.println("Category not found.");
            return;
        }

        System.out.println("\n"+category.toString());

    }

    private void addItemToCategory() {
        System.out.print("Enter category name: ");
        String categoryName = scanner.nextLine();

        if (!categoryController.categoryExists(categoryName)) {
            System.out.println("Category does not exist.");
            return;
        }

        System.out.print("Enter item name: ");
        String itemName = scanner.nextLine();

        ItemPL item = itemController.getItem(itemName);
        if (item == null) {
            System.out.println("Item not found.");
            return;
        }

        categoryController.addItemToCategory(categoryName, itemName);
        System.out.println("Item '" + itemName + "' added to category '" + categoryName + "' successfully.");
    }
    public void showAllTheCategories(){
        System.out.println("all The categories");

        List<CategoryPL> categoryPLS=categoryController.getAllCategories();
        for(CategoryPL categoryPL:categoryPLS){
            System.out.println(categoryPL.toString());
        }
    }

    // Item Management Methods
    private void addItem() {
        System.out.print("Enter item name: ");
        String name = scanner.nextLine();

        System.out.print("Enter location: ");
        String location = scanner.nextLine();

        System.out.print("Enter manufacturer: ");
        String manufacturer = scanner.nextLine();

        float initialPrice = readFloat("Enter initial price: ");

        int minAmount = readInt("Enter minimum amount: ");

        System.out.print("Enter categories (comma separated): ");
        String categoriesInput = scanner.nextLine();
        String[] categories = categoriesInput.isEmpty() ? new String[0] : categoriesInput.split(",");

        // Trim whitespace from category names
        for (int i = 0; i < categories.length; i++) {
            categories[i] = categories[i].trim();
        }

        itemController.addItem(name, location, manufacturer, initialPrice, categories, minAmount);
        System.out.println("Item '" + name + "' added successfully.");
    }

    private void viewItem() {
        System.out.print("Enter item name: ");
        String name = scanner.nextLine();

        ItemPL item = itemController.getItem(name);
        if (item == null) {
            System.out.println("Item not found.");
            return;
        }
        System.out.println(item.toString());

        boolean needsRestock = itemController.needsRestock(name);
        if (needsRestock) {
            System.out.println("WARNING: Item needs restocking!");
        }
    }

    private void setItemDiscount() {
        System.out.print("Enter item name: ");
        String name = scanner.nextLine();

        ItemPL item = itemController.getItem(name);
        if (item == null) {
            System.out.println("Item not found.");
            return;
        }

        float discount = readFloat("Enter discount (0.0 - 1.0): ");
        itemController.setItemDiscount(name, discount);
        System.out.println("Discount for item '" + name + "' set to " + (discount * 100) + "%");
    }

    private void addStock() {
        System.out.print("Enter item name: ");
        String name = scanner.nextLine();

        ItemPL item = itemController.getItem(name);
        if (item == null) {
            System.out.println("Item not found.");
            return;
        }

        int count = readInt("Enter quantity to add to warehouse: ");
        if (count <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }

        itemController.addStock(name, count);
        System.out.println(count + " units of '" + name + "' added to warehouse.");
    }

    private void moveToShelf() {
        System.out.print("Enter item name: ");
        String name = scanner.nextLine();

        ItemPL item = itemController.getItem(name);
        if (item == null) {
            System.out.println("Item not found.");
            return;
        }

        int count = readInt("Enter quantity to move to shelf: ");
        if (count <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }

        if (count > item.getWarehouseCount()) {
            System.out.println("Not enough units in warehouse.");
            return;
        }

        itemController.moveToShelf(name, count);
        System.out.println(count + " units of '" + name + "' moved to shelf.");
    }

    private void removeFromShelf() {
        System.out.print("Enter item name: ");
        String name = scanner.nextLine();

        ItemPL item = itemController.getItem(name);
        if (item == null) {
            System.out.println("Item not found.");
            return;
        }

        int count = readInt("Enter quantity to remove from shelf: ");
        if (count <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }

        if (count > item.getShelfCount()) {
            System.out.println("Not enough units on shelf.");
            return;
        }

        itemController.removeFromShelf(name, count);
        System.out.println(count + " units of '" + name + "' removed from shelf.");
    }

    private void reportDefectiveItem() {
        System.out.print("Enter item name: ");
        String name = scanner.nextLine();

        ItemPL item = itemController.getItem(name);
        if (item == null) {
            System.out.println("Item not found.");
            return;
        }

        int count = readInt("Enter defective quantity: ");
        if (count <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }
        if (count > item.getShelfCount()) {
            System.out.println("Not enough units on shelf.");
            return;
        }

        System.out.println("Select defect type:");
        System.out.println("1. Damaged");
        System.out.println("2. Expired");
        int defectTypeChoice = readInt("Enter your choice (1-2): ");

        BuisnessLayer.Inventory.DefectItem.DefectType defectType;
        defectType = (defectTypeChoice == 1) ? BuisnessLayer.Inventory.DefectItem.DefectType.DAMAGED
                : BuisnessLayer.Inventory.DefectItem.DefectType.EXPIRED;

        itemController.reportDefectItem(name, count, defectType);
        System.out.println(count + " " + defectType.toString().toLowerCase() + " units of '" + name + "' reported.");
    }

    private void checkStockLevels() {
        Map<String, ItemPL> items = itemController.getAllItems();

        System.out.println("\nStock Level Report:");
        System.out.println("--------------------------------");
        System.out.printf("%-20s %-10s %-10s %-10s %-10s%n", "Item", "Shelf", "Warehouse", "Total", "Min Required");
        System.out.println("--------------------------------");

        for (Map.Entry<String, ItemPL> entry : items.entrySet()) {
            ItemPL item = entry.getValue();
            String name = item.getName();
            int shelf = item.getShelfCount();
            int warehouse = item.getWarehouseCount();
            int total = shelf + warehouse;
            int min = item.getMinAmount();

            String status = total < min ? " (LOW)" : "";

            System.out.printf("%-20s %-10d %-10d %-10d %-10d%s%n",
                    name, shelf, warehouse, total, min, status);
        }
    }
    public void showAllTheItem(){
        Map<String,ItemPL> itemPLMap=itemController.getAllItems();
        for(Map.Entry<String,ItemPL> entry:itemPLMap.entrySet()){
            System.out.println(entry.getValue().toString());
        }

    }
    public void showAllTheDefectedItem(){
        List<DefectItem> itemPLMap=itemController.getAllTheDefectedItems();
        for(DefectItem defectItem: itemPLMap){
            System.out.println(defectItem.toString());
        }

    }

    // Report Methods
    private void generateShortageReport() {
        Report report = reportController.generateShortageReport();
        System.out.println("\n" + report.toString());
    }

    private void generateCategoryReport() {
        System.out.print("Enter categories to include (comma separated): ");
        String categoriesInput = scanner.nextLine();
        String[] categories = categoriesInput.split(",");

        // Trim whitespace from category names
        for (int i = 0; i < categories.length; i++) {
            categories[i] = categories[i].trim();
        }

        Report report = reportController.generateCategoryReport(categories);
        System.out.println("\n" + report.toString());
    }

    private void generateDefectReport() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        Date startDate = null;
        Date endDate = null;

        try {
            System.out.print("Enter start date (dd/MM/yyyy): ");
            String startDateStr = scanner.nextLine();
            startDate = dateFormat.parse(startDateStr);

            System.out.print("Enter end date (dd/MM/yyyy): ");
            String endDateStr = scanner.nextLine();
            endDate = dateFormat.parse(endDateStr);
        } catch (ParseException e) {
            System.out.println("Invalid date format. Please use dd/MM/yyyy.");
            return;
        }

        DefectReport report = reportController.generateDefectReport(startDate, endDate);
        System.out.println("\n" + report.toString());
    }

    // Utility Methods
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private float readFloat(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Float.parseFloat(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // Example Data
    private void loadExampleData() {
        // Add Categories
        categoryController.addCategory("Electronics");
        categoryController.addCategory("Food");
        categoryController.addCategory("Clothing");

        // Add Subcategories
        categoryController.addSubcategory("Electronics", "Phones");
        categoryController.addSubcategory("Electronics", "Computers");
        categoryController.addSubcategory("Food", "Dairy");
        categoryController.addSubcategory("Food", "Bakery");

        // Add Items
        itemController.addItem("Smartphone", "Shelf A1", "Samsung", 599.99f,
                new String[] { "Electronics", "Phones" }, 10);
        categoryController.addItemToCategory("Electronics", "Smartphone");
        categoryController.addItemToCategory("Phones", "Smartphone");

        itemController.addItem("Laptop", "Shelf B2", "Dell", 899.99f,
                new String[] { "Electronics", "Computers" }, 5);
        categoryController.addItemToCategory("Electronics", "Laptop");
        categoryController.addItemToCategory("Computers", "Laptop");

        itemController.addItem("Milk", "Shelf C3", "Tnuva", 3.99f,
                new String[] { "Food", "Dairy" }, 20);
        categoryController.addItemToCategory("Food", "Milk");
        categoryController.addItemToCategory("Dairy", "Milk");

        itemController.addItem("Bread", "Shelf D4", "Angel", 2.49f,
                new String[] { "Food", "Bakery" }, 15);
        categoryController.addItemToCategory("Food", "Bread");
        categoryController.addItemToCategory("Bakery", "Bread");

        itemController.addItem("T-Shirt", "Shelf E5", "Nike", 19.99f,
                new String[] { "Clothing" }, 25);
        categoryController.addItemToCategory("Clothing", "T-Shirt");

        // Add stock to warehouse
        itemController.addStock("Smartphone", 15);
        itemController.addStock("Laptop", 8);
        itemController.addStock("Milk", 30);
        itemController.addStock("Bread", 25);
        itemController.addStock("T-Shirt", 40);

        // Move some items to shelf
        itemController.moveToShelf("Smartphone", 10);
        itemController.moveToShelf("Laptop", 5);
        itemController.moveToShelf("Milk", 20);
        itemController.moveToShelf("Bread", 15);
        itemController.moveToShelf("T-Shirt", 20);

        // Set some discounts
        categoryController.setCategoryDiscount("Electronics", 0.1f);
        itemController.setItemDiscount("Bread", 0.2f);

        // Report some defective items
        itemController.reportDefectItem("Smartphone", 2);

        System.out.println("Example data loaded successfully!");
    }
}
