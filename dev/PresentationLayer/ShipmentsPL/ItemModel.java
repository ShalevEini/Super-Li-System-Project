package PresentationLayer.ShipmentsPL;


import Service.TransportService.ItemSL;

public class ItemModel {
    private String name;
    private double weight;

    public ItemModel(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }
    public ItemModel(ItemSL itemSL){
        this.name=itemSL.getName();
        this.weight=itemSL.getWeight();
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
