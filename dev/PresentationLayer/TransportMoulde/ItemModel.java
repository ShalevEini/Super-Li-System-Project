package PresentationLayer.TransportMoulde;


import Service.TransportMoudle.ItemSL;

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

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Item Information:\n");
        sb.append("  Name  : ").append(name).append("\n");
        sb.append("  Weight: ").append(weight).append(" kg\n");
        return sb.toString();
    }
}
