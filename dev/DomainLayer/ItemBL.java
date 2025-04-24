package DomainLayer;

import PresentationLayer.ItemPL;

public class ItemBL {
    private String name;
    private String location;
    private String manufacturer;
    private float initialPrice;
    private String[] categories; // Names of category, subcategories, etc.
    private int minAmount;
    private float discount;
    private int shelfCount;
    private int warehouseCount;

    public ItemBL(String name, String location, String manufacturer, float initialPrice, String[] categories, int minAmount) {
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