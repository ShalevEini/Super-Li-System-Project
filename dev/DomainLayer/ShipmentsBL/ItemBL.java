package DomainLayer.ShipmentsBL;

import DataAccessLayer.Transport.ItemDAO;
import PresentationLayer.ShipmentsPL.ItemModel;

public class ItemBL {
    private String name;
    private double weight;
    private ItemDAO itemDAO;

    public ItemBL(String name, double weight) {
        this.name = name;
        this.weight = weight;
        this.itemDAO = new ItemDAO(name, weight);
        try {
            itemDAO.persist();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
    public ItemBL(ItemDAO itemDAO) {
        this.itemDAO = itemDAO;
        this.name = itemDAO.getName();
        this.weight = itemDAO.getWeight();
        itemDAO.persistAfterLoad();
    }

    public ItemBL(ItemModel item) {
        this.name = item.getName();
        this.weight = item.getWeight();
        this.itemDAO = new ItemDAO(item.getName(), item.getWeight());
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }
}
