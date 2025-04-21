package presentationLayer;

import BuisnessLayer.ItemBL;
import ServiceLayer.ItemSL;

import java.util.HashMap;
import java.util.Map;

public class ItemPL {
    private int itemId;
    private int supplierCatalogNumber;
    private int supplierId;
    private double price;
    private Map<Integer, Double> quantityDiscounts; // quantity -> discounted price

    public ItemPL(int itemId, int supplierCatalogNumber, int supplierId, double price) {
        this.itemId = itemId;
        this.supplierCatalogNumber = supplierCatalogNumber;
        this.supplierId = supplierId;
        this.price = price;
        this.quantityDiscounts = new HashMap<>();
    }

    public ItemPL(ItemSL itemSL){
        this.itemId = itemSL.getItemId();
        this.supplierCatalogNumber = itemSL.getSupplierCatalogNumber();
        this.supplierId = itemSL.getSupplierId();
        this.price = itemSL.getPrice();
        this.quantityDiscounts = new HashMap<>(itemSL.getQuantityDiscounts());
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

    public int getSupplierId() {
        return supplierId;
    }

}
