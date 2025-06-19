package PresentationLayer.Inventory;

import BuisnessLayer.Inventory.ItemBL;
import ServiceLayer.Inventory.ItemSL;

public class ItemPL {

    private String name;
    private String location;
    private String manufacturer;
    private float initialPrice;
    private String[] categories;
    private int minAmount;
    private float discount;
    private int shelfCount;
    private int warehouseCount;

    public ItemPL(ItemBL item) {
        this.name = item.getName();
        this.location = item.getLocation();
        this.manufacturer = item.getManufacturer();
        this.initialPrice = item.getInitialPrice();
        this.categories = item.getCategories();
        this.minAmount = item.getMinAmount();
        this.discount = item.getDiscount();
        this.shelfCount = item.getShelfCount();
        this.warehouseCount = item.getWarehouseCount();

    }
    
    public ItemPL(ItemSL item) {
        this.name = item.getName();
        this.location = item.getLocation();
        this.manufacturer = item.getManufacturer();
        this.initialPrice = item.getInitialPrice();
        this.categories = item.getCategories();
        this.minAmount = item.getMinAmount();
        this.discount = item.getDiscount();
        this.shelfCount = item.getShelfCount();
        this.warehouseCount = item.getWarehouseCount();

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
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Item Name: ").append(name).append("\n");
        sb.append("Location: ").append(location).append("\n");
        sb.append("Manufacturer: ").append(manufacturer).append("\n");
        sb.append("Initial Price: ").append(initialPrice).append("\n");
        sb.append("Categories: ");
        if (categories != null && categories.length > 0) {
            for (int i = 0; i < categories.length; i++) {
                sb.append(categories[i]);
                if (i < categories.length - 1) {
                    sb.append(", ");
                }
            }
        } else {
            sb.append("None");
        }
        sb.append("\n");
        sb.append("Minimum Amount: ").append(minAmount).append("\n");
        sb.append("Discount: ").append(discount*100).append("%\n");
        sb.append("Shelf Count: ").append(shelfCount).append("\n");
        sb.append("Warehouse Count: ").append(warehouseCount).append("\n");

        return sb.toString();
    }

}
