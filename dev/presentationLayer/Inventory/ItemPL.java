package presentationLayer.Inventory;

import BuisnessLayer.Inventory.ItemBL;
import ServiceLayer.Inventory.ItemSL;

public class ItemPL {
    private String name;
    private int shelfCount;
    private int warehouseCount;
    private int minAmount;

    public ItemPL(ItemBL item) {
        this.name = item.getName();
        this.shelfCount = item.getShelfCount();
        this.warehouseCount = item.getWarehouseCount();
        this.minAmount = item.getMinAmount();
    }
    
    public ItemPL(ItemSL item) {
        this.name = item.getName();
        this.shelfCount = item.getShelfCount();
        this.warehouseCount = item.getWarehouseCount();
        this.minAmount = item.getMinAmount();
    }

    public String getName() {
        return name;
    }

    public int getShelfCount() {
        return shelfCount;
    }

    public int getWarehouseCount() {
        return warehouseCount;
    }
    
    public int getMinAmount() {
        return minAmount;
    }
}
