package PresentationLayer;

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

    public String toString() {
        return name + " (" + weight + "kg)";
    }
}
