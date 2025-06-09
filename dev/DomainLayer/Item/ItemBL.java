package DomainLayer.Item;

import DTO.ItemDTO;
import DomainLayer.RepositoryImp;
import PresentationLayer.TransportMoulde.ItemModel;

public class ItemBL {
    private String name;
    private double weight;
    private boolean isPersist=false;
    public ItemBL(String name, double weight) {
        this.name = name;
        this.weight = weight;
        try {
            RepositoryImp.getInstance().addItem(new ItemDTO(name,weight));
            isPersist=true;
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
    public ItemBL(ItemDTO item) {
        this.name = item.name();
        this.weight = item.weight();
        isPersist=true;
    }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }
}
