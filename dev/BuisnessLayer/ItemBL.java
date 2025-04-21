package BuisnessLayer;

import java.util.HashMap;
import java.util.Map;

public class ItemBL {
    private final int itemId;
    private final int supplierCatalogNumber;
    private final int supplierId;
    private double price;
    private Map<Integer, Double> discountPerUnits;

    public ItemBL(int itemId, int supplierCatalogNumber, int supplierId, double price) {
        this.itemId = itemId;
        this.supplierCatalogNumber = supplierCatalogNumber;
        this.supplierId = supplierId;
        this.price = price;
        this.discountPerUnits = new HashMap<>();
    }

    public void addDiscount(int quantity, double discountedPrice) {
        discountPerUnits.put(quantity, discountedPrice);
    }

    public int getSupplierId() {
        return supplierId;
    }

    public double getPrice() {
        return price;
    }

    public Map<Integer, Double> getQuantityDiscounts() {
        return discountPerUnits;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getSupplierCatalogNumber(){
        return supplierCatalogNumber;
    }

    public double calculateCost(int quantity) {
        double bestDiscount = 0.0;
        for (Map.Entry<Integer, Double> entry : discountPerUnits.entrySet()) {
            if (quantity >= entry.getKey()) {
                bestDiscount = Math.max(bestDiscount, entry.getValue());
            }
        }
        double effectivePrice = price * (1 - bestDiscount);
        return effectivePrice * quantity;
    }

    public int getItemId() {
        return itemId;
    }

    public double getDiscount(int quantity) {
        double discount = discountPerUnits.get(quantity);
        if (discountPerUnits.get(quantity) == null){
            return 0;
        }
        return discount;
    }
}
