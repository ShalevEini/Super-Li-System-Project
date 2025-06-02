package ServiceLayer.Inventory;

import BuisnessLayer.Inventory.ItemBL;

public class ItemSL {
    private String name;
    private String location;
    private String manufacturer;
    private float initialPrice;
    private String[] categories;
    private int minAmount;
    private float discount;
    private int shelfCount;
    private int warehouseCount;

    public ItemSL(String name, String location, String manufacturer, float initialPrice, String[] categories,
            int minAmount) {
        this.name = name;
        this.location = location;
        this.manufacturer = manufacturer;
        this.initialPrice = initialPrice;
        this.minAmount = minAmount;
        this.categories = categories;
        this.discount = 0;
        this.shelfCount = 0;
        this.warehouseCount = 0;
    }

    public ItemSL(ItemBL item) {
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

    public String getLocation() {
        return location;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public float getInitialPrice() {
        return initialPrice;
    }

    public String[] getCategories() {
        return categories;
    }

    public int getMinAmount() {
        return minAmount;
    }

    public float getDiscount() {
        return discount;
    }

    public int getShelfCount() {
        return shelfCount;
    }

    public int getWarehouseCount() {
        return warehouseCount;
    }

    public void setDiscount(float discount) {
        this.discount = discount;
    }

    public void setShelfCount(int shelfCount) {
        this.shelfCount = shelfCount;
    }

    public void setWarehouseCount(int warehouseCount) {
        this.warehouseCount = warehouseCount;
    }

    public int getTotalCount() {
        return shelfCount + warehouseCount;
    }
}