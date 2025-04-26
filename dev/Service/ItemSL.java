package Service;

import DomainLayer.ShipmentsBL.ItemBL;

public class ItemSL {
    private String name;
    private double weight;

    public ItemSL(ItemBL item) {
        this.name = item.getName();
        this.weight = item.getWeight();
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }
}
