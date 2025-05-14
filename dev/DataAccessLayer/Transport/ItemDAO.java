package DataAccessLayer.Transport;

import DomainLayer.ShipmentsBL.ItemBL;

public class ItemDAO {
    private String name;
    private double baseWeight;

    private boolean isPersisted = false;
    private transient ItemController controller;

    public static final String CN_ITEM_ID = "itemId";
    public static final String CN_NAME = "name";
    public static final String CN_BASE_WEIGHT = "baseWeight";

    public ItemDAO(ItemBL itemBL) {
        this.name = itemBL.getName();
        this.baseWeight = itemBL.getWeight();
        this.controller = new ItemController();
    }

    public ItemDAO(String name, double baseWeight) {
        this.name = name;
        this.baseWeight = baseWeight;
        this.controller = new ItemController();
    }

    public ItemDAO(int itemId, String name, double baseWeight) {
        this.name = name;
        this.baseWeight = baseWeight;
        this.controller = new ItemController();
    }

    public String getName() { return name; }
    public double getBaseWeight() { return baseWeight; }


//    public void setName(String name) throws Exception {
//        this.name = name;
//        if (isPersisted) {
//            controller.updateItem(this);
//        }
//    }

//    public void setBaseWeight(double baseWeight) throws Exception {
//        this.baseWeight = baseWeight;
//        if (isPersisted) {
//            controller.updateItem(this);
//        }
//    }

    public void persist() throws Exception {
        controller.addItem(this);
        this.isPersisted = true;
    }

    public void persistAfterLoad() {
        this.isPersisted = true;
    }

    public boolean isPersisted() {
        return isPersisted;
    }

    public ItemBL toDomainObject() {
        return new ItemBL(this.name, this.baseWeight);
    }

    public double getWeight() {
        return baseWeight;
    }
}