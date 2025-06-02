package ServiceLayer.Suppliers;

import BuisnessLayer.Suppliers.ItemBL;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class ItemSL {
    private String itemName;
    private int supplierCatalogNumber;
    private final int supplierId;
    private double price;
    private final Map<Integer, Double> discountPerUnits; // quantity -> discounted price

    public ItemSL(String itemName, int supplierId, int supplierCatalogNumber, double price) {
        this.itemName = itemName;
        this.supplierCatalogNumber = supplierCatalogNumber;
        this.supplierId = supplierId;
        this.price = price;
        this.discountPerUnits = new HashMap<>();
    }

    public ItemSL(ItemBL itemBL) {
        this.price = itemBL.getPrice();
        this.itemName = itemBL.getItemName();
        this.supplierId = itemBL.getSupplierId();
        this.discountPerUnits = new HashMap<>(itemBL.getQuantityDiscounts());
        this.supplierCatalogNumber = itemBL.getSupplierCatalogNumber();
    }


    public void addQuantityDiscount(int quantity, double discountedPrice) {
        discountPerUnits.put(quantity, discountedPrice);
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
        return discountPerUnits;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public String getItemName() {
        return itemName;
    }

    public void addDiscount(int quantity, double discountedPrice) {
        discountPerUnits.put(quantity, discountedPrice);
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ItemSL item = (ItemSL) o;
        return supplierId == item.supplierId &&
                supplierCatalogNumber == item.supplierCatalogNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hash(supplierId, supplierCatalogNumber);
    }


}
