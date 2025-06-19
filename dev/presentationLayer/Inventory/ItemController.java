package PresentationLayer.Inventory;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import BuisnessLayer.Inventory.DefectItem;
import ServiceLayer.Inventory.Response;
import ServiceLayer.Inventory.ItemSL;
import ServiceLayer.ServiceFactory;

public class ItemController {
    private final ServiceFactory serviceFactory;

    public ItemController() {
        this.serviceFactory = ServiceFactory.getInstance();
    }

    /**
     * Create a new item and add it to the system
     */
    public boolean addItem(String name, String location, String manufacturer,
            float initialPrice, String[] categories, int minAmount) {
        Response<Void> response = serviceFactory.getItemServiceIU().addItem(name, location, manufacturer, initialPrice,
                categories, minAmount);
        if (!response.isSuccess()) {
            System.out.println("Failed to add item: " + response.getMessage());
            return false;
        }
        return true;
    }

    /**
     * Set a discount for a specific item
     */
    public boolean setItemDiscount(String itemName, float discount) {
        Response<Void> response = serviceFactory.getItemServiceIU().setItemDiscount(itemName, discount/100);
        if (!response.isSuccess()) {
            System.out.println("Failed to set discount: " + response.getMessage());
            return false;
        }
        return true;
    }

    /**
     * Get information about a specific item
     */
    public ItemPL getItem(String itemName) {
        Response<ItemSL> response = serviceFactory.getItemServiceIU().getItem(itemName);
        if (!response.isSuccess()) {
            return null;
        }
        return new ItemPL(response.getData());
    }

    /**
     * Get all items in the system
     */
    public Map<String, ItemPL> getAllItems() {
        Response<Map<String, ItemSL>> response = serviceFactory.getItemServiceIU().getAllItems();
        if (!response.isSuccess()) {
            return new HashMap<>();
        }

        Map<String, ItemPL> itemsPL = new HashMap<>();
        for (Map.Entry<String, ItemSL> entry : response.getData().entrySet()) {
            String itemName = entry.getKey();
            ItemSL item = entry.getValue();
            itemsPL.put(itemName, new ItemPL(item));
        }
        return itemsPL;
    }

    /**
     * Add stock to warehouse for an item
     */
    public boolean addStock(String itemName, int count) {
        Response<Void> response = serviceFactory.getItemServiceIU().addStock(itemName, count);
        if (!response.isSuccess()) {
            System.out.println("Failed to add stock: " + response.getMessage());
            return false;

        }
        return true;
    }

    /**
     * Move items from warehouse to shelf
     */
    public boolean moveToShelf(String itemName, int count) {
        Response<Void> response = serviceFactory.getItemServiceIU().moveToShelf(itemName, count);

        if (!response.isSuccess()) {
            System.out.println("Failed to move items to shelf: " + response.getMessage());
            return false;

        }
        return true;
    }

    /**
     * Remove items from shelf
     */
    public boolean removeFromShelf(String itemName, int count) {
        Response<Void> response = serviceFactory.getItemServiceIU().removeFromShelf(itemName, count);

        if (!response.isSuccess()) {
            System.out.println("Failed to remove items from shelf: " + response.getMessage());
            return false;

        }
        return true;
    }

    /**
     * Register a defective item
     */
    public void reportDefectItem(String itemName, int count) {
        reportDefectItem(itemName, count, DefectItem.DefectType.DAMAGED); // Default to DAMAGED for backward
                                                                          // compatibility
    }

    /**
     * Register a defective item with specific defect type
     */
    public boolean reportDefectItem(String itemName, int count, DefectItem.DefectType defectType) {
        Response<Void> response = serviceFactory.getItemServiceIU().reportDefectItem(itemName, count, defectType);

        if (!response.isSuccess()) {
            System.out.println("Failed to report defective item: " + response.getMessage());
            return false;

        }
        return true;
    }

    /**
     * Check if an item needs to be restocked
     */
    public boolean needsRestock(String itemName) {
        Response<Boolean> response = serviceFactory.getItemServiceIU().needsRestock(itemName);
        if (!response.isSuccess()) {
            System.out.println("Failed to check restock status: " + response.getMessage());
            return false;
        }
        return response.getData();
    }
    public List<DefectItem> getAllTheDefectedItems(){
        return serviceFactory.getItemServiceIU().getAllTheDefectedItems().getData();
    }
}
