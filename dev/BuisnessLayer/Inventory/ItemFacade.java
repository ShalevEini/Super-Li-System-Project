package BuisnessLayer.Inventory;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import java.util.Map;

import DTO.Inventory.CategoryDTO;
import DTO.Inventory.DefectItemDTO;
import DTO.Inventory.ItemCategoryDTO;
import DTO.Inventory.ItemDTO;
import DataAccessLayer.Inventory.Repository;

public class ItemFacade {
    private final Repository repo;
    private Map<String, ItemBL> items;
    private List<DefectItem> DefectItems;

    // singleton instance
    private static ItemFacade instance = null;

    private ItemFacade() {
        this.items = new java.util.HashMap<>();
        this.DefectItems = new java.util.ArrayList<>();
        try {
            repo = Repository.getInstance();
            loadData();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to obtain Repository", e);
        }
    }

    public void loadData() {

        List<ItemDTO> itms = repo.getAllItems();
        for (ItemDTO dto : itms) {
            List<ItemCategoryDTO> categories = repo.getItemCategories(dto.name);
            ItemBL item = new ItemBL(dto, categories);

            items.put(item.getName(), item);
        }
        List<DefectItemDTO> defects = repo.getAllDefectItems();
        for (DefectItemDTO dto : defects) {
            DefectItem defectItem = new DefectItem(dto);
            DefectItems.add(defectItem);
        }
    }

    public static ItemFacade getInstance() {
        if (instance == null) {
            instance = new ItemFacade();
        }
        return instance;
    }

    public Map<String, ItemBL> getItems() {
        return java.util.Collections.unmodifiableMap(items);
    }

    public List<DefectItem> getDefectItems() {
        return DefectItems;
    }

    public ItemBL getItem(String itemName) {
        ItemBL item = items.get(itemName);
        if (item == null) {
            System.out.println("Item not found: " + itemName);
            return null;
        }
        return item;
    }

    public DefectItem getDefectItem(String itemName, Date date) {
        for (DefectItem defectItem : DefectItems) {
            if (defectItem.getName().equals(itemName) && defectItem.getDate()
                    .getTime() == (date.getTime() / (1000 * 60 * 60 * 24) * (1000 * 60 * 60 * 24))) {
                return defectItem;
            }
        }
        return null;
    }

    /**
     * Get a defect item based on name, date, and defect type
     */
    public DefectItem getDefectItem(String itemName, Date date, DefectItem.DefectType defectType) {
        for (DefectItem defectItem : DefectItems) {
            if (defectItem.getName().equals(itemName) &&
                    defectItem.getDate().getTime() == (date.getTime() / (1000 * 60 * 60 * 24) * (1000 * 60 * 60 * 24))
                    &&
                    defectItem.getDefectType() == defectType) {
                return defectItem;
            }
        }
        return null;
    }

    public void addItem(ItemBL item) {
        if (item == null) {
            System.out.println("Item cannot be null");
            return;
        }
        if (items.containsKey(item.getName())) {
            System.out.println("Item already exists: " + item.getName());
            return;
        }
        items.put(item.getName(), item);

        repo.saveItem(item.toDTO());
    }

    public void addDefectItem(DefectItem defectItem) {
        if (defectItem == null) {
            System.out.println("Defect item cannot be null");
            return;
        }
        for (DefectItem existingItem : DefectItems) {
            if (existingItem.getName().equals(defectItem.getName()) &&
                    existingItem.getDate().equals(defectItem.getDate()) &&
                    existingItem.getDefectType() == defectItem.getDefectType()) {
                existingItem.increaseAmount(defectItem.getAmount());
                return;
            }
        }
        DefectItems.add(defectItem);

        repo.saveDefectItem(defectItem.toDTO());
    }

    public void setDiscount(String itemName, float discount) {
        if (discount < 0 || discount > 1) {
            System.out.println("Invalid discount value: " + discount);
            return;
        }
        ItemBL item = items.get(itemName);
        if (item == null) {
            System.out.println("Item not found: " + itemName);
            return;
        }
        item.setDiscount(discount);

        repo.setItemDiscount(itemName, discount);
    }

    public void addToWearehouseCount(String itemName, int count) {
        if (count <= 0) {
            System.out.println("Invalid amount to add: " + count);
            return;
        }
        ItemBL item = items.get(itemName);
        if (item == null) {
            System.out.println("Item not found: " + itemName);
            return;
        }
        item.setWarehouseCount(item.getWarehouseCount() + count);

        repo.addItemToWarehouse(itemName, count);
    }

    public void moveToShelf(String itemName, int count) {
        if (count <= 0) {
            System.out.println("Invalid amount to move: " + count);
            return;
        }
        ItemBL item = items.get(itemName);
        if (item == null) {
            System.out.println("Item not found: " + itemName);
            return;
        }
        if (count > item.getWarehouseCount()) {
            System.out.println("Not enough items in warehouse: " + itemName);
            return;
        }
        item.setShelfCount(item.getShelfCount() + count);
        item.setWarehouseCount(item.getWarehouseCount() - count);

        repo.moveItemToShelf(itemName, count);
    }

    public void removeFromShelf(String itemName, int count) {
        if (count <= 0) {
            System.out.println("Invalid amount to remove: " + count);
            return;
        }
        ItemBL item = items.get(itemName);
        if (item == null) {
            System.out.println("Item not found: " + itemName);
            return;
        }
        if (count > item.getShelfCount()) {
            System.out.println("Not enough items on shelf: " + itemName);
            return;
        }
        item.setShelfCount(item.getShelfCount() - count);

        repo.removeItemFromShelf(itemName, count);
    }
}