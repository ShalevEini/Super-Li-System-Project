package ServiceLayer;

import BuisnessLayer.*;
import java.util.HashMap;
import java.util.Map;

public class ItemSL {
    private int itemId;
    private int supplierCatalogNumber;
    private double price;
    private Map<Integer, Double> quantityDiscounts; // quantity -> discounted price

    public ItemSL(int itemId, int supplierCatalogNumber, double price) {
        this.itemId = itemId;
        this.supplierCatalogNumber = supplierCatalogNumber;
        this.price = price;
        this.quantityDiscounts = new HashMap<>();
    }

    public ItemSL(ItemBL itemBL){
        this.itemId = itemBL.getItemId();
        this.price = itemBL.getPrice();
        this.quantityDiscounts = itemBL.getQuantityDiscounts();
        this.supplierCatalogNumber = itemBL.getSupplierCatalogNumber();

    }

    public void addQuantityDiscount(int quantity, double discountedPrice) {
        quantityDiscounts.put(quantity, discountedPrice);
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public int getSupplierCatalogNumber() {
        return supplierCatalogNumber;
    }
    
    public void setSupplierCatalogNumber(int supplierCatalogNumber) {
        this.supplierCatalogNumber = supplierCatalogNumber;
    }

    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }

    public Map<Integer, Double> getQuantityDiscounts() {
        return quantityDiscounts;
    }
}
