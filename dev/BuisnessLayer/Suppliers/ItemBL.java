package BuisnessLayer.Suppliers;

import DTO.Suppliers.ItemDTO;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class ItemBL {
    private final String itemName;
    private final int supplierCatalogNumber;
    private final int supplierId;
    private double price;
    private final Map<Integer, Double> discountPerUnits; //quantity , discount percent

    public ItemBL(String itemName, int supplierId, int supplierCatalogNumber, double price) {
        this.itemName = itemName;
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


    public String getItemName() {
        return itemName;
    }

    public double getDiscount(int quantity) {
        return discountPerUnits.getOrDefault(quantity, 0.0);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ItemBL item = (ItemBL) o;
        return supplierId == item.supplierId &&
                supplierCatalogNumber == item.supplierCatalogNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hash(supplierId, supplierCatalogNumber);
    }

    public ItemDTO toDTO() {
        return new ItemDTO(supplierId, supplierCatalogNumber, itemName, price);
    }

    public ItemBL(ItemDTO d) {
        this.supplierId      = d.supplierId();
        this.supplierCatalogNumber = d.supplierCatalogNumber();
        this.itemName            = d.itemName();
        this.price           = d.price();
        this.discountPerUnits = new HashMap<>();
    }
}
