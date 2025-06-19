package BuisnessLayer.Inventory;

import java.util.List;

import DTO.Inventory.ItemCategoryDTO;
import DTO.Inventory.ItemDTO;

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

    public ItemBL(ItemDTO itemDTO) {
        this.name = itemDTO.name;
        this.location = itemDTO.location;
        this.manufacturer = itemDTO.manufacturer;
        this.initialPrice = itemDTO.initialPrice;
        this.minAmount = itemDTO.minAmount;
        this.discount = itemDTO.discount;
        this.shelfCount = itemDTO.shelfCount;
        this.warehouseCount = itemDTO.warehouseCount;
    }
    public void addCategory(String name) {
        String[] c = new String[categories.length + 1];

        // העתק את כל הקטגוריות הקיימות למערך החדש
        System.arraycopy(categories, 0, c, 0, categories.length);

        // הוסף את הקטגוריה החדשה לסוף
        c[c.length - 1] = name;

        // עדכן את המערך
        categories = c;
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


    ///
    /// 
    public ItemDTO toDTO() {
        ItemDTO itemDTO = new ItemDTO();
        itemDTO.name = this.name;
        itemDTO.location = this.location;
        itemDTO.manufacturer = this.manufacturer;
        itemDTO.initialPrice = this.initialPrice;
        itemDTO.minAmount = this.minAmount;
        itemDTO.discount = this.discount;
        itemDTO.shelfCount = this.shelfCount;
        itemDTO.warehouseCount = this.warehouseCount;

        return itemDTO;
    }

    public ItemBL(ItemDTO itemDTO, List<ItemCategoryDTO> categories) {
        this.name = itemDTO.name;
        this.location = itemDTO.location;
        this.manufacturer = itemDTO.manufacturer;
        this.initialPrice = itemDTO.initialPrice;
        this.minAmount = itemDTO.minAmount;
        this.discount = itemDTO.discount;
        this.shelfCount = itemDTO.shelfCount;
        this.warehouseCount = itemDTO.warehouseCount;
        this.categories = categories.stream().map(ItemCategoryDTO::getCategoryName).toArray(String[]::new);
    }
}