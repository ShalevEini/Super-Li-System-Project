package presentationLayer.Inventory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import BuisnessLayer.Inventory.CategoryFacade;
import BuisnessLayer.Inventory.ItemBL;
import BuisnessLayer.Inventory.ItemFacade;

public class Report {
    protected Map<String, ItemPL> items;
    protected List<String> itemAlerts;

    public Map<String, ItemPL> getItems() {
        return Map.copyOf(items);
    }

    public List<String> getItemAlerts() {
        return List.copyOf(itemAlerts);
    }

    public Map<String, ItemPL> convertToPL(Map<String, ItemBL> itemBLs) {
        Map<String, ItemPL> itemPLs = new HashMap<>();
        for (Map.Entry<String, ItemBL> entry : itemBLs.entrySet()) {
            ItemPL itemPL = new ItemPL(entry.getValue());
            itemPLs.put(entry.getKey(), itemPL);
        }
        return itemPLs;
    }

    public Map<String, ItemPL> getAllItems() {
        ItemFacade IF = ItemFacade.getInstance();
        Map<String, ItemBL> itemBLs = IF.getItems();
        Map<String, ItemPL> itemPLs = convertToPL(itemBLs);
        return itemPLs;
    }

    public List<String> getAllItemAlerts() {
        List<String> itemAlerts = new ArrayList<>();
        for (Map.Entry<String, ItemPL> entry : items.entrySet()) {
            ItemPL item = entry.getValue();
            if (item.getShelfCount() + item.getWarehouseCount() < item.getMinAmount()) {
                itemAlerts.add(item.getName());
            }
        }
        return itemAlerts;
    }

    // Shortages report constructor
    public Report() {
        this.items = getAllItems();
        List<String> itemsToRemove = new ArrayList<>();
        for (Map.Entry<String, ItemPL> entry : items.entrySet()) {
            ItemPL item = entry.getValue();
            if (item.getShelfCount() + item.getWarehouseCount() >= item.getMinAmount()) {
                itemsToRemove.add(item.getName());
            }
        }
        for (String itemName : itemsToRemove) {
            items.remove(itemName);
        }
        this.itemAlerts = new ArrayList<>();
    }

    // Report constructor for specific categories
    public Report(String[] categories) {
        this.items = new HashMap<>();
        CategoryFacade CF = CategoryFacade.getInstance();
        ItemFacade IF = ItemFacade.getInstance();
        for (String category : categories) {
            if (CF.getCategory(category) != null) {
                List<String> itemsInCategory = CF.getCategory(category).getAllItems();
                for (String itemName : itemsInCategory) {
                    ItemPL item = new ItemPL(IF.getItem(itemName));
                    items.put(itemName, item);
                }
            }
        }
        itemAlerts = getAllItemAlerts();
    }

    public String toString() {
        StringBuilder report = new StringBuilder();
        report.append("Item Report\n");
        report.append("===========\n");

        for (Map.Entry<String, ItemPL> entry : items.entrySet()) {
            ItemPL item = entry.getValue();
            report.append("Item Name: ").append(item.getName()).append("\n");
            report.append("Shelf Count: ").append(item.getShelfCount()).append("\n");
            report.append("Warehouse Count: ").append(item.getWarehouseCount()).append("\n");
            report.append("Minimum Amount: ").append(item.getMinAmount()).append("\n\n");
        }
        if (!itemAlerts.isEmpty()) {
            report.append("Alerts:\n");
            for (String alert : itemAlerts) {
                report.append(alert).append("\n");
            }
        }

        return report.toString();
    }
}