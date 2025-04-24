package PresentationLayer;

import java.util.Map;
import DomainLayer.ItemFacade;
import DomainLayer.ItemBL;
import java.util.Date;
import DomainLayer.DefectItem;

public class ItemController {
    private final ItemFacade itemFacade;

    public ItemController() {
        this.itemFacade = ItemFacade.getInstance();
    }

    /**
     * Create a new item and add it to the system
     */
    public void addItem(String name, String location, String manufacturer,
            float initialPrice, String[] categories, int minAmount) {
        ItemBL item = new ItemBL(name, location, manufacturer, initialPrice, categories, minAmount);
        itemFacade.addItem(item);
    }

    /**
     * Set a discount for a specific item
     */
    public void setItemDiscount(String itemName, float discount) {
        itemFacade.setDiscount(itemName, discount);
    }

    /**
     * Get information about a specific item
     */
    public ItemPL getItem(String itemName) {
        ItemBL item = itemFacade.getItem(itemName);
        if (item == null) {
            return null;
        }
        return new ItemPL(item);
    }

    /**
     * Get all items in the system
     */
    public Map<String, ItemPL> getAllItems() {
        Map<String, ItemPL> itemsPL = new java.util.HashMap<>();
        Map<String, ItemBL> itemsBL = itemFacade.getItems();
        for (Map.Entry<String, ItemBL> entry : itemsBL.entrySet()) {
            String itemName = entry.getKey();
            ItemBL item = entry.getValue();
            itemsPL.put(itemName, new ItemPL(item));
        }
        return itemsPL;
    }

    /**
     * Add stock to warehouse for an item
     */
    public void addStock(String itemName, int count) {
        itemFacade.addToWearehouseCount(itemName, count);
    }

    /**
     * Move items from warehouse to shelf
     */
    public void moveToShelf(String itemName, int count) {
        itemFacade.moveToShelf(itemName, count);
    }

    /**
     * Remove items from shelf
     */
    public void removeFromShelf(String itemName, int count) {
        itemFacade.removeFromShelf(itemName, count);
    }

    /**
     * Register a defective item
     */
    public void reportDefectItem(String itemName, int count) {
        DefectItem defectItem = itemFacade.getDefectItem(itemName, new Date());
        if (defectItem != null) {
            defectItem.increaseAmount(count);
        } else {
            // Create a new defect report
            DefectItem newDefect = new DefectItem(itemName, new Date(), count);
            itemFacade.addDefectItem(newDefect);
        }

        // reduce the shelf count (assuming the defect item is on the shelf)
        removeFromShelf(itemName, count);
    }

    /**
     * Check if an item needs to be restocked
     */
    public boolean needsRestock(String itemName) {
        ItemBL item = itemFacade.getItem(itemName);
        if (item == null) {
            return false;
        }
        return item.getTotalCount() < item.getMinAmount();
    }
}
