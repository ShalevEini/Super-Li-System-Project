package DomainLayer;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class ItemFacade {
    private Map<String, ItemBL> items;
    private Map<String, DefectItem> DefectItems;

    //singleton instance
    private static ItemFacade instance = null;

    private ItemFacade() {
        this.items = new java.util.HashMap<>();
    }

    public static ItemFacade getInstance() {
        if (instance == null) {
            instance = new ItemFacade();
        }
        return instance;
    }

    public Map<String, ItemBL> getItems() {
        return Map.copyOf(items);
    }

    public List<String> getDefectItems() {
        return Arrays.asList(DefectItems.keySet().toArray(new String[0]));
    }

    public ItemBL getItem(String itemName) {
        ItemBL item = items.get(itemName);
        if (item == null) {
            System.out.println("Item not found: " + itemName);
            return null;
        }
        return item;
    }

    public DefectItem getDefectItem(String itemName) {
        DefectItem defectItem = DefectItems.get(itemName);
        if (defectItem == null) {
            System.out.println("Defect item not found: " + itemName);
            return null;
        }
        return defectItem;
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
    }
}