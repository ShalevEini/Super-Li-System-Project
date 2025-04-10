package BuisnessLayer;

import java.util.HashMap;
import java.util.Map;

public class ItemBL {
    private final int itemId;
    private final int supplierCatalogNumber;
    private final int supplierId;
    private double price;
    private Map<Integer, Double> quantityDiscounts;

    public ItemBL(int itemId, int supplierCatalogNumber, int supplierId, double price) {
        this.itemId = itemId;
        this.supplierCatalogNumber = supplierCatalogNumber;
        this.supplierId = supplierId;
        this.price = price;
        this.quantityDiscounts = new HashMap<>();
    }

    public void addDiscount(int quantity, double discountedPrice) {
        quantityDiscounts.put(quantity, discountedPrice);
    }

    public int getSupplierId() {
        return supplierId;
    }

    public double getPrice() {
        return price;
    }

    public Map<Integer, Double> getQuantityDiscounts() {
        return quantityDiscounts;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getSupplierCatalogNumber(){
        return supplierCatalogNumber;
    }

    public double calculateCost(int quantity) {
        return price * quantity;
    }

    public int getItemId() {
        return itemId;
    }

    public double getDiscount(int quantity) {
        double discount = quantityDiscounts.get(quantity);
        if (quantityDiscounts.get(quantity) == null){
            return 0;
        }
        return discount;
    }
}
