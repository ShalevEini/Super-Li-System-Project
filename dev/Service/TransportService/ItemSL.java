package Service.TransportService;

import DomainLayer.ShipmentsBL.ItemBL;
import PresentationLayer.ShipmentsPL.ItemModel;

public class ItemSL {
    private String name;
    private double weight;

    public ItemSL(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }
    public ItemSL(ItemBL itemBL){
        this.name=itemBL.getName();
        this.weight=itemBL.getWeight();
    }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }
}
