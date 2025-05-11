package DomainLayer.ShipmentsBL;

import PresentationLayer.ShipmentsPL.ItemModel;

public class ItemBL {
    private String name;
    private double weight;

    public ItemBL(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    public ItemBL(ItemModel item) {
        this.name = item.getName();
        this.weight = item.getWeight();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }
}
