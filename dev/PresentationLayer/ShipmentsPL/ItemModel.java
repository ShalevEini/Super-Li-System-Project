package PresentationLayer.ShipmentsPL;

import Service.ItemSL;

public class ItemModel {
    private String name;
    private double weight;

    public ItemModel(ItemSL item) {
        this.name = item.getName();
        this.weight = item.getWeight();
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String toString() {
        return name + " (" + weight + "kg)";
    }
}
