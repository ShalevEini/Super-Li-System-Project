package presentationLayer;

import BuisnessLayer.ItemBL;
import ServiceLayer.ItemSL;

import java.util.HashMap;
import java.util.Map;

public class ItemPL {
    private String itemName;
    private int supplierCatalogNumber;
    private final int supplierId;
    private double price;
    private final Map<Integer, Double> discountPerUnits; // quantity -> discounted price

    public ItemPL(String itemName, int supplierId, int supplierCatalogNumber, double price) {
        this.itemName = itemName;
        this.supplierCatalogNumber = supplierCatalogNumber;
        this.supplierId = supplierId;
        this.price = price;
        this.discountPerUnits = new HashMap<>();
    }

    public ItemPL(ItemSL itemSL){
        this.itemName = itemSL.getItemName();
        this.supplierCatalogNumber = itemSL.getSupplierCatalogNumber();
        this.supplierId = itemSL.getSupplierId();
        this.price = itemSL.getPrice();
        this.discountPerUnits = new HashMap<>(itemSL.getQuantityDiscounts());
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ItemPL item = (ItemPL) o;
        return supplierId == item.supplierId &&
                supplierCatalogNumber == item.supplierCatalogNumber;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(supplierId, supplierCatalogNumber);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Item: ").append(itemName).append("\n");
        sb.append("  Supplier ID: ").append(supplierId).append("\n");
        sb.append("  Catalog Number: ").append(supplierCatalogNumber).append("\n");
        sb.append("  Price: ").append(price).append("\n");
        sb.append("  Discounts:\n");

        if (discountPerUnits.isEmpty()) {
            sb.append("    None\n");
        } else {
            for (Map.Entry<Integer, Double> entry : discountPerUnits.entrySet()) {
                sb.append("    ").append(entry.getKey()).append(" units → ")
                        .append((int)(entry.getValue() * 100)).append("% discount\n");
            }
        }
        return sb.toString();
    }





}
